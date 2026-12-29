#include "simulation.h"
#include "common.h"
#include "communication.h"
#include "drone.h"
#include "signals.h"
#include "threads.h"

// Global simulation pointer
Simulation *sim = NULL;

// Global file handles for proper cleanup
FILE *reportFile = NULL;
FILE *collisionsFile = NULL;

unsigned int *grid = NULL;

sem_t *timeSyncSem = NULL;

// Function to clean up simulation resources
void cleanupSimulation(Simulation *sim) {
  if (sim == NULL)
    return;

  terminateThreads();
  generateFinalReport("finalReport.txt");
  // Close file handles if open
  if (reportFile != NULL) {
    fclose(reportFile);
    reportFile = NULL;
  }

  if (collisionsFile != NULL) {
    fclose(collisionsFile);
    collisionsFile = NULL;
  }

  // Terminate all drone processes
  for (unsigned int i = 0; i < sim->numDrones; i++) {
    if (sim->drones[i].pid > 0) {
      kill(sim->drones[i].pid, SIGTERM);
    }
  }

  // Wait for all child processes to terminate
  int status;
  while (wait(&status) > 0)
    ;

  // Free allocated memory
  free(sim->drones);
  free(sim);
}

// Main simulation function
void runSimulation(const char *filename) {
  // Open simulation file
  FILE *file = fopen(filename, "r");
  if (!file) {
    perror("Error opening file");
    exit(EXIT_FAILURE);
  }

  // Allocate simulation structure
  sim = malloc(sizeof(Simulation));
  if (!sim) {
    perror("Memory allocation failed");
    fclose(file);
    exit(EXIT_FAILURE);
  }

  // Open report file for logging
  reportFile = fopen("Report.txt", "w");
  if (!reportFile) {
    perror("Error opening Report.txt");
    fclose(file);
    cleanupSimulation(sim);
    exit(EXIT_FAILURE);
  }

  // Initialize simulation parameters
  sim->currentSteps = 1;
  sim->timeStepMs = 100;

  // Open collisions file for logging
  collisionsFile = fopen("collisions.txt", "w");
  if (!collisionsFile) {
    perror("Opening collisions.txt");
    fclose(file);
    cleanupSimulation(sim);
    exit(EXIT_FAILURE);
  }

  // Set simulation to running state
  sim->isRunning = true;

  // Read simulation parameters from file (maxX, maxY, maxZ, timeout)
  if (fscanf(file, "%u,%u,%u,%d", &sim->maxX, &sim->maxY, &sim->maxZ,
             &sim->timeout) != 4) {
    fprintf(stderr, "Error reading simulation parameters\n");
    fprintf(reportFile, "Error reading simulation parameters\n");
    fclose(file);
    cleanupSimulation(sim);
    exit(EXIT_FAILURE);
  }

  // Initialize buffer for reading lines
  char buffer[4096];

  // Increase the timeout to give more time for collisions to occur
  sim->timeout = 30; // Override the timeout from the file

  // Get the rest of the first line (in case there's anything after the
  // parameters)
  fgets(buffer, sizeof(buffer), file);

  // Count the number of drones (one line per drone after the header)
  sim->numDrones = 0;
  while (fgets(buffer, sizeof(buffer), file) != NULL) {
    // Skip empty lines
    if (buffer[0] != '\n' && strlen(buffer) > 1) {
      sim->numDrones++;
    }
  }

  printf("Found %u drones in the simulation file\n", sim->numDrones);
  fprintf(reportFile, "Found %u drones in the simulation file\n",
          sim->numDrones);

  // Allocate memory for drone array
  sim->drones = (DroneProcess *)malloc(sim->numDrones * sizeof(DroneProcess));
  if (!sim->drones) {
    perror("Memory allocation failed");
    fprintf(reportFile, "Memory allocation failed");
    fclose(file);
    cleanupSimulation(sim);
    exit(EXIT_FAILURE);
  }

  LockableReport *sharedReport =
      mmap(NULL, sim->numDrones * sizeof(LockableReport),
           PROT_READ | PROT_WRITE, MAP_SHARED | 0x20, -1, 0);
  timeSyncSem = mmap(NULL, sim->numDrones * sizeof(sem_t),
                     PROT_READ | PROT_WRITE, MAP_SHARED | 0x20, -1, 0);

  if (sharedReport == MAP_FAILED || timeSyncSem == MAP_FAILED) {
    perror("Memory mapping failed");
    fprintf(reportFile, "Memory mapping failed");
    fclose(file);
    cleanupSimulation(sim);
    exit(EXIT_FAILURE);
  }
  // Initialize semaphore for time synchronization
  for (unsigned int i = 0; i < sim->numDrones; i++) {
    if (sem_init(&timeSyncSem[i], 1, 0) != 0) {
      perror("Semaphore initialization failed");
      fprintf(reportFile, "Semaphore initialization failed");
      fclose(file);
      cleanupSimulation(sim);
      exit(EXIT_FAILURE);
    }
  }

  // Reset file position to start for second pass
  fseek(file, 0, SEEK_SET);
  fgets(buffer, sizeof(buffer), file); // Skip header line

  // Second pass: read drone data and create processes
  for (unsigned int i = 0; i < sim->numDrones; i++) {
    DroneProcess *drone = &sim->drones[i];
    drone->id = i;
    sem_init(&sharedReport[i].semLock, 1, 0);

    // Read the next non-empty line for this drone
    char droneLine[4096] = {0};
    while (fgets(droneLine, sizeof(droneLine), file) != NULL) {
      if (droneLine[0] != '\n' && strlen(droneLine) > 1) {
        break; // Found a non-empty line
      }
    }

    if (strlen(droneLine) <= 1) {
      fprintf(stderr, "Error reading drone %u commands\n", i);
      fprintf(reportFile, "Error reading drone %u commands\n", i);
      fclose(file);
      cleanupSimulation(sim);
      exit(EXIT_FAILURE);
    }

    // Parse the first three values as the starting position (x,y,z)
    if (sscanf(droneLine, "%d,%d,%d", &drone->position.x, &drone->position.y,
               &drone->position.z) != 3) {
      fprintf(stderr, "Error parsing drone %u position\n", i);
      fprintf(reportFile, "Error parsing drone %u position\n", i);
      fclose(file);
      cleanupSimulation(sim);
      exit(EXIT_FAILURE);
    }

    // Convert the comma-separated commands into newline-separated commands for
    // deserializing
    char commandBuffer[4096] = {0};
    const char *token;
    char *rest =
        strdup(droneLine); // Make a duplicate to avoid modifying the original
    char *saveptr;         // For strtok_r to maintain state

    // Skip the first three tokens (x,y,z position)
    strtok_r(rest, ",", &saveptr);
    strtok_r(NULL, ",", &saveptr);
    strtok_r(NULL, ",", &saveptr);

    // Process the remaining tokens to form proper commands
    while ((token = strtok_r(NULL, ",", &saveptr)) != NULL) {
      if (strcmp(token, "0") == 0) {
        // MOVE command - need x,y,z values
        const char *x = strtok_r(NULL, ",", &saveptr);
        const char *y = strtok_r(NULL, ",", &saveptr);
        const char *z = strtok_r(NULL, ",", &saveptr);

        if (x && y && z) {
          char cmd[256];
          snprintf(cmd, sizeof(cmd), "0,%s,%s,%s\n", x, y, z);
          strcat(commandBuffer, cmd);
          fprintf(stderr, "Added MOVE command: %s", cmd);
        }
      } else if (strcmp(token, "1") == 0) {
        // ROTATE command - need angle value
        const char *angle = strtok_r(NULL, ",", &saveptr);

        if (angle) {
          char cmd[256];
          snprintf(cmd, sizeof(cmd), "1,%s\n", angle);
          strcat(commandBuffer, cmd);
          fprintf(stderr, "Added ROTATE command: %s", cmd);
        }
      } else if (strcmp(token, "2") == 0) {
        // WAIT command - need seconds value
        const char *seconds = strtok_r(NULL, ",", &saveptr);

        if (seconds) {
          char cmd[256];
          snprintf(cmd, sizeof(cmd), "2,%s\n", seconds);
          strcat(commandBuffer, cmd);
          fprintf(stderr, "Added WAIT command: %s", cmd);
        }
      }
    }

    // Cleanup duplicated string
    free(rest);

    // Debug output
    printf("Drone %u command buffer: %s\n", i, commandBuffer);

    // Fork a new process for this drone
    pid_t pid = fork();

    if (pid < 0) {
      perror("Fork failed");
      fprintf(reportFile, "Fork failed");
      fclose(file);
      cleanupSimulation(sim);
      exit(EXIT_FAILURE);
    } else if (pid == 0) {
      drones(i, &sharedReport[i], drone->position, commandBuffer,
             &timeSyncSem[i]);
      exit(EXIT_SUCCESS);
    } else {
      // Parent process
      drone->pid = pid;
    }
  }

  fclose(file); // Close simulation file

  fprintf(stderr, "Starting simulation with timeout of %d seconds\n",
          sim->timeout);
  fprintf(reportFile, "Starting simulation with timeout of %d seconds\n",
          sim->timeout);

  // Initialize thread synchronization primitives
  initializeThreads();

  // Create and start threads
  if (createThreads() != 0) {
    fprintf(stderr, "Failed to start threads\n");
    fprintf(reportFile, "Failed to start threads\n");
    cleanupSimulation(sim);
    exit(EXIT_FAILURE);
  }

  // Record simulation start time
  time_t startTime = time(NULL);

  // Main simulation loop
  while (sim->isRunning && (time(NULL) - startTime) < sim->timeout) {
    // Check for termination signal
    if (terminationRequested) {
      printf("\nTermination signal received. Cleaning up...\n");
      fprintf(reportFile, "\nTermination signal received. Cleaning up...\n");
      break;
    }

    // Start of time step - notify all drones to proceed
    /*grid = (unsigned int *)realloc(grid,sim->maxX * sim->maxY * sim->maxZ *
    sim->currentSteps * sizeof(unsigned int));

    if (grid == NULL) {
      perror("Memory allocation failed for grid");
      fprintf(reportFile, "Memory allocation failed for grid");
      cleanupSimulation(sim);
      exit(EXIT_FAILURE);
    }
    */

    for (unsigned int i = 0; i < sim->numDrones; i++) {
      sem_post(
          &timeSyncSem[i]); // Notify each drone to proceed with the next step
    }
    sleep(1);
    for (unsigned int i = 0; i < sim->numDrones; i++) {
      pid_t result = waitpid(sim->drones[i].pid, NULL, WNOHANG);
      if (result)
        continue;
      struct timespec ts;
      clock_gettime(CLOCK_REALTIME, &ts);
      ts.tv_sec += 10; // Set timeout to 1 second
      if (sem_timedwait(&sharedReport[i].semLock, &ts) == -1) {
        if (errno == ETIMEDOUT) {
          fprintf(stderr,
                  "Semaphore wait timed out for drone %u, maybe finished, "
                  "skipping...\n",
                  i);
          fprintf(reportFile,
                  "Semaphore wait timed out for drone %u, maybe finished, "
                  "skipping...\n",
                  i);
          continue;
        } else {
          perror("Semaphore wait failed");
          fprintf(reportFile, "Semaphore wait failed for drone %u\n", i);
          cleanupSimulation(sim);
          exit(EXIT_FAILURE);
        }
      }
      // Parse position report from drone
      Report report = sharedReport[i].Report;
      sim->drones[report.droneID].position = report.currentPosition;
      // grid[(unsigned int)report.currentPosition.x*(unsigned
      // int)report.currentPosition.y*(unsigned
      // int)report.currentPosition.z*sim->currentSteps] = report.droneID;
      //   Log drone movement
      fprintf(stderr, "Time step %u: Drone %u moved to (%d,%d,%d)\n",
              sim->currentSteps, report.droneID, report.currentPosition.x,
              report.currentPosition.y, report.currentPosition.z);
      fprintf(reportFile, "Time step %u: Drone %u moved to (%d,%d,%d)\n",
              sim->currentSteps, report.droneID, report.currentPosition.x,
              report.currentPosition.y, report.currentPosition.z);

      // collisions was here - now in threads.c
    }

    // Check if all drones have finished their commands
    bool allDronesFinished = true;
    for (unsigned int i = 0; i < sim->numDrones; i++) {
      int status;
      pid_t result = waitpid(sim->drones[i].pid, &status, WNOHANG);
      if (result == 0) {
        // This drone is still running
        allDronesFinished = false;
        break;
      }
    }

    if (allDronesFinished) {
      printf("All drones have completed their command lists\n");
      fprintf(reportFile, "All drones have completed their command lists\n");
      break;
    }

    // Increment time step counter
    sim->currentSteps++;

    // Print time step for debugging
    printf("Moving to time step %u\n", sim->currentSteps);
  }

  // Check if simulation ended due to timeout
  if ((time(NULL) - startTime) >= sim->timeout) {
    printf("Simulation timeout reached (%d seconds)\n", sim->timeout);
    fprintf(reportFile, "Simulation timeout reached (%d seconds)\n",
            sim->timeout);
  }

  cleanupSimulation(sim);
}

// put this in other class maybe

void generateFinalReport(const char *filename) {
  FILE *file = fopen(filename, "w");
  if (!file) {
    perror("Failed to open final report file");
    return;
  }
  time_t now = time(NULL);
  char timeStr[64];
  strftime(timeStr, sizeof(timeStr), "%Y-%m-%d %H:%M:%S", localtime(&now));

  fprintf(file, "📄 FINAL SIMULATION REPORT\n");
  fprintf(file, "🕒 Generated on: %s\n", timeStr);
  fprintf(file, "🚁 Total drones: %u\n", sim->numDrones);
  fprintf(file, "🛑 Drones still active: %u\n", sim->dronesLeft);
  fprintf(
      file,
      "══════════════════════════════════════════════════════════════════\n");

  fprintf(file, "📋 DRONE STATUS REPORT:\n");
  for (unsigned int i = 0; i < sim->numDrones; i++) {
    DroneProcess *drone = &sim->drones[i];
    Report r = drone->lastReport.Report;

    fprintf(file, "  - Drone %u | Pos (%d, %d, %d) | Angle: %d | PID: %d\n",
            r.droneID, r.currentPosition.x, r.currentPosition.y,
            r.currentPosition.z, r.angle, drone->pid);
  }

  fprintf(file, "\n💥 COLLISION SUMMARY:\n");
  fprintf(file, "🔢 Total collisions: %d\n", collisionData.collisionCount);

  if (collisionData.collisionCount >= COLLISION_LIMIT) {
    fprintf(file, "❌ Validation: FAIL (collision limit reached)\n");
  } else {
    fprintf(file, "✅ Validation: PASS\n");
  }

  fprintf(
      file,
      "══════════════════════════════════════════════════════════════════\n");
  fprintf(file, "📁 Report saved to %s\n", filename);

  fclose(file);
}

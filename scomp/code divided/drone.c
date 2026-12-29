#include "drone.h"
#include "common.h"
#include "communication.h"
#include "signals.h"
#include <unistd.h>  // Added for usleep

extern volatile sig_atomic_t terminationRequested;

// Function to process a command and update drone position
void processCommand(Command command, Coords *currentPos) {
  switch (command.instruction) {
  case MOVE:
    currentPos->x += command.argument.coords.x;
    if (currentPos->x < 0 || (unsigned int) currentPos->x > sim->maxX) {
      fprintf(stderr, "Warning: Drone tried to move out of bounds in x direction (%d), clamping\n", currentPos->x);
      currentPos->x = (currentPos->x < 0) ? 0 : (int) sim->maxX; // Clamp to bounds
    }
    currentPos->y += command.argument.coords.y;
    if (currentPos->y < 0 || (unsigned int) currentPos->y > sim->maxY) {
      fprintf(stderr, "Warning: Drone tried to move out of bounds in y direction (%d), clamping\n", currentPos->y);
      currentPos->y = (currentPos->y < 0) ? 0 : (int) sim->maxY; // Clamp to bounds
    }
    currentPos->z += command.argument.coords.z;
    if (currentPos->z < 0 || (unsigned int) currentPos->z > sim->maxZ) {
      fprintf(stderr, "Warning: Drone tried to move out of bounds in z direction (%d), clamping\n", currentPos->z);
      currentPos->z = (currentPos->z < 0) ? 0 : (int) sim->maxZ; // Clamp to bounds
    }
    break;
  case ROTATE:
    // Print rotation information (doesn't actually affect position)
    fprintf(stderr, "Drone rotated by %d degrees\n", command.argument.angle);
    break;
  case WAIT:
    // Pause execution for specified duration
    sleep(command.argument.seconds);
    break;
  default:
    // Unknown instruction - log error but don't crash
    fprintf(stderr, "Warning: Ignoring unknown instruction type\n");
    break;
  }
}

// Function to validate and clean command string
void cleanCommandString(char *str) {
  if (str == NULL) return;
  
  // Remove any trailing whitespace or newlines
  char *end = str + strlen(str) - 1;
  while (end > str && (*end == '\n' || *end == '\r' || *end == ' ' || *end == '\t')) {
    *end = '\0';
    end--;
  }
  
  // Remove any leading whitespace
  char *start = str;
  while (*start && (*start == ' ' || *start == '\t')) {
    start++;
  }
  
  if (start != str) {
    memmove(str, start, strlen(start) + 1);
  }
}

// Main drone process function - runs in child process
void drones(unsigned int droneID, LockableReport *lastReport, Coords startingPos, const char *commandList, sem_t *timeSyncSem) {
  // Set up signal handling for this drone process
  struct sigaction sa = {0};
  sa.sa_handler = signalHandler;
  sigaddset(&sa.sa_mask, SIGINT);
  sigaddset(&sa.sa_mask, SIGTERM);
  sigaddset(&sa.sa_mask, SIGUSR1);
  sigaction(SIGTERM, &sa, NULL);
  sigaction(SIGINT, &sa, NULL);
  sigaction(SIGUSR1, &sa, NULL);

  // Initialize drone position to starting position
  Coords currentPos = startingPos;

  // Parse command list into array of individual commands
  char *cmdCopy = strdup(commandList);  // Create a copy to avoid modifying the original
  char *commands[1000];  // Array to store individual commands
  int cmdCount = 0;

  // Parse commands into array by splitting on newlines
  const char *token = strtok(cmdCopy, "\n");
  while (token != NULL && cmdCount < 1000) {
    commands[cmdCount] = strdup(token);
    cleanCommandString(commands[cmdCount]);  // Clean the command string
    cmdCount++;
    token = strtok(NULL, "\n");
  }

  int currentCmdIndex = 0;  // Track which command to execute next

  // Main execution loop - process commands one by one
  while (currentCmdIndex < cmdCount && !terminationRequested) {
      sem_wait(timeSyncSem);  // Wait for parent process to signal next step
    // Execute next command in sequence if it's not empty
    if (commands[currentCmdIndex] && strlen(commands[currentCmdIndex]) > 0) {
      Command cmd = deserializeCommand(commands[currentCmdIndex]);
      processCommand(cmd, &currentPos);
    }

    // Report position back to parent process
    Report report = {0};
    report.droneID = droneID;
    report.currentPosition = currentPos;
    lastReport->Report = report;
    sem_post(&lastReport->semLock);  // Signal parent process that report is ready
    // Move to next command
    currentCmdIndex++;
    fprintf(stderr, "Drone %u executing command %d: %s\n",
            droneID, currentCmdIndex, commands[currentCmdIndex - 1]);
  }

  // Clean up memory
  for(int i = 0; i < cmdCount; i++) {
    free(commands[i]);
  }
  free(cmdCopy);
  sem_destroy(&lastReport->semLock);  // Clean up semaphore

  //write to stderr
  fprintf(stderr, "Drone %u finished execution at position (%d, %d, %d), last command index %d\n",
          droneID, currentPos.x, currentPos.y, currentPos.z, currentCmdIndex);
  exit(EXIT_SUCCESS);
}
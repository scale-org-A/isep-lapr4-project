#include "threads.h"
#include "simulation.h"
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <signal.h>
#include <time.h>
#include <errno.h>
#include <sys/types.h>
#include <string.h>


CollisionData collisionData = {
  PTHREAD_MUTEX_INITIALIZER,
  PTHREAD_COND_INITIALIZER,
  0,
  false,
  {{false}} // Initialize collisionTracking array
};
pthread_mutex_t reportMutex;
pthread_t collisionsThread;
pthread_t reportGenerationThread;

volatile bool threadsRunning = true;

extern FILE *reportFile;
extern FILE *collisionsFile;
extern Simulation *sim;

//for the collisions:
//side note: they are verified by the square distance: if they are too close, they are most definetly bound to collide, therefore a collision is detected through that method
void* collisionsThreadFunc(void* arg) {
  (void)arg;
  fprintf(reportFile, "Collision detection thread started\n");

  //the limit to know when a collision is bound to happen:
  int collisionDistance = 35;
  int collisionDistanceSquared = collisionDistance * collisionDistance;

  bool collisionTracking[MAX_DRONES][MAX_DRONES]; //to know which drones have already collided
  memset(collisionTracking, 0, sizeof(collisionTracking));

  Coords lastPositions[MAX_DRONES]; //to know all the positions of the simulation
  memset(lastPositions, 0, sizeof(lastPositions));

  while (threadsRunning) {
    sleep(1);

    if (!sim || !sim->isRunning) {
      continue;
    }

    bool collisionFound = false;

    pthread_mutex_lock(&collisionData.mutex);

    bool limitReached = false;
    for (unsigned int i = 0; i < sim->numDrones && i < MAX_DRONES && !limitReached; i++) {
      for (unsigned int j = i + 1; j < sim->numDrones && j < MAX_DRONES && !limitReached; j++) {
        const Coords *pi = &sim->drones[i].position;  // Getting coordinates of drone i
        const Coords *pj = &sim->drones[j].position;  // Getting coordinates of drone j

        int dx = pi->x - pj->x;
        int dy = pi->y - pj->y;
        int dz = pi->z - pj->z;
        int squaredDistance = dx*dx + dy*dy + dz*dz;

        //if they are too close and if they havent collided before:
        if (squaredDistance <= collisionDistanceSquared && i < MAX_DRONES && j < MAX_DRONES && !collisionTracking[i][j]) {
          collisionTracking[i][j] = true;
          collisionTracking[j][i] = true;

          collisionData.collisionCount++;
          collisionFound = true;

          fprintf(collisionsFile, "Collision detected between Drone %u and Drone %u at positions (%d,%d,%d) and (%d,%d,%d)\n",
                  i, j, pi->x, pi->y, pi->z, pj->x, pj->y, pj->z);
          fprintf(collisionsFile, "  Distance: %d (threshold: %d)\n", squaredDistance, collisionDistanceSquared);
          fflush(collisionsFile);
          kill(sim->drones[i].pid, SIGUSR1); //signal both drones
          kill(sim->drones[j].pid, SIGUSR1);


          if (collisionData.collisionCount >= COLLISION_LIMIT) { //if the limit has been reached, then the simulation stops
            fprintf(collisionsFile, "ERROR: Collision limit reached (%d). Terminating all.\n", COLLISION_LIMIT);
            fflush(collisionsFile);

            for (unsigned int k = 0; k < sim->numDrones; k++) {
              kill(sim->drones[k].pid, SIGTERM);
            }

            collisionData.limitReached = true;
            sim->isRunning = false;
            limitReached = true;

            //signal the simulation that it should terminate:
            for (unsigned int k = 0; k < sim->numDrones; k++) {
              if (timeSyncSem != NULL) {
                sem_post(&timeSyncSem[k]);
              }
            }
          }
        }
      }
    }

    //to signal the report thread upon a collision
    if (collisionFound) {
      pthread_cond_signal(&collisionData.collisionDetected);
    }

    pthread_mutex_unlock(&collisionData.mutex);
  }

  fprintf(reportFile, "Collision detection thread exiting\n");
  return NULL;
}

void* reportGenerationThreadFunc(void* arg) {
  (void)arg;
  fprintf(reportFile, "🚁 ═══════════════════════════════════════════════════════════════\n");
  fprintf(reportFile, "🎯 DRONE COLLISION MONITORING SYSTEM - REPORT THREAD STARTED 🎯\n");
  fprintf(reportFile, "🚁 ═══════════════════════════════════════════════════════════════\n");
  fflush(reportFile);

  int reportCounter = 1;
  time_t startTime = time(NULL);

  while (threadsRunning) {
    pthread_mutex_lock(&collisionData.mutex);

    while (threadsRunning && !collisionData.limitReached) {
      struct timespec ts;
      clock_gettime(CLOCK_REALTIME, &ts);
      ts.tv_sec += 1; // 1 second timeout

      int ret = pthread_cond_timedwait(&collisionData.collisionDetected, &collisionData.mutex, &ts);

      // If we got a signal or timeout, break out and check conditions
      if (ret == 0 || ret == ETIMEDOUT) {
        break;
      }
    }

    if (collisionData.collisionCount > 0) {
      pthread_mutex_lock(&reportMutex);

      time_t currentTime = time(NULL);
      struct tm *timeInfo = localtime(&currentTime);
      char timeStr[64];
      strftime(timeStr, sizeof(timeStr), "%Y-%m-%d %H:%M:%S", timeInfo);

      // Beautiful report header
      fprintf(reportFile, "\n");
      fprintf(reportFile, "💥 ╔══════════════════════════════════════════════════════════════╗ 💥\n");
      fprintf(reportFile, "💥 ║                    COLLISION REPORT #%-3d                     ║ 💥\n", reportCounter++);
      fprintf(reportFile, "💥 ╠══════════════════════════════════════════════════════════════╣ 💥\n");
      fprintf(reportFile, "🕐 ║ Timestamp: %-49s ║\n", timeStr);
      fprintf(reportFile, "⏱️ ║ Runtime: %-43ld seconds ║\n", currentTime - startTime);
      fprintf(reportFile, "🎯 ║ Active Drones: %-45u ║\n", sim ? sim->numDrones : 0);
      fprintf(reportFile, "💥 ║ Total Collisions: %-42d ║\n", collisionData.collisionCount);
      
      // Status indicator
      if (collisionData.collisionCount < COLLISION_LIMIT / 4) {
        fprintf(reportFile, "✅ ║ Safety Status: EXCELLENT (Low collision rate)                ║\n");
      } else if (collisionData.collisionCount < COLLISION_LIMIT / 2) {
        fprintf(reportFile, "⚠️ ║ Safety Status: MODERATE (Watch collision rate)               ║\n");
      } else if (collisionData.collisionCount < COLLISION_LIMIT * 3/4) {
        fprintf(reportFile, "🔶 ║ Safety Status: HIGH RISK (Critical collision rate)           ║\n");
      } else {
        fprintf(reportFile, "🚨 ║ Safety Status: DANGER ZONE (Near collision limit!)           ║\n");
      }

      // Progress bar for collision limit
      int progress = (collisionData.collisionCount * 20) / COLLISION_LIMIT;
      fprintf(reportFile, "📊 ║ Collision Progress: [");
      for (int i = 0; i < 20; i++) {
        if (i < progress) {
          fprintf(reportFile, "█");
        } else {
          fprintf(reportFile, "░");
        }
      }
      fprintf(reportFile, "]               %d/%d ║\n", collisionData.collisionCount, COLLISION_LIMIT);

      if (collisionData.limitReached) {
        fprintf(reportFile, "🚨 ╠══════════════════════════════════════════════════════════════╣ 🚨\n");
        fprintf(reportFile, "💀 ║                    ⚠️  CRITICAL ALERT ⚠️                     ║ 💀\n");
        fprintf(reportFile, "💀 ║          COLLISION LIMIT REACHED - TERMINATING ALL!          ║ 💀\n");
        fprintf(reportFile, "🚨 ╚══════════════════════════════════════════════════════════════╝ 🚨\n");
      } else {
        fprintf(reportFile, "💥 ╚══════════════════════════════════════════════════════════════╝ 💥\n");
      }

      // Additional statistics
      if (collisionData.collisionCount > 0) {
        double collisionRate = (double)collisionData.collisionCount / (double)(currentTime - startTime + 1);
        fprintf(reportFile, "📈 Collision Rate: %.2f collisions/second\n", collisionRate);
        
        int remainingLimit = COLLISION_LIMIT - collisionData.collisionCount;
        if (remainingLimit > 0) {
          fprintf(reportFile, "🎯 Remaining until limit: %d collisions\n", remainingLimit);
          if (collisionRate > 0) {
            double timeToLimit = (double)remainingLimit / collisionRate;
            fprintf(reportFile, "⏰ Estimated time to limit: %.1f seconds\n", timeToLimit);
          }
        }
      }

      fprintf(reportFile, "🌟 ════════════════════════════════════════════════════════════════\n");
      fflush(reportFile);

      pthread_mutex_unlock(&reportMutex);
    }

    pthread_mutex_unlock(&collisionData.mutex);

    //if nothing is running, then we terminate this thread also
    if (!threadsRunning) {
      break;
    }
  }

  // Final beautiful shutdown message
  pthread_mutex_lock(&reportMutex);
  
  time_t endTime = time(NULL);
  struct tm *endTimeInfo = localtime(&endTime);
  char endTimeStr[64];
  strftime(endTimeStr, sizeof(endTimeStr), "%Y-%m-%d %H:%M:%S", endTimeInfo);
  
  fprintf(reportFile, "\n");
  fprintf(reportFile, "🎭 ╔══════════════════════════════════════════════════════════════╗ 🎭\n");
  fprintf(reportFile, "🎭 ║              REPORT GENERATION THREAD SHUTDOWN               ║ 🎭\n");
  fprintf(reportFile, "🎭 ╠══════════════════════════════════════════════════════════════╣ 🎭\n");
  fprintf(reportFile, "✨ ║ Total drones: %-46u ║\n", sim ? sim->numDrones : 0);
  fprintf(reportFile, "🎭 ║ Total collisions: %-42d ║\n", collisionData.collisionCount);
  fprintf(reportFile, "👋 ║ Shutdown Time: %-45s ║\n", endTimeStr);
  fprintf(reportFile, "📊 ║ Total Reports Generated: %-35d ║\n", reportCounter - 1);
  fprintf(reportFile, "⏱️ ║ Thread Uptime: %-37ld seconds ║\n", endTime - startTime + 1);
  fprintf(reportFile, "✨ ║ Final Status: GRACEFUL SHUTDOWN                              ║\n");
  fprintf(reportFile, "🎭 ╚══════════════════════════════════════════════════════════════╝ 🎭\n");
  fprintf(reportFile, "🌟 Thank you for using the Drone Collision Monitoring System! 🌟\n");
  fflush(reportFile);

  pthread_mutex_unlock(&reportMutex);

  return NULL;
}

//to init the threads:
void initializeThreads() {
  pthread_mutex_lock(&collisionData.mutex);
  collisionData.collisionCount = 0;
  collisionData.limitReached = false;
  pthread_mutex_unlock(&collisionData.mutex);

  threadsRunning = true;
}

//to create the threads:
int createThreads() {
  if (pthread_create(&collisionsThread, NULL, collisionsThreadFunc, NULL) != 0) {
    perror("Failed to create collision detection thread");
    fprintf(reportFile, "Failed to create collision detection thread\n");
    return -1;
  }
  if (pthread_create(&reportGenerationThread, NULL, reportGenerationThreadFunc, NULL) != 0) {
    perror("Failed to create report generation thread");
    fprintf(reportFile, "Failed to create report generation thread\n");
    return -1;
  }

  return 0;
}

//to terminate the threads:
void terminateThreads() {
  threadsRunning = false;

  if (collisionsThread) {
    pthread_join(collisionsThread, NULL);
  }

  if (reportGenerationThread) {
    pthread_mutex_lock(&collisionData.mutex);
    pthread_cond_signal(&collisionData.collisionDetected);
    pthread_mutex_unlock(&collisionData.mutex);

    pthread_join(reportGenerationThread, NULL);
  }
}

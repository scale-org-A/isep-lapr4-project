/* common.h */
#ifndef COMMON_H
#define COMMON_H

#define _XOPEN_SOURCE 700
#include <signal.h>
#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <time.h>
#include <unistd.h>
#include <sys/time.h>
#include <sys/fcntl.h>
#include <sys/shm.h>
#include <sys/mman.h>
#include <semaphore.h>
#include <errno.h>
#include <pthread.h>

#define MAX_DRONES 100
#define COLLISION_LIMIT 3

// Structure to represent 3D coordinates
typedef struct {
  int x;
  int y;
  int z;
} Coords;

// Enumeration to define possible drone instructions
typedef enum {
  MOVE,   // Move drone to new position
  ROTATE, // Rotate drone by specified angle
  WAIT    // Wait for specified duration
} Instruction;

// Union to represent different argument types for different instructions
typedef union {
  Coords coords;  // Coordinates for MOVE instruction
  int angle;      // Angle for ROTATE instruction
  unsigned int seconds;    // Seconds for WAIT instruction
} Argument;

// Structure to represent a complete drone command
typedef struct {
  Instruction instruction;  // Type of instruction
  Argument argument;        // Arguments for the instruction
} Command;

// Structure for drone position reporting
typedef struct {
  unsigned int droneID;             // ID of the drone
  Coords currentPosition;  // Current position of the drone
  int angle;               // Current angle of the drone
} Report;

typedef struct {
  sem_t semLock;
  Report Report;
} LockableReport;

// Structure to track drone process information
typedef struct {
  unsigned int id;                  // ID of the drone
  pid_t pid;               // Process ID of the drone process
  Coords position;         // Current position of the drone
  LockableReport lastReport;       // Last reported position and angle
} DroneProcess;

// Structure containing the entire simulation state
typedef struct {
  unsigned int maxX;                // Maximum X coordinate of simulation space
  unsigned int maxY;                // Maximum Y coordinate of simulation space
  unsigned int maxZ;                // Maximum Z coordinate of simulation space
  int timeout;             // Maximum simulation runtime in seconds
  unsigned int numDrones;           // Number of drones in simulation
  unsigned int dronesLeft;          // Number of drones still active
  DroneProcess *drones;    // Array of drone processes
  bool isRunning;          // Flag indicating if simulation is running

  int timeStepMs;          // Duration of each time step in milliseconds
  unsigned int currentSteps; // Current time step counter
} Simulation;

//need a struct to do the communication of the collision data with the report
typedef struct {
  pthread_mutex_t mutex;            //ensure one thread is only working when detecting collisions
  pthread_cond_t collisionDetected; //the condition variable when a collision happens
  int collisionCount;               //count collisions
  int limitReached;                 //to trigger the termination
  bool collisionTracking[MAX_DRONES][MAX_DRONES]; //to which drones already collided
} CollisionData;

// Global termination flag
extern volatile sig_atomic_t terminationRequested;

extern sem_t *timeSyncSem;

extern Simulation *sim;

//for the threads:
extern CollisionData collisionData;
extern pthread_mutex_t reportMutex;
extern pthread_t collisionDetectionThread;
extern pthread_t reportGenerationThread;

#endif // COMMON_H

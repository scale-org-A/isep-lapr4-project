#ifndef DRONE_H
#define DRONE_H

#include "common.h"

// Function to process a command and update drone position
void processCommand(Command command, Coords *currentPos);

// Main drone process function
void drones(unsigned int droneID, LockableReport *lastReport, Coords startingPos, const char *commandList,sem_t *timeSyncSem);

#endif // DRONE_H
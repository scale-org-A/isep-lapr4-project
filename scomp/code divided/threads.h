#ifndef THREADS_H
#define THREADS_H

#include "common.h"


void* collisionDetectionThreadFunc(void* arg);
void* reportGenerationThreadFunc(void* arg);
void initializeThreads();
void terminateThreads();
int createThreads();


extern CollisionData collisionData;
extern pthread_mutex_t reportMutex;
extern pthread_t collisionDetectionThread;
extern pthread_t reportGenerationThread;
extern volatile bool threadsRunning;

#endif

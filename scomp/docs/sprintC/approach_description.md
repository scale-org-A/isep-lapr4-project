# Approach Description for User Stories - Sprint C

## Overview

This document describes the approach followed for implementing each User Story (US) in the hybrid simulation system for Sprint C. The focus is on implementing a multithreaded parent process with child drone processes communicating through shared memory, with dedicated threads for collision detection and report generation.

## US361: Initialize Hybrid Simulation Environment with Shared Memory

### Approach
- Implemented a hybrid system combining multithreaded parent process with child drone processes
- Created shared memory segments for inter-process communication
- Established semaphores for synchronization between processes
- Designed a dedicated threading architecture within the parent process

### Implementation Details
- Created shared memory mapping using `mmap()` for drone reports and time synchronization
- Implemented `LockableReport` structure with semaphores for thread-safe communication
- Set up time synchronization semaphores array for coordinating drone processes
- Built robust initialization system in `simulation.c` that properly allocates and initializes shared memory
- Created error handling for shared memory allocation failures
- Designed proper cleanup mechanisms for shared memory and semaphores

## US362: Implement Function-Specific Threads in the Parent Process

### Approach
- Designed dedicated thread architecture with specialized functions
- Created collision detection thread for continuous monitoring
- Implemented report generation thread for real-time reporting
- Established thread coordination using mutexes and condition variables

### Implementation Details
- Created `collisionsThreadFunc()` for continuous collision detection in `threads.c`
- Implemented `reportGenerationThreadFunc()` for comprehensive reporting
- Built thread creation system with proper error handling in `createThreads()`
- Designed thread-safe data structures with `CollisionData` structure
- Implemented proper thread lifecycle management with initialization and termination
- Used `pthread_create()` for spawning dedicated threads with specific responsibilities

## US363: Notify Report Thread via Condition Variables upon Collision

### Approach
- Implemented condition variable-based notification system
- Created real-time communication between collision detection and report generation threads
- Designed thread-safe collision event processing
- Built comprehensive collision event logging system

### Implementation Details
- Used `pthread_cond_signal()` to notify report thread when collisions are detected
- Implemented `pthread_cond_timedwait()` in report thread for responsive collision handling
- Created `CollisionData` structure with `pthread_cond_t collisionDetected` condition variable
- Built mutex-protected critical sections to ensure thread-safe notification
- Designed timeout mechanism to prevent thread blocking
- Implemented proper mutex locking/unlocking protocol around condition variable operations

## US364: Enforce Step-by-Step Simulation Synchronization

### Approach
- Implemented semaphore-based synchronization for time step progression
- Created barrier system to ensure all drones advance in lockstep
- Designed time step coordination between parent threads and child processes
- Built timeout mechanisms for non-responsive drones

### Implementation Details
- Created `timeSyncSem` array of semaphores for per-drone synchronization
- Implemented semaphore wait operations with timeout in main simulation loop
- Built step-by-step progression control using `sem_timedwait()` for reliable synchronization
- Created proper error handling for semaphore operations
- Designed graceful handling of finished drones using timeout mechanisms
- Used shared memory for position updates synchronized by semaphores

## US365: Generate and Store Final Simulation Report

### Approach
- Implemented comprehensive reporting system with real-time updates
- Created structured report format with safety indicators
- Designed collision tracking and statistical analysis
- Built file-based persistence for simulation results

### Implementation Details
- Created detailed reporting system in `reportGenerationThreadFunc()` with beautiful formatting
- Implemented collision count tracking and safety status indicators
- Built progress bar visualization for collision limits
- Created timestamped reports with runtime statistics
- Designed collision rate analysis and trend reporting
- Implemented file-based report storage for post-simulation analysis
- Built comprehensive final report generation in `generateFinalReport()`

## Technical Architecture Highlights

### Shared Memory Implementation
- Used `mmap()` with `MAP_SHARED` for cross-process communication
- Implemented `LockableReport` structures with embedded semaphores
- Created efficient memory layout for drone position sharing

### Threading Architecture
- Collision detection thread: Continuous monitoring with configurable collision distance
- Report generation thread: Real-time reporting with condition variable notifications
- Main thread: Simulation coordination and drone process management

### Synchronization Mechanisms
- Semaphores for time step synchronization between processes
- Mutexes for thread-safe access to shared data structures
- Condition variables for event-driven thread communication

### Safety and Error Handling
- Comprehensive collision limit enforcement with automatic termination
- Timeout mechanisms for non-responsive processes
- Graceful degradation when drones finish execution
- Robust error reporting and logging throughout the system 
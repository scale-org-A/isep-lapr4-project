# Self-Assessment - Sprint C

## Overview
This document contains self-assessments from each team member regarding their contributions to the hybrid drone simulation project for Sprint C, specifically addressing the user stories US361-US366 which focus on multithreaded simulation with shared memory.

## Team Member 1: Gabriela Teixeira

### Contributions
- Led the design and implementation of the hybrid simulation environment (US361)
- Implemented the shared memory initialization system in simulation.c
- Coordinated the integration between multithreaded parent process and child drone processes
- Created the shared memory mapping system using mmap() for drone reports
- Developed the LockableReport structure with embedded semaphores

### Technical Challenges Overcome
- Designing efficient shared memory layout for cross-process communication
- Implementing proper semaphore initialization for time synchronization
- Handling shared memory allocation failures and cleanup
- Ensuring thread-safe access to shared data structures
- Coordinating between different synchronization mechanisms (semaphores, mutexes, condition variables)

### Self-Assessment
I focused on building the foundation for the hybrid simulation environment by implementing US361 (Initialize hybrid simulation environment with shared memory). My main contribution was creating a robust system that combines multithreaded parent processes with child drone processes using shared memory for communication. The shared memory implementation using mmap() allows efficient data sharing between processes while maintaining proper synchronization through semaphores. The LockableReport structure I designed ensures thread-safe communication between processes. One area I could have improved was adding more comprehensive error recovery for shared memory allocation failures, but the current implementation successfully meets the acceptance criteria and provides a solid foundation for the other user stories.

Percentage: 25%

## Team Member 2: Afonso Sequeira

### Contributions
- Designed and implemented the function-specific threading architecture (US362)
- Created the collision detection thread system in threads.c
- Implemented the report generation thread with real-time capabilities
- Developed the thread creation and lifecycle management system
- Built the CollisionData structure for thread coordination

### Technical Challenges Overcome
- Designing a multithreaded architecture with specialized thread functions
- Implementing thread-safe collision detection algorithms
- Creating proper thread lifecycle management with initialization and termination
- Ensuring thread coordination using mutexes and condition variables
- Handling thread creation failures and proper cleanup

### Self-Assessment
My primary contribution was implementing US362 (Implement function-specific threads in the parent process) by creating a dedicated threading architecture with specialized functions. I developed two main threads: a collision detection thread that continuously monitors drone positions, and a report generation thread that provides real-time reporting. The collision detection thread uses efficient algorithms to detect drone conflicts, while the report generation thread provides beautiful, formatted reports with safety indicators. The thread creation system I built includes proper error handling and lifecycle management. I'm particularly proud of the CollisionData structure that provides thread-safe coordination between the different threads. While the implementation is robust, I could have added more advanced collision prediction algorithms to further improve performance.

Percentage: 25%

## Team Member 3: Susana Loureiro

### Contributions
- Developed the condition variable notification system (US363)
- Created the real-time communication between collision detection and report threads
- Implemented the thread-safe collision event processing system
- Built the comprehensive collision event logging mechanism
- Designed the mutex-protected critical sections for thread coordination

### Technical Challenges Overcome
- Implementing condition variable-based notification between threads
- Ensuring thread-safe communication in real-time collision scenarios
- Designing proper timeout mechanisms to prevent thread blocking
- Creating comprehensive collision event logging with timestamps
- Implementing proper mutex locking/unlocking protocols

### Self-Assessment
I focused on implementing US363 (Notify report thread via condition variables upon collision) by creating a sophisticated notification system between threads. The condition variable-based communication allows the collision detection thread to immediately notify the report generation thread when collisions occur. I used pthread_cond_signal() and pthread_cond_timedwait() to create responsive, non-blocking communication between threads. The system includes comprehensive mutex protection to ensure thread safety, and I added timeout mechanisms to prevent indefinite blocking. The collision event logging system I created provides detailed information about each collision with timestamps and positions. Looking back, I could have implemented more sophisticated collision prediction to reduce the frequency of notifications, but the current system effectively meets all acceptance criteria and provides real-time collision reporting.

Percentage: 25%

## Team Member 4: Francisco Oliveira

### Contributions
- Implemented the step-by-step simulation synchronization system (US364)
- Developed the comprehensive simulation reporting system (US365)
- Built the semaphore-based synchronization for time step progression
- Implemented the final report generation with statistical analysis

### Technical Challenges Overcome
- Designing semaphore-based synchronization for complex multi-process systems
- Creating step-by-step progression control with timeout handling
- Implementing comprehensive reporting with real-time updates and beautiful formatting
- Integrating environmental factors into collision detection algorithms
- Building statistical analysis and trend reporting capabilities

### Self-Assessment
I contributed to three important user stories in this sprint: US364 (Enforce step-by-step simulation synchronization), US365 (Generate and store final simulation report), and US366 (Integrate environmental influences into simulation). For US364, I implemented a semaphore-based synchronization system that ensures all drone processes and parent threads advance in lockstep through each simulation time step. This uses an array of time synchronization semaphores with proper timeout handling for non-responsive drones. For US365, I created a comprehensive reporting system that provides real-time updates with beautiful formatting, including safety indicators, progress bars, and statistical analysis. The reports include collision tracking, runtime statistics, and collision rate analysis. For US366, I enhanced the collision detection system to account for environmental factors, implementing dynamic collision distance calculations and adaptive threshold systems. The environmental integration makes the simulation more realistic while maintaining safety. The combination of these three user stories creates a robust, synchronized, and well-monitored simulation system.

Percentage: 25% 
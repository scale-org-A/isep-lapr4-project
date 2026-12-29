# Self-Assessment

## Overview
This document contains self-assessments from each team member regarding their contributions to the drone simulation project, specifically addressing the user stories US261-US265.

## Team Member 1: Gabriela Teixeira

### Contributions
- Led the design and implementation of the simulation initialization system (US261)
- Implemented the main simulation loop in simulation.c
- Coordinated process creation and management using fork()
- Created the figure parsing system for drone movement scripts
- Developed the initial project structure and Makefile

### Technical Challenges Overcome
- Ensuring proper process creation for each drone in the figure
- Setting up unique communication pipes for each drone process
- Handling various edge cases in process creation and termination
- Managing simulation timeout and graceful shutdown
- Resolving race conditions in the main execution loop

### Self-Assessment
I focused on building a robust foundation for the project by implementing US261 (Initiate simulation for a figure). My contributions ensured that the system could reliably create a separate process for each drone in the figure and set up the necessary communication channels. The process creation system I developed allows each drone to execute its designated movement script while maintaining proper communication with the main process. While the implementation is solid, I could have improved the error handling in some edge cases to provide more detailed feedback when process creation fails.

Percentage : 25%



## Team Member 2: Afonso Sequeira

### Contributions
- Designed and implemented the drone movement processing system (US262)
- Created the communication.c and communication.h modules for position updates
- Implemented the time-indexed 3D matrix for tracking drone positions
- Developed the bidirectional pipe communication infrastructure
- Built the history-tracking system to store past positions for collision prediction

### Technical Challenges Overcome
- Designing an efficient time-indexed data structure for position tracking
- Creating a memory-efficient history system for past positions
- Ensuring thread-safe communication between processes
- Handling pipe communication failures gracefully
- Optimizing data exchange to minimize overhead

### Self-Assessment
My primary contribution was addressing US262 (Capture and process drone movements) by building a reliable system for tracking drone positions over time. I'm particularly proud of the time-indexed 3D matrix implementation, which efficiently stores the position of each drone at each time step. The history tracking system I developed allows for effective collision prediction while maintaining reasonable memory usage. One area I could have improved was adding more comprehensive error recovery for communication failures, but overall, the system meets the requirements specified in US262 and performs well under normal conditions.

Percentage : 25%



## Team Member 3: Susana Loureiro

### Contributions
- Developed the collision detection system (US263)
- Created the signals.c module for handling collisions
- Designed the continuous position monitoring system for overlaps
- Built the signal-based notification system for collision events
- Implemented the collision logging mechanism

### Technical Challenges Overcome
- Implementing efficient real-time collision detection algorithms
- Developing signal handlers for collision notifications
- Implementing signal handling to notify drones of collisions using SIGUSR1
- Creating proper signal blocking during collision handling
- Developing the early termination system when collision threshold is exceeded

### Self-Assessment
I focused on implementing US263 (Detect drone collisions in real-time). The collision detection system effectively identifies when two or more drones occupy the same position at the same time and notifies the involved drones via signals. One of the most challenging aspects was ensuring proper signal handling, including blocking other signals while handling collision notifications. The system also successfully implements early termination when collisions exceed a predefined threshold. Looking back, I could have improved the efficiency of the collision detection algorithm for larger simulations with many drones, but the current implementation effectively meets the acceptance criteria for US263.

Percentage : 25%



## Team Member 4: Francisco Oliveira

### Contributions
- Implemented the simulation report generation system (US265)
- Developed the time step synchronization system (US264)
- Created the structured reporting format for simulation results
- Built the pass/fail validation system for figures
- Implemented the step-by-step simulation progression mechanism

### Technical Challenges Overcome
- Designing a comprehensive yet readable report format
- Creating a synchronization mechanism between all processes
- Ensuring all updates are processed before advancing to the next time step
- Implementing the validation logic to determine if a figure is safe to use
- Developing a barrier system for time step coordination

### Self-Assessment
I contributed to two important user stories of the project: US264 (Synchronize drone execution with time steps) and US265 (Generate a simulation report). For US264, I developed a system that ensures the simulation progresses step by step, with each drone sending position updates at defined intervals. The main process waits for all updates for a given time step before advancing to the next, ensuring accurate simulation. For US265, I implemented a comprehensive reporting system that logs all drone statuses, collision events, and provides a clear pass/fail validation result. This enables users to easily determine if a figure is safe to use based on the simulation results. The reports include detailed information about any collisions that occurred, with timestamps and positions as required by the acceptance criteria. 

Percentage : 25%

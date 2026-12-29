# Approach Description for User Stories

## Overview

This document describes the approach followed for implementing each User Story (US) in the drone simulation project.

## US261: Initiate Simulation for a Figure

### Approach
- Implemented a parent-child process architecture using fork()
- Created a separate process for each drone in the figure
- Designed a system for parsing and executing movement scripts
- Established pipe-based communication channels between processes

### Implementation Details
- Created a robust process creation system in simulation.c that forks for each drone
- Implemented proper error handling for process creation failures
- Set up unique communication pipes for each drone process
- Developed a mechanism for each drone to execute its designated movement script
- Built a data structure in the main process to track all drone positions

## US262: Capture and Process Drone Movements

### Approach
- Implemented position reporting from drone processes to the main process
- Developed a time-indexed 3D matrix to track drone positions
- Created a history-tracking system to store past positions
- Built serialization/deserialization for position data exchange

### Implementation Details
- Created bidirectional pipes for each drone to communicate with the main process
- Implemented the position update reporting mechanism in communication.c
- Developed a time-indexed spatial grid to efficiently track all drone positions
- Built a history system that maintains past positions for collision prediction
- Designed an efficient data structure that balances memory usage with lookup speed

## US263: Detect Drone Collisions in Real-Time

### Approach
- Implemented continuous position monitoring for overlaps
- Developed a signal-based notification system for collision events
- Created a comprehensive collision logging system
- Implemented early termination when collision threshold is exceeded

### Implementation Details
- Developed the collisions.c module with efficient detection algorithms
- Implemented signal handling to notify drones of collisions using SIGUSR1
- Created signal blocking during collision handling
- Added collision event logging to a dedicated file
- Implemented a threshold system that terminates simulation when too many collisions occur
- Built proper signal handlers in the drone processes to respond to collision notifications

## US264: Synchronize Drone Execution with Time Steps

### Approach
- Implemented a step-by-step simulation progression
- Created a synchronization mechanism between all processes
- Developed a system to ensure all updates are processed before advancing
- Built a timing mechanism for consistent execution pacing

### Implementation Details
- Developed a time step controller in the main simulation loop
- Implemented position reporting at defined intervals from each drone
- Created barriers to ensure all drones report before advancing to the next step
- Used signals to coordinate the progression of time steps across all processes
- Built a select()-based gathering system for position updates from all drones

## US265: Generate a Simulation Report

### Approach
- Implemented comprehensive logging throughout the simulation
- Created a structured report format for simulation results
- Developed a pass/fail validation system for figures
- Built a collision recording system with timestamps and positions

### Implementation Details
- Created a dedicated reporting file writer in simulation.c
- Implemented structured logging of all drone statuses and execution details
- Built a detailed collision logging system with timestamps and specific positions
- Added a validation summary indicating whether the figure passed or failed
- Created human-readable formatting for easy analysis of results

## US266: Incorporate Environmental Factors

### Approach
- Implemented environmental condition loading from external files
- Created a system to distribute environmental updates to drone processes
- Developed path adaptation algorithms based on environmental factors
- Enhanced collision detection to account for environmental deviations

### Implementation Details
- Added environmental configuration file parsing in the simulation initialization
- Implemented periodic updates of environmental conditions via pipes
- Created path modification algorithms that adjust drone movement based on factors like wind
- Enhanced the collision detection system to consider trajectory deviations
- Built a flexible environmental model that can simulate various conditions 
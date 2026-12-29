# Solution Component Diagram - Sprint C

## General Architecture
The hybrid drone simulation consists of a multithreaded parent process communicating with child drone processes through shared memory segments. The parent process contains dedicated threads for collision detection and report generation, while using semaphores for synchronization.

## PlantUML Diagram

![Diagram](diagram.png)

## Main Components

### Parent Process Architecture
1. **Main Thread (simulation.c)**
   - Coordinates the overall simulation execution
   - Manages shared memory allocation and initialization
   - Controls time step progression and synchronization
   - Handles drone process lifecycle management

2. **Collision Detection Thread (threads.c)**
   - Continuously monitors drone positions in shared memory
   - Detects overlapping positions using distance calculations
   - Signals collision events to report generation thread
   - Enforces collision limits and emergency termination

3. **Report Generation Thread (threads.c)**
   - Waits for collision notifications via condition variables
   - Generates real-time reports with safety indicators
   - Creates comprehensive simulation summaries
   - Maintains collision statistics and trends

### Child Processes
1. **Drone Processes (drone.c)**
   - Independent processes for each drone
   - Execute movement scripts and update positions
   - Communicate through shared memory segments
   - Respond to collision signals and termination requests

### Shared Memory Architecture

1. **LockableReport Structures**
   - Contains drone position and status information
   - Protected by embedded semaphores for thread safety
   - Enables efficient cross-process communication
   - Supports real-time position updates

2. **Time Synchronization Semaphores**
   - Array of semaphores for per-drone synchronization
   - Controls step-by-step simulation progression
   - Ensures all drones advance in lockstep
   - Handles timeout for non-responsive drones

### Synchronization Mechanisms

1. **Condition Variables (threads.c)**
   - Real-time notification between collision detection and report threads
   - Event-driven communication for collision events
   - Timeout-based waiting to prevent blocking
   - Thread-safe collision event processing

2. **Mutexes (threads.c)**
   - Protect shared data structures between threads
   - Ensure atomic access to collision counters
   - Coordinate access to report generation resources
   - Maintain thread safety in critical sections

3. **Semaphores (simulation.c)**
   - Control access to shared memory segments
   - Synchronize time step progression between processes
   - Coordinate drone position updates
   - Handle graceful termination of finished drones

### Files and Data Persistence

1. **Movement Scripts (*.txt)**
   - Define drone movement patterns and behaviors
   - Structured format for easy parsing and execution
   - Support complex movement sequences

2. **Report Files**
   - Real-time collision reports with timestamps
   - Comprehensive simulation summaries
   - Safety status indicators and progress tracking
   - Statistical analysis and performance metrics

3. **Collision Log Files**
   - Detailed collision event logging
   - Position information and distance calculations
   - Emergency termination notifications
   - Debugging and analysis information

## Execution Flow

1. **Initialization Phase**
   - Main process allocates shared memory segments using mmap()
   - Initialize time synchronization semaphores for all drones
   - Create collision detection and report generation threads
   - Spawn individual drone processes for each drone in the simulation

2. **Runtime Phase**
   - Drones execute movement scripts and update positions in shared memory
   - Collision detection thread continuously monitors for overlapping positions
   - Report generation thread waits for collision notifications
   - Time synchronization ensures step-by-step progression

3. **Collision Handling**
   - Collision detection thread identifies conflicts using distance calculations
   - Signals involved drones using SIGUSR1
   - Notifies report generation thread via condition variables
   - Enforces collision limits with automatic termination

4. **Termination Phase**
   - Graceful shutdown when all drones complete or collision limit reached
   - Thread termination with proper cleanup
   - Shared memory and semaphore cleanup
   - Final report generation with simulation results

## Technical Innovations

### Hybrid Architecture Benefits
- Combines efficiency of shared memory with robustness of separate processes
- Dedicated threads provide specialized functionality
- Real-time collision detection and reporting
- Scalable design for large numbers of drones

### Advanced Synchronization
- Multiple synchronization mechanisms working together
- Time step coordination across processes and threads
- Event-driven collision notification system
- Timeout handling for robust operation

### Environmental Integration
- Dynamic collision distance calculations
- Adaptive threshold systems for environmental conditions
- Enhanced collision detection accounting for environmental factors
- Realistic simulation with weather and wind considerations 
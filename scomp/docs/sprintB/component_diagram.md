# Solution Component Diagram

## General Architecture
The drone simulation consists of several processes that communicate through pipes and signals, while using files for data persistence and configuration.

## PlantUML Diagram

![Diagram](/scomp/docs/docs/diagram.png)

## Main Components

### Processes
1. **Main Process (main.c)**
   - Responsible for starting the simulation
   - Coordinates the creation of child processes (drones)
   - Manages communication between processes

2. **Drone Processes (drone.c)**
   - Each drone is an independent process
   - Executes movement scripts
   - Communicates positions and states to the main process
   - Detects collisions through the collision module

3. **Simulation Process (simulation.c)**
   - Controls the simulation flow
   - Updates the global simulation state
   - Synchronizes drone movements

### Communication

1. **Named Pipes**
   - Used for communication between the main process and drones
   - Transmission of commands and state updates

2. **Signals (signals.c)**
   - Used for synchronization of critical events
   - Management of interruptions and graceful process termination
   - Error condition handling

3. **Shared Memory**
   - Used to store the global simulation state
   - Allows quick access to all drone positions

### Files

1. **Movement Scripts (*.txt)**
   - Describe the movements to be executed by drones
   - Structured format for easy reading and execution

2. **Log Files**
   - Record simulation events
   - Store detected collisions for later analysis

3. **Configuration Files**
   - Define simulation parameters
   - Establish flight space boundaries

## Execution Flow

1. The main process starts and configures the simulation environment
2. Drone processes are created (fork)
3. Each drone reads its movement script and begins execution
4. Communication happens through pipes and signals
5. Collision detection is performed continuously
6. Results are recorded in log files
7. The simulation ends when all drones complete their scripts or a critical error occurs 
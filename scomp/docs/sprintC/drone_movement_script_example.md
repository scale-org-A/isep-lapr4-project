# Drone Movement Script Example - Sprint C

## Overview
This document describes the format and execution of drone movement scripts in the hybrid simulation environment. Scripts are parsed and executed by individual drone processes, with positions updated in shared memory for monitoring by the parent process threads.

## Script Format

The movement scripts use a simple text-based format with three types of instructions:

- **MOVE**: Move drone to specified coordinates
- **ROTATE**: Rotate drone by specified angle
- **WAIT**: Wait for specified duration

## Example Script: Complex Choreographed Movement

```
MOVE 10 5 15
WAIT 2
ROTATE 90
MOVE 20 5 15
WAIT 1
MOVE 20 15 15
ROTATE -45
WAIT 3
MOVE 15 10 20
ROTATE 180
WAIT 2
MOVE 5 5 10
```

## Script Execution in Hybrid Architecture

### Process-Level Execution
1. **Script Parsing**: Each drone process parses its assigned movement script
2. **Command Execution**: Commands are executed sequentially by the drone process
3. **Position Updates**: After each MOVE command, position is updated in shared memory
4. **Synchronization**: Drone waits for time step semaphore before proceeding

### Shared Memory Integration
- Position updates are written to the `LockableReport` structure in shared memory
- Each update is protected by the embedded semaphore for thread safety
- Collision detection thread continuously monitors these positions
- Time synchronization ensures all drones advance together

## Enhanced Script Example for Environmental Conditions

```
# Choreographed sequence with environmental adaptation
MOVE 0 0 10      # Initial position
WAIT 1
MOVE 10 0 10     # Move east
WAIT 2           # Pause for wind adaptation
ROTATE 45        # Adjust orientation
MOVE 15 5 12     # Diagonal movement accounting for wind
WAIT 1
ROTATE -90       # Counter-rotate for stability
MOVE 15 15 15    # Climb and move north
WAIT 3           # Extended pause for complex maneuver
MOVE 10 10 20    # Final ascent position
ROTATE 0         # Return to neutral orientation
WAIT 2
```

## Thread-Safe Position Reporting

### LockableReport Structure Update Process
```c
// Pseudocode for position update in shared memory
void updatePositionInSharedMemory(unsigned int droneID, Coords newPosition) {
    LockableReport* report = &sharedReports[droneID];
    
    // Acquire semaphore lock
    sem_wait(&report->semLock);
    
    // Update position data
    report->Report.droneID = droneID;
    report->Report.currentPosition = newPosition;
    report->Report.angle = currentAngle;
    
    // Release semaphore lock
    sem_post(&report->semLock);
}
```

## Collision-Aware Movement Patterns

### Safe Formation Flying
```
# Formation pattern with collision avoidance spacing
MOVE 0 0 10      # Drone 1 start position
MOVE 5 0 10      # Drone 2 offset position  
MOVE 10 0 10     # Drone 3 offset position

# Synchronized movement maintaining spacing
MOVE 0 10 10     # All drones move north
WAIT 2
ROTATE 90        # Synchronized rotation
MOVE 0 10 15     # Coordinated ascent
```

## Environmental Adaptation Examples

### Wind Compensation Movement
```
# Movement pattern adapted for wind conditions
MOVE 5 0 10      # Base position
WAIT 1           # Allow environmental sensor reading
MOVE 8 2 12      # Adjusted trajectory for crosswind
WAIT 2           # Stabilization period
ROTATE 15        # Orientation adjustment
MOVE 12 5 15     # Continue with compensation
```

## Time Step Synchronization

### Synchronized Multi-Drone Choreography
```
# All drones execute this pattern simultaneously
MOVE 10 10 10    # Formation start
WAIT 1           # Sync point - all drones wait
ROTATE 90        # Synchronized rotation
WAIT 1           # Another sync point
MOVE 20 10 10    # Coordinated movement
WAIT 2           # Extended sync for complex maneuver
MOVE 20 20 15    # Final formation position
```

## Integration with Collision Detection

The hybrid simulation system continuously monitors drone positions during script execution:

1. **Real-time Monitoring**: Collision detection thread monitors shared memory positions
2. **Distance Calculations**: Uses efficient squared distance calculations for collision detection
3. **Signal Handling**: Drones receive SIGUSR1 signals when collisions are detected
4. **Emergency Termination**: SIGTERM signals terminate all drones if collision limit exceeded

## Script Validation and Safety

### Safety Constraints
- Maximum movement speed limits based on time step duration
- Minimum separation distances maintained between drones
- Collision distance thresholds (default: 35 units)
- Emergency termination when collision limit reached (default: 3 collisions)

### Environmental Safety
- Dynamic collision distances based on environmental conditions
- Adaptive safety margins for wind and weather factors
- Real-time trajectory adjustment capabilities
- Enhanced monitoring for environmental deviations 
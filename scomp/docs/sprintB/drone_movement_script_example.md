# Drone Movement Script Example

## Script Format Overview

Drone movement scripts control how drones navigate in the simulation. Each script follows a specific format with commands that are executed sequentially.

## File Format

The first line of a movement script file contains the simulation parameters:
```
width,height,depth,duration
```

Each subsequent line defines a drone and its movement sequence:
```
start_x,start_y,start_z,[commands...]
```

Where:
- `start_x`, `start_y`, `start_z`: Initial coordinates of the drone
- `[commands...]`: A sequence of commands (described below)

## Command Types

The script supports three types of commands:

1. **MOVE (0)**: Move the drone by a specified vector
   - Format: `0,x,y,z`
   - Example: `0,10,5,-3` moves 10 units along X, 5 along Y, and -3 along Z

2. **ROTATE (1)**: Rotate the drone by a specified angle
   - Format: `1,angle`
   - Example: `1,90` rotates the drone 90 degrees

3. **WAIT (2)**: Pause the drone for a specified duration
   - Format: `2,seconds`
   - Example: `2,5` makes the drone wait for 5 seconds

## Example Script

Below is a complete example of a drone movement script:

```
500,500,200,120  # Simulation space dimensions (width, height, depth) and duration

# Drone 1: Starting at position (100,100,0) with a complex path
100,100,0,0,50,0,0,1,45,0,20,20,0,2,2,0,-20,-20,0,1,90,0,0,-50,0

# Drone 2: Starting at position (200,200,20) with rotation and vertical movement
200,200,20,0,0,50,0,1,180,0,0,0,30,2,5,0,0,0,-80,0,30,0,0
```

Let's break down the first drone's movement script:

1. Initial position: (100,100,0)
2. Commands:
   - `0,50,0,0`: Move 50 units along X axis
   - `1,45`: Rotate 45 degrees
   - `0,20,20,0`: Move 20 units along both X and Y axes
   - `2,2`: Wait for 2 seconds
   - `0,-20,-20,0`: Move -20 units along both X and Y axes (back toward start)
   - `1,90`: Rotate 90 degrees
   - `0,0,-50,0`: Move -50 units along Y axis

## Visual Representation

The drone's path would look approximately like this:

```
      ▲ (120,120,0)
      │
      │
      │
      │                 ↗
(100,100,0) ──────────▶
     start           (150,100,0)
                     
                     
      After final move, ends at (150,50,0)
```

## Implementation Notes

- Each command is processed in sequence
- The simulation checks for collisions after each movement
- Drones report their position back to the main process after each command
- When all commands are completed, the drone process terminates 
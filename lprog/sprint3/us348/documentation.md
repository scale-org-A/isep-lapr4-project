# Documentation: LPROG – US348

## Description

This document outlines the work developed for:

- **US348**: Implementation of a generator for drone shows based on a Domain Specific Language (DSL).

## Assumptions

- The DSL for drone shows is defined in a grammar file processed by ANTLR4.
- The generator produces code that can be executed by the drone show system.
- Variable renaming is performed to avoid name collisions in the generated code.
- The generator organizes drone-related variables into logical groups.
- The output follows a structured format with sections for drone types, object creations, and execution blocks.

## Design and Generation Flow

The drone show generator processes DSL input in several phases:

1. **Parsing and AST Construction**:
   - ANTLR4 is used to parse the DSL input and construct an Abstract Syntax Tree (AST).
   - The `ShowGenerationProgram` class extends `dsl_show_grammarBaseVisitor<String>` to traverse this AST.

2. **Variable Collection and Organization**:
   - Variables are collected and categorized during AST traversal:
     - DroneType declarations are tracked in the `droneTypes` set.
     - Position, Velocity, and Distance variables are organized by drone type in `DroneGroup` objects.
     - Object creations (Lines, Circles, etc.) are collected in the `objectCreations` list.

3. **Block Processing**:
   - The DSL supports three types of execution blocks:
     - `before` blocks: executed before the main show
     - `group` blocks: executed as part of the main show
     - `after` blocks: executed after the main show
   - Each block's statements are collected and associated with the specific figure they operate on.

4. **Variable Renaming**:
   - Variables are renamed to ensure uniqueness and avoid collisions.
   - The renaming strategy preserves the original variable name while adding suffixes or prefixes as needed.
   - A mapping between original and renamed variables is maintained.

5. **Code Generation**:
   - The final output is constructed with clear sections:
     - Drone type declarations and their associated variables
     - Object creations
     - Pause statements
     - Figure-specific sections, each containing:
       - The figure's own `before` block
       - The figure's main statements
       - The figure's `group` block
       - The figure's `after` block

All these phases are implemented in the `ShowGenerator` class, which provides a clean and organized structure for processing the DSL and generating executable drone show code.

### Examples

#### Example 1: Line and Rectangle

```
DSL version 1.1.23;

DroneType droneTypeA;

Position aPos = (0,0,0);
Position anotherPos = (0, 10, 0);
Position zAxis = (0,0,1);

Velocity aVelocity = 5.1;
Velocity rotVelocity = PI/10;

Distance aLenght = 20;

Line aLine(aPos, aLenght, droneTypeA);
Rectangle aRectangle(anotherPos, aLenght, aLenght, droneTypeA);

before
	aLine.lightsOn(YELLOW);
	aLine.move((0, 0, 1),30, aVelocity);
	aRectangle.lightsOn(GREEN);
	aRectangle.move((0, 0, 1),40, aVelocity);
endbefore

group
	aLine.rotate(aPos, zAxis, 2*PI, rotVelocity);
	aRectangle.rotate(aPos, zAxis, -2*PI, rotVelocity);
endgroup

pause(10);

aLine.lightsOn(RED);
aRectangle.lightsOn(RED);

after
	aLine.move((0, 0, -1),30, aVelocity);
	aRectangle.move((0, 0, -1),40, aVelocity);
	aLine.lightsOff;
	aRectangle.lightsOff;
endafter
```

#### Example 2: Rectangle Rotation

```
DSL version 1.1.23;

DroneType droneTypeA;

Position aPos = (0,0,0);
Position anotherPos = (0, 10, 0);
Position yAxis = (0,1,0);

Velocity aVelocity = 6;
Velocity rotVelocity = PI/10;

Distance aLenght = 20;

Rectangle aRectangle(anotherPos, aLenght, aLenght, droneTypeA);

before
   aRectangle.lightsOn(GREEN);
   aRectangle.move((0, 0, 1),50, aVelocity);
endbefore


aRectangle.rotate(aPos, yAxis, -2*PI, rotVelocity);

pause(10);


aRectangle.lightsOn(RED);

after
   aRectangle.move((0, 0, -1),50, aVelocity);
   aRectangle.lightsOff;
endafter
```

#### Example 3: Circle and Circumference

```
DSL version 1.1.23;

DroneType droneTypeA;

Position aPos = (0,0,0);
Position yAxis = (0,1,0);

Velocity aVelocity = 6;
Velocity rotVelocity = PI/10;

Distance aRadius = 19;

Circle aCircle(aPos, aRadius, droneTypeA);
Circumference aCircumference(aPos, aRadius, droneTypeA);

before
   aCircle.lightsOn(GREEN);
   aCircumference.lightsOn(RED);
   group
		aCircle.move((0, 0, 1),50, aVelocity);
		aCircumference.move((0, 0, 1),50, aVelocity);
   endgroup
endbefore

group
	aCircle.rotate(aPos, yAxis, -2*PI, rotVelocity);
	aCircumference.rotate(aPos, yAxis, 2*PI, rotVelocity);
endgroup

pause(10);

aCircle.lightsOn(RED);
aCircumference.lightsOn(GREEN);

after
	group
		aCircle.movePos(aPos, aVelocity);
		aCircumference.movePos(aPos, aVelocity);
	endgroup
	aCircle.lightsOff;
	aCircumference.lightsOff;
endafter
```

#### Generated Output Example:

```
DroneType droneTypeA;
    Position aPos=(0,0,0);
    Position anotherPos=(0,10,0);
    Position zAxis=(0,0,1);
    Position bPos=(0,0,0);
    Position anotherPos1=(0,10,0);
    Position yAxis=(0,1,0);
    Position cPos=(0,0,0);
    Position bAxis=(0,1,0);
    Velocity aVelocity=5.1;
    Velocity rotVelocity=PI/10;
    Velocity aVelocity1=6;
    Velocity rotVelocity1=PI/10;
    Velocity aVelocity2=6;
    Velocity rotVelocity2=PI/10;
    Distance aLenght=20;
    Distance aLenght1=20;
    Distance aRadius=19;

Line aLine = new Line(aPos,aLenght,droneTypeA);
Rectangle aRectangle = new Rectangle(anotherPos,aLenght,aLenght,droneTypeA);
Rectangle aRectangle1 = new Rectangle(anotherPos1,aLenght1,aLenght1,droneTypeA);
Circle aCircle = new Circle(bPos,aRadius,droneTypeA);
Circumference aCircumference = new Circumference(bPos,aRadius,droneTypeA);

pause(10);
pause(10);
pause(10);

figure aRectangle
    before
        aRectangle.lightsOn(GREEN);
        aRectangle.move((0,0,1),40,aVelocity);
    endbefore

    aRectangle.lightsOn(RED);
    group
        aRectangle.rotate(aPos,zAxis,-2*PI,rotVelocity);
    endgroup

    after
        aRectangle.move((0,0,-1),40,aVelocity);
        aRectangle.lightsOff;
    endafter
endfigure

figure aRectangle1
    before
        aRectangle1.lightsOn(GREEN);
        aRectangle1.move((0,0,1),50,aVelocity1);
    endbefore

    aRectangle1.rotate(bPos,yAxis,-2*PI,rotVelocity1);
    aRectangle1.lightsOn(RED);
    after
        aRectangle1.move((0,0,-1),50,aVelocity1);
        aRectangle1.lightsOff;
    endafter
endfigure

figure aLine
    before
        aLine.lightsOn(YELLOW);
        aLine.move((0,0,1),30,aVelocity);
    endbefore

    aLine.lightsOn(RED);
    group
        aLine.rotate(aPos,zAxis,2*PI,rotVelocity);
    endgroup

    after
        aLine.move((0,0,-1),30,aVelocity);
        aLine.lightsOff;
    endafter
endfigure

figure aCircle
    before
        aCircle.lightsOn(GREEN);
    endbefore

    aCircle.lightsOn(RED);
    aCircle.lightsOff;
    group
        aCircle.move((0,0,1),50,aVelocity21);
        aCircle.rotate(bPos,bAxis,-2*PI,rotVelocity21);
        aCircle.movePos(bPos,aVelocity21);
    endgroup

endfigure

figure aCircumference
    before
        aCircumference.lightsOn(RED);
    endbefore

    aCircumference.lightsOn(GREEN);
    aCircumference.lightsOff;
    group
        aCircumference.move((0,0,1),50,aVelocity21);
        aCircumference.rotate(bPos,bAxis,2*PI,rotVelocity21);
        aCircumference.movePos(bPos,aVelocity21);
    endgroup

endfigure
```

## Implementation Details

The implementation of the drone show generator consists of several key components:

### Data Structures

- `droneTypes`: Set of drone type declarations
- `droneGroups`: Maps drone types to groups of positions, velocities, and distances
- `objectCreations`: List of object creation statements
- `figureBlocks`: Maps figure names to their associated blocks (before, group, after, main)
- `pauses`: List of pause statements
- `nameCounters` and `nameMap`: Used for variable renaming to avoid collisions
- `currentDroneType`: Tracks the current drone type being processed
- Inner class `DroneGroup`: Contains lists for positions, velocities, and distances associated with a drone type

### Visitor Methods

The generator extends ANTLR's `dsl_grammarBaseVisitor` and implements visitor methods for each relevant grammar rule:

- `visitVariableDecl`: Processes variable declarations, categorizing them by type (Position, Velocity, Distance) and associating them with drone types
- `visitObjectCreation`: Processes object creation statements, renaming variables as needed and replacing variable references
- `visitPauseStmt`: Collects pause statements
- `visitBlock`: Processes execution blocks (before, group, after) and tracks the current block type
- `visitMethodCallStmt`: Processes method calls, ensuring variable names are properly renamed and associates each method call with the appropriate figure and block type

### Utility Methods

- `getRenamedVar`: Handles variable renaming to avoid collisions using different strategies based on variable name length
- `isDroneType`: Checks if a variable is a drone type
- `appendBlock`: Helper method for output generation that adds indentation and line breaks

### Output Generation

The `buildFinalOutput` method constructs the final drone show code by:

1. Adding drone type declarations and grouping their associated variables (positions, velocities, distances)
2. Adding object creation statements
3. Adding pause statements
4. For each figure (Line, Rectangle, Circle, etc.):
   - Creating a figure section with the figure name and type
   - Adding the figure's `before` block with proper begin/end markers
   - Adding the figure's main statements (outside any block)
   - Adding the figure's `group` block with proper begin/end markers
   - Adding the figure's `after` block with proper begin/end markers
5. Formatting the output with proper indentation and structure

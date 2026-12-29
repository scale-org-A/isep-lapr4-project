# Documentation: LPROG – US253 & US346

## Description

This document outlines the work developed for:

- **US253**: Grammar definition for the drone programming language.
- **US346**: Validation of drone programs through syntax and semantic checks.

The implementation supports the following user stories: **US344**, **US345** 

## Assumptions

- Drone programs are stored in `.txt` files.
- Numeric expressions can be **integers** or **floats**.
- **ANTLR4** is the tool used to build listeners and parsers 
- All validation (both syntax and semantics) occurs through listeners generated via ANTLR.
- If syntax errors are found, **semantic validation is skipped**.

## Design and Validation Flow

The drone programming language is validated in two phases:

1. **Syntax Analysis**:
    - ANTLR is used to generate the parser and lexer based on the grammar defined in **US253**.
    - A custom `CollectSyntaxErrorListener` is attached to capture any lexical or syntactical errors.

2. **Semantic Analysis**:
    - If the input passes syntax validation, a custom semantic listener walks the parse tree to perform deeper checks such as:
        - Variable naming conventions (e.g., must start with lowercase)
        - Positive values for physical quantities (e.g., velocity, height, duration)
        - Array length constraints (e.g., coordinate arrays must have at least two elements)
        - Mathematical correctness (e.g., no division by zero)

All errors—whether syntax or semantic—are collected in a single `List<String>`.

If any syntax error is encountered, semantic validation is skipped to prevent misleading or invalid results. A drone program is considered valid only if the list of errors is empty.

### Examples used: 
- Drone program being **valid**: 
      
    ```text
      DroneTwo programming language version 0.666
      Types

      Point - (x, y, z), so that x, y and z are floating point numbers in meters
      Vector - (x, y, z), so that x, y and z are floating point numbers in meters
      LinearVelocity - floating point number in m/s
      AngularVelocity - floating point number in rad/s
      Distance - floating point number in m
      Time - integer number in ms

      Variables

      <type> <variable name> = <initial value>;
      Point aPoint = (0, 1, 1.5);
      Vector aDirection = (0,0,1)-(0,1,0);

      LinearVelocity aVelocity = 6.2;
      AngularVelocity rotVelocity = PI/10;

      Point arrayOfPoints =((0, 0, 0), (0, 0, 20), (0, 20, 20), (0, 30, 20), (-10, 50, 25));

      Instructions

      takeOff(<height>, <velocity>);
      land(<velocity>);
      move(<final position>, <velocity>);
      move(<direction vector>, <velocity>, <duration>);
      movePath(<array of points>, <velocity>);
      moveCircle(<center point>, <angle>, <angular velocity>);
      moveCircle(<center point>, <duration>, <angular velocity>);
      hoover(<time>);

      lightsOn(<color>);
      lightsOff();
    ```

- Drone program being **incorrect**: 
    ```text
      Drone2 programming language version 0.666

      Point BadName = (0, -5.0, 3.2);
      Vector v1 = (1,2,3)-(4,5,6);
      LinearVelocity speed = -10.0;

      takeOff(-1, 5.0);
      land(0);
      move((0,0,0), 2.5);
      move((1,1,1), -3.0, 1000);
      move((1,1,1), 3.0, 0);
      movePath(( (0,0,0) ), 1.0);
      moveCircle((0,0,0), -90, 1.0);
      moveCircle((0,0,0), 180, -2.0);
      hoover(0);
      lightsOn(RED);
      blink(-500);
      lightsOff()
    ```

- Drone program having **semantic errors**: 
    ```text
      DroneThree programming language version 0.77


      Position BadVar = (0, 1, 2);

      takeOff(0, 0);
      land(0);
      move((1, 2, 3), 0);
      move((1, 2, 3)-(0, 1, 1), 0, 0);
      movePath(arrayOfPositions, 0);
      moveCircle((1, 2, 3), -30, -1);
      hoover(0);
      blink(0.0);
    ```
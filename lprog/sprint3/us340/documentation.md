# Documentation: LPROG – US340

## Description

This document outlines the work developed for:

- **US340**: DSL Plugin deployment and configuration for figure high-level description analysis.

The implementation supports the following user stories: **US341** (Validate figure description)

## Assumptions

- DSL programs are stored in `.dsl` or `.txt` files.
- Numeric expressions can be **integers** or **floats**.
- **ANTLR4** is the tool used to build listeners, parsers, and visitors.
- All validation (both syntax and semantics) occurs through visitors generated via ANTLR.
- If syntax errors are found, **semantic validation is skipped**.
- The DSL supports figure types: **Circle**, **Rectangle**, **Line**, and **Circumference**.
- Each figure must have exactly **7 commands** (including declaration).

## Design and Validation Flow

The DSL (Domain Specific Language) for figure descriptions is validated in two phases:

1. **Syntax Analysis**:
    - ANTLR is used to generate the parser and lexer based on the DSL grammar defined in `DSL.g4`.
    - A custom `DSLExecutionVisitor` walks the parse tree to capture any lexical or syntactical errors.
    - The visitor processes version declarations, drone types, variables, and figure definitions.

2. **Semantic Analysis**:
    - If the input passes syntax validation, the semantic visitor performs deeper checks such as:
        - Variable reference validation (position, velocity, distance variables)
        - Figure command count validation (exactly 7 commands per figure)
        - AFTER section command validation based on figure type
        - Pause duration validation (positive values)
        - Variable naming conventions and type consistency

All errors—whether syntax or semantic—are collected in a single `List<String>` within the `DSLExecutionContext`.

If any syntax error is encountered, semantic validation is skipped to prevent misleading or invalid results. A DSL program is considered valid only if the list of errors is empty.

### Examples used:

- DSL program being **valid**:
      
    ```text
    DSL version 1.1.23;

    DroneType droneTypeA;

    Position aPos = (0,0,0);
    Position yAxis = (0,1,0);

    Velocity aVelocity = 6;
    Velocity rotVelocity = PI/10;

    Distance aRadius = 19;

    Circle aCircle(aPos,aRadius,droneTypeA);
    Circumference aCircumference(aPos,aRadius+1,droneTypeA);

    before
       aCircle.lightsOn(GREEN);
       aCircumference.lightsOn(RED);
       group
            aCircle.move((0,0,1),50,aVelocity);
            aCircumference.move((0,0,1),50,aVelocity);
       endgroup
    endbefore

    group
        aCircle.rotate(aPos,yAxis,-2*PI,rotVelocity);
        aCircumference.rotate(aPos,yAxis,2*PI,rotVelocity);
    endgroup

    pause(10);

    aCircle.lightsOn(RED);
    aCircumference.lightsOn(GREEN);

    after
        group
            aCircle.move(aPos,aVelocity);
            aCircumference.move(aPos,aVelocity);
        endgroup
        aCircle.lightsOff;
        aCircumference.lightsOff;
    endafter
    ```

- DSL program being **incorrect** (syntax errors):
    ```text
    DSL version 1.1.23

    DroneType droneTypeA;

    Position aPos = (0,0,0;
    Velocity aVelocity = 6;

    Distance aRadius = 19;

    Circle aCircle(aPos,aRadius,droneTypeA);

    before
       aCircle.lightsOn(GREEN);
    endbefore

    pause(10);

    after
        aCircle.move(aPos,aVelocity);
    endafter
    ```

- DSL program having **semantic errors**:
    ```text
    DSL version 1.1.23;

    DroneType droneTypeA;

    Position aPos = (0,0,0);
    Velocity aVelocity = 6;
    Distance aRadius = 19;

    Circle aCircle(aPos,undefinedRadius,droneTypeA);
    Rectangle aRectangle(aPos,aRadius,aRadius,droneTypeA);

    before
       aCircle.lightsOn(GREEN);
       aRectangle.lightsOn(RED);
    endbefore

    pause(-5);

    after
        aCircle.move(aPos,aVelocity);
    endafter
    ```

## Grammar Structure

The DSL grammar (`DSL.g4`) defines the following key components:

### Version and Drone Type
```antlr
versionDecl : 'DSL' 'version' VERSION ';' ;
versionDrone : 'DroneType' droneType ';';
droneType: 'droneType' ONE_LETTER;
```

### Variable Declarations
```antlr
pos : 'Position' ID_VARI '=' expr_pos ');' ;
velocitys : 'Velocity' ID_VARI_VELOCITYS '=' valueVelocity ';';
distanceVariable : 'Distance' distanceNameVariable '=' INT ';' ;
```

### Figure Types
```antlr
figureName : 'Circle' | 'Rectangle' | 'Line' | 'Circumference';
```

### Command Sections
```antlr
beforeGroup : 'before' codesBefore* 'endbefore' ;
afterGroup : 'after' commandAfterPauseColors* 'endafter' ;
pause : 'pause(' INT ');';
```

## Validation Rules

### Syntax Validation
- Proper DSL version format (x.y.z)
- Correct variable declarations with types
- Valid figure declarations with required parameters
- Proper command syntax in before/after sections
- Correct pause statement format

### Semantic Validation
- Variable references must be defined before use
- Each figure must have exactly 7 commands (including declaration)
- Pause duration must be positive
- AFTER section commands must match figure type requirements:
  - Circle/Circumference: `.move(aPos,aVelocity)`
  - Other figures: `.move((%%, %%, %%),%%, aVelocity);`
- Variable naming conventions must be followed

## Integration with System

The DSL validation is integrated into the system through:

1. **GrammarToolFactory**: Provides access to DSL validator
2. **DSLValidatorParser**: Implements the DSLValidator interface
3. **ValidateDSLService**: Service layer for validation operations
4. **ValidateDSLController**: Controller with authorization
5. **ValidateDSLUI**: User interface with file selection capabilities

The validation results include:
- Boolean validation status
- Detailed error messages
- Warning messages
- Command counts per figure
- DSL execution context with parsed information 
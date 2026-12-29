grammar drones;

program
    : languageDefinition statements  //First Line get the Version of the Drone Language
    ;

languageDefinition
    : drone_id
    ;

statements
    : statement*
    ;

statement
    : variableDeclaration
    | instruction
    ;

variableDeclaration
    : type IDENTIFIER EQUALS value SEMICOLON
    ;

type
    : 'Position'
    | 'Point'
    | 'Vector'
    | 'LinearVelocity'
    | 'AngularVelocity'
    | 'Distance'
    | 'Time'
    ;

value
    : expression                     # numericValue
    | coordinate                     # coordinateValue
    | coordinateArray                # coordinateArrayValue
    | coordinate MINUS coordinate    # vectorValue
    ;

coordinate
    : LPAREN expression COMMA expression COMMA expression RPAREN
    ;

coordinateArray
    : LPAREN coordinateList RPAREN
    ;

coordinateList
    : coordinate (COMMA coordinate)*
    ;

instruction
    : takeoffInstruction
    | landInstruction
    | moveInstruction
    | movePathInstruction
    | moveCircleInstruction
    | hooverInstruction
    | lightsOnInstruction
    | lightsOffInstruction
    | blinkInstruction
    ;

takeoffInstruction
    : 'takeOff' LPAREN expression COMMA expression RPAREN SEMICOLON
    ;

landInstruction
    : 'land' LPAREN expression RPAREN SEMICOLON
    ;

moveInstruction
    : 'move' LPAREN coordinate COMMA expression RPAREN SEMICOLON                        # moveToPosInstruction
    | 'move' LPAREN coordinate MINUS coordinate COMMA expression COMMA expression RPAREN SEMICOLON  # moveWithVectorInstruction
    ;

movePathInstruction
    : 'movePath' LPAREN IDENTIFIER COMMA expression RPAREN SEMICOLON
    ;

moveCircleInstruction
    : 'moveCircle' LPAREN coordinate COMMA expression COMMA expression RPAREN SEMICOLON
    ;

hooverInstruction
    : 'hoover' LPAREN expression RPAREN SEMICOLON
    ;

lightsOnInstruction
    : 'lightsOn' LPAREN RPAREN SEMICOLON             # simpleLightsOn
    | 'lightsOn' LPAREN colorValue RPAREN SEMICOLON  # colorLightsOn
    ;

lightsOffInstruction
    : 'lightsOff' LPAREN RPAREN SEMICOLON
    ;

blinkInstruction
    : 'blink' LPAREN expression RPAREN SEMICOLON
    ;

colorValue
    : 'RED'
    | 'GREEN'
    | 'BLUE'
    | 'WHITE'
    | 'YELLOW'
    | 'PURPLE'
    | 'ORANGE'
    ;

expression
    : primary                             # primaryExpr
    | expression MULTIPLY expression      # multiplyExpr
    | expression DIVIDE expression        # divideExpr
    | expression PLUS expression          # addExpr
    | MINUS expression                    # negativeNumber
    | expression MINUS expression         # subtractExpr
    | LPAREN expression RPAREN            # parenExpr
    ;

primary
    : FLOAT   # floatPrimary
    | INTEGER # integerPrimary
    | PI      # piPrimary
    ;

// Lexer Rules
drone_id: IDENTIFIER ' programming language version ' FLOAT;

PI: 'PI';

EQUALS: '=';
SEMICOLON: ';';
COMMA: ',';
LPAREN: '(';
RPAREN: ')';
PLUS: '+';
MINUS: '-';
MULTIPLY: '*';
DIVIDE: '/';

FLOAT: [0-9]+ '.' [0-9]+;
INTEGER: [0-9]+;

IDENTIFIER: [a-zA-Z][a-zA-Z0-9_]*;

// Skip whitespace and comments
WS: [ \t\r\n]+ -> skip;
LINE_COMMENT: '//' ~[\r\n]* -> skip;
BLOCK_COMMENT: '/*' .*? '*/' -> skip;

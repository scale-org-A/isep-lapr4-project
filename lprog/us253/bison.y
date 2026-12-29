%{
    #include <stdio.h>
    #include <stdlib.h>
    #include <string.h>
    void yyerror(const char *s);
    int yylex(void);

    char *current_language = NULL;
%}

%union {
    int int_val;
    double float_val;
    char *string;
}

/* Token definitions */
%token <string> TYPE IDENTIFIER INSTRUCTION COLOR LANGUAGE
%token <float_val> FLOAT
%token <int_val> INTEGER
%token PI
%token EQUALS SEMICOLON COMMA LPAREN RPAREN PLUS MINUS MULTIPLY DIVIDE
%token ERROR

%type <float_val> expression
%type <string> position_list
%type <string> coordinate_type

%start program

%%

program: language_definition statements
    ;

language_definition: LANGUAGE {
        current_language = $1;
    }
    ;

statements:
    | statements statement
    ;

statement: variable_declaration
    | instruction
    | error SEMICOLON {
        yyerrok;
    }
    ;

variable_declaration: TYPE IDENTIFIER EQUALS value SEMICOLON {
        printf("Variable declaration: Type=%s, Name=%s\n", $1, $2);
    }
    ;

value: expression {
        printf("Value: Numeric expression\n");
    }
    | coordinate {
        printf("Value: Single coordinate\n");
    }
    | coordinate_array {
        printf("Value: Coordinate array\n");
    }
    | vector {
        printf("Value: Vector expression\n");
    }
    ;

coordinate_type: {
        if (strcmp(current_language, "DroneOne") == 0) {
            $$ = strdup("Position");
        } else {
            $$ = strdup("Point");
        }
    }
    ;

coordinate: LPAREN expression COMMA expression COMMA expression RPAREN {
        char *type = strcmp(current_language, "DroneOne") == 0 ? "Position" : "Point";
        printf("%s: (%f, %f, %f)\n", type, $2, $4, $6);
    }
    ;

coordinate_array: LPAREN position_list RPAREN {
        char *type = strcmp(current_language, "DroneOne") == 0 ? "Position array" : "Point array";
        printf("%s defined\n", type);
    }
    ;

position_list: coordinate {
        $$ = strdup("coordinate");
    }
    | position_list COMMA coordinate {
        $$ = strdup("coordinate_list");
    }
    ;

vector: coordinate MINUS coordinate {
        printf("Vector defined as difference between coordinates\n");
    }
    ;

expression: FLOAT {
        $$ = $1;
    }
    | INTEGER {
        $$ = (double)$1;
    }
    | PI {
        $$ = 3.14159265358979323846;
    }
    | expression PLUS expression {
        $$ = $1 + $3;
    }
    | expression MINUS expression {
        $$ = $1 - $3;
    }
    | expression MULTIPLY expression {
        $$ = $1 * $3;
    }
    | expression DIVIDE expression {
        $$ = $1 / $3;
    }
    | LPAREN expression RPAREN {
        $$ = $2;
    }
    ;

instruction: takeoff_instruction
    | land_instruction
    | move_instruction
    | move_path_instruction
    | move_circle_instruction
    | hoover_instruction
    | lights_on_instruction
    | lights_off_instruction
    | blink_instruction
    ;

takeoff_instruction: INSTRUCTION LPAREN expression COMMA expression RPAREN SEMICOLON {
        if (strcmp($1, "takeOff") == 0) {
            printf("Takeoff instruction: height=%f, velocity=%f\n", $3, $5);
        }
    }
    ;

land_instruction: INSTRUCTION LPAREN expression RPAREN SEMICOLON {
        if (strcmp($1, "land") == 0) {
            printf("Land instruction: velocity=%f\n", $3);
        }
    }
    ;

move_instruction: INSTRUCTION LPAREN coordinate COMMA expression RPAREN SEMICOLON {
        if (strcmp($1, "move") == 0) {
            printf("Move to coordinate instruction: velocity=%f\n", $5);
        }
    }
    | INSTRUCTION LPAREN vector COMMA expression COMMA expression RPAREN SEMICOLON {
        if (strcmp($1, "move") == 0) {
            char *type = strcmp(current_language, "DroneOne") == 0 ? "vector" : "direction vector";
            printf("Move along %s instruction: velocity=%f, duration=%f\n", type, $5, $7);
        }
    }
    ;

move_path_instruction: INSTRUCTION LPAREN IDENTIFIER COMMA expression RPAREN SEMICOLON {
        if (strcmp($1, "movePath") == 0) {
            char *type = strcmp(current_language, "DroneOne") == 0 ? "positions" : "points";
            printf("Move path instruction: array of %s=%s, velocity=%f\n", type, $3, $5);
        }
    }
    ;

move_circle_instruction: INSTRUCTION LPAREN coordinate COMMA expression COMMA expression RPAREN SEMICOLON {
        if (strcmp($1, "moveCircle") == 0 && strcmp(current_language, "DroneTwo") == 0) {
            printf("Move circle instruction: center point defined, angle/duration=%f, angular velocity=%f\n", $5, $7);
        }
    }
    ;

hoover_instruction: INSTRUCTION LPAREN expression RPAREN SEMICOLON {
        if (strcmp($1, "hoover") == 0) {
            printf("Hoover instruction: time=%f\n", $3);
        }
    }
    ;

lights_on_instruction: INSTRUCTION LPAREN RPAREN SEMICOLON {
        if (strcmp($1, "lightsOn") == 0 && strcmp(current_language, "DroneOne") == 0) {
            printf("Lights On instruction (no color)\n");
        }
    }
    | INSTRUCTION LPAREN COLOR RPAREN SEMICOLON {
        if (strcmp($1, "lightsOn") == 0 && strcmp(current_language, "DroneTwo") == 0) {
            printf("Lights On instruction with color: %s\n", $3);
        }
    }
    ;

lights_off_instruction: INSTRUCTION LPAREN RPAREN SEMICOLON {
        if (strcmp($1, "lightsOff") == 0) {
            printf("Lights Off instruction\n");
        }
    }
    ;

blink_instruction: INSTRUCTION LPAREN expression RPAREN SEMICOLON {
        if (strcmp($1, "blink") == 0 && strcmp(current_language, "DroneOne") == 0) {
            printf("Blink instruction: period=%f\n", $3);
        }
    }
    ;

%%

int main(int argc, char *argv[]) {
    printf("Drone Language Parser (supports DroneOne v0.86 and DroneTwo v0.666)\n");
    yyparse();
    return 0;
}

void yyerror(const char *s) {
    printf("Error: %s\n", s);
}
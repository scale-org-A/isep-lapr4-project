%{
    #include "main.tab.h"
    #include <stdio.h>
    #include <stdlib.h>
    #include <string.h>
%}

%option noyywrap

/* Data types */
FLOAT [0-9]+\.[0-9]+
INTEGER [0-9]+
PI "PI"
COLOR "RED"|"GREEN"|"BLUE"|"WHITE"|"YELLOW"|"PURPLE"|"ORANGE"

/* Variables and identifiers */
IDENTIFIER [a-zA-Z][a-zA-Z0-9_]*

/* Type names */
TYPE "Position"|"Vector"|"LinearVelocity"|"AngularVelocity"|"Distance"|"Time"|"Point"

/* Operators and punctuation */
EQUALS "="
SEMICOLON ";"
COMMA ","
LPAREN "("
RPAREN ")"
PLUS "+"
MINUS "-"
MULTIPLY "*"
DIVIDE "/"

/* Instructions */
INSTRUCTION "takeOff"|"land"|"move"|"movePath"|"hoover"|"lightsOn"|"lightsOff"|"blink"|"moveCircle"

/* Language version */
DRONE_ONE "DroneOne programming language version 0.86"
DRONE_TWO "DroneTwo programming language version 0.666"

/* Whitespace */
WHITESPACE [ \t]
NEWLINE \n

%%

{DRONE_ONE} {
    printf("Detected DroneOne language version 0.86\n");
    yylval.string = strdup("DroneOne");
    return LANGUAGE;
}

{DRONE_TWO} {
    printf("Detected DroneTwo language version 0.666\n");
    yylval.string = strdup("DroneTwo");
    return LANGUAGE;
}

{TYPE} {
    yylval.string = strdup(yytext);
    return TYPE;
}

{COLOR} {
    yylval.string = strdup(yytext);
    return COLOR;
}

{INSTRUCTION} {
    yylval.string = strdup(yytext);
    return INSTRUCTION;
}

{IDENTIFIER} {
    yylval.string = strdup(yytext);
    return IDENTIFIER;
}

{FLOAT} {
    yylval.float_val = atof(yytext);
    return FLOAT;
}

{INTEGER} {
    yylval.int_val = atoi(yytext);
    return INTEGER;
}

{PI} {
    return PI;
}

{EQUALS} { return EQUALS; }
{SEMICOLON} { return SEMICOLON; }
{COMMA} { return COMMA; }
{LPAREN} { return LPAREN; }
{RPAREN} { return RPAREN; }
{PLUS} { return PLUS; }
{MINUS} { return MINUS; }
{MULTIPLY} { return MULTIPLY; }
{DIVIDE} { return DIVIDE; }

{WHITESPACE} { /* ignore whitespace */ }
{NEWLINE} { /* ignore newlines */ }

. {
    return ERROR;
}

%%
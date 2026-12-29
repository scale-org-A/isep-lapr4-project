grammar dsl_show_grammar;

start        : versionDecl statement* EOF ;

versionDecl     : 'DSL' 'version' VERSION ';' ;

statement       : variableDecl
                | objectCreation
                | block
                | methodCallStmt
                | pauseStmt
                | ';' ;

variableDecl    : type ID | type ID '=' expr ';' ;

type            : 'DroneType' | 'Position' | 'Velocity' | 'Distance' ;

objectCreation : ID ID '(' exprList? ')' ';' ;

exprList        : expr (',' expr)* ;

block           : ('before' | 'after' | 'group') blockBody ('endbefore' | 'endafter' | 'endgroup') ;

blockBody       : (statement | methodCallStmt | groupBlock)* ;

groupBlock      : 'group' blockBody 'endgroup' ;

methodCallStmt  : ID '.' methodCall ';' ;

methodCall      : ID '(' exprList? ')'
                | 'lightsOff' ;

pauseStmt       : 'pause' '(' INT ')' ';' ;

expr
    : '-' expr           # NegateExpr
    | expr '*' expr      # MulExpr
    | expr '/' expr      # DivExpr
    | '(' expr ')'       # ParensExpr
    | tuple              # TupleExpr
    | 'PI'               # PiExpr
    | INT                # IntExpr
    | FLOAT              # FloatExpr
    | ID                 # IdExpr
    | color              # ColorExpr
    ;


tuple           : '(' expr (',' expr)+ ')' ;

mathExpr        : expr ('*' | '/') expr ;

color           : ID ;

VERSION         : INT '.' INT '.' INT ;

ID              : [a-zA-Z_][a-zA-Z_0-9]* ;
INT             : [0-9]+ ;
FLOAT           : [0-9]+ '.' [0-9]+ ;

WS              : [ \t\r\n]+ -> skip ;
COMMENT         : '//' ~[\r\n]* -> skip ;
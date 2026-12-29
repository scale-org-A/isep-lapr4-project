grammar show_grammar;

start: element* EOF;

element
    : drone_type
    | position
    | velocity
    | distance
    | object_creation
    | method
    | group_block
    | pause_command
    ;

drone_type: 'DroneType' IDENTIFIER ';';

position: 'Position' IDENTIFIER '=' vector3d ';';

velocity: 'Velocity' IDENTIFIER '=' value_expr ';';

distance: 'Distance' IDENTIFIER '=' value_expr ';';

object_creation
    : ('Line' | 'Rectangle') IDENTIFIER '(' arguments? ')' ';'
    ;

method
    : IDENTIFIER '.' method_name method_args? ';'
    ;

method_name
    : 'lightsOn'
    | 'lightsOff'
    | 'move'
    | 'rotate'
    ;

method_args
    : '(' arguments? ')'
    ;

group_block: 'group' element+ 'endgroup';

pause_command: 'pause' '(' INT ')' ';';

arguments: argument (',' argument)*;

argument: value_expr | vector3d | IDENTIFIER | COLOR;

value_expr
    : signed_value (op signed_value)*;

signed_value
    : ('+' | '-')? (FLOAT | INT | 'PI');

vector3d: '(' value_expr ',' value_expr ',' value_expr ')';

op: '*' | '/' | '+' | '-';

IDENTIFIER: [a-zA-Z_][a-zA-Z_0-9]*;

COLOR: 'YELLOW' | 'GREEN' | 'RED';

INT: [0-9]+;
FLOAT: [0-9]+ '.' [0-9]+;

WS: [ \t\r\n]+ -> skip;
COMMENT: '//' ~[\r\n]* -> skip;
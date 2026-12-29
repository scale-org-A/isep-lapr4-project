grammar DSL;

start : versionDecl versionDrone pos*  velocitys*  distanceVariable figureDeclaration* beforeGroup beforePause pause afterPause afterGroup EOF ;

versionDecl     : 'DSL' 'version' VERSION ';' ;

versionDrone : 'DroneType' droneType ';';

droneType: 'droneType' ONE_LETTER;

pos : 'Position' ID_VARI '=' expr_pos');' ;

expr_pos : '(' INT ',' INT ',' INT | INT ',' INT ',' INT;

velocitys : 'Velocity' ID_VARI_VELOCITYS '=' valueVelocity ';';

valueVelocity: FLOAT | INT | 'PI/' INT ;

distanceVariable : 'Distance' distanceNameVariable '=' INT ';' ;

distanceNameVariable : 'aLenght' | 'aRadius';


figureDeclaration : figureName figureExpression;


figureName : 'Circle' | 'Rectangle' | 'Line' | 'Circumference';

figureExpression : figureExpressionDeclaration exprFigureDeclaration;

figureExpressionDeclaration : 'a' figureName;

exprFigureDeclaration : '(' ID_VARI ',' distanceNameVariable ',' droneType ');'
                       | '(' ID_VARI ',' distanceNameVariable ',' distanceNameVariable ',' droneType ');'
                       | '(' ID_VARI ',' distanceNameVariable '+' INT ',' droneType ');';

beforeGroup : 'before' codesBefore* 'endbefore' ;

codesBefore : codeExpressionBefore
       | 'group' codeExpressionBefore* 'endgroup';


codeExpressionBefore :  figureExpressionDeclaration  commandBefore;

commandBefore: '.lightsOn(' COLOR ');' | '.move(' expr_pos '),' INT ',' 'aVelocity);' ;


beforePause : 'group' commandBeforePauseColors* 'endgroup'
            |commandBeforePauseColors*                             ;


commandBeforePauseColors : figureExpressionDeclaration '.rotate('ID_VARI','ID_VARI',' valuePi',rotVelocity);';

valuePi : VALUEFORPI
        | 'PI' ;


pause : 'pause(' INT ');';      // verify if value is less than the maximum that a integer can have, only positive values

afterPause : commandAfterPauseColors* 
            | 'group' commandAfterPauseColors* 'endgroup' ;

commandAfterPauseColors :  figureExpressionDeclaration '.lightsOn(' COLOR  ');';

afterGroup : 'after' codesAfter* 'endafter';

codesAfter : codeExpressionAfter
           | 'group' codeExpressionAfter* 'endgroup' ;

codeExpressionAfter:  figureExpressionDeclaration commandAfter ;

commandAfter: '.lightsOff;' | '.move(' expr_pos '),' INT ',' 'aVelocity);' | '.move(' ID_VARI ',' 'aVelocity);' ;


INT             : [-]?[0-9]+ ;

NEGINT: '-'INT;

VALUEFORPI : INT'*PI'  | NEGINT'*PI' ;



ONE_LETTER : [A-Z];

ID_VARI : 'aPos' | 'anotherPos' | 'zAxis' | 'yAxis' | 'xAxis';

VERSION         : INT '.' INT '.' INT ;


FLOAT           : [0-9]+ '.' [0-9]+ ;








ID_VARI_VELOCITYS : 'aVelocity' | 'rotVelocity';

COLOR : 'GREEN' | 'YELLOW' | 'RED';
NEWLINE : [\r\n] -> skip;

SPACES :  [ \t] -> skip;

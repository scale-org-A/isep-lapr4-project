grammar PortugueseDocument;

/*
 * Parser Rules
 */

template:
    intro
    NEWLINE NEWLINE
    ref
    NEWLINE NEWLINE
    body
    NEWLINE NEWLINE
    farewell
    NEWLINE NEWLINE
    '[page break]'
    NEWLINE NEWLINE
    show_details
    NEWLINE NEWLINE
    drones
    NEWLINE NEWLINE
    figures;

intro:
    'Exmos. Senhores'
    NEWLINE
    company_name=NAME
    NEWLINE
    address=ADDRESS
    NEWLINE
    vat=VAT;

ref:
    'Referência'
    proposal_number=PROPOSAL_NUMBER
    '/'
    date=DATE
    NEWLINE
    'Proposta de Show';

body:
    'A Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo.'
    NEWLINE
    'A Shodrone é uma empresa que dá prioridade à segurança, pelo que usa a mais avançada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows são prévia e cuidadosamente testados/simulados com a tecnologia AI-Test© antes de serem apresentados ao cliente. No link ' url=URL ' encontra-se um vídeo com a simulação do show proposto.'
    NEWLINE NEWLINE
    'Com a aplicação do AI-Test©, um exclusivo da Shodrone, temos a confiança de oferecer um seguro de responsabilidade civil no valor de ' price=PRICE ' para o show. Os dados detalhados do show são apresentados em anexo.'
    NEWLINE NEWLINE
    'Estando certos que seremos alvo da V/ preferência.'
    NEWLINE NEWLINE
    'Subscrevemo-nos ao dispor.';

farewell:
    'Melhores cumprimentos,'
    NEWLINE NEWLINE
    crm_name=NAME
    NEWLINE
    'CRM Manager';

show_details:
    'Anexo – Detalhes do Show'
    proposal_number=PROPOSAL_NUMBER
    NEWLINE NEWLINE
    'Local de realização – '
    address=ADDRESS
    NEWLINE
    'Data – '
    date=DATE
    NEWLINE
    'Hora – '
    time=TIME
    NEWLINE
    'Duração – '
    duration=NUMBER
    'minutos.';

drones:
    '#Lista de drones utilizados'
    drone+;

drone:
    NEWLINE
    drone_model=DRONE_MODEL
    '–'
    units=NUMBER
    'unidades.';

figures:
    '#Lista de figuras'
    figure+;

figure:
    NEWLINE
    figure_code=FIGURE_CODE
    ('–' | '-')
    description=NAME;

/*
 * Lexer Rules
 */

fragment LETTER: [a-zA-Z] ;
fragment WORD: LETTER+;
fragment PHRASE: WORD (WS WORD)*;
fragment DIGIT: [0-9];
fragment COMMA: ',';
fragment DOT: '.';
fragment DASH: ('–' | '-');
fragment DOUBLE_QUOTE: ':';

fragment POSTAL_CODE: DIGIT DIGIT DIGIT DIGIT DASH DIGIT DIGIT DIGIT;
fragment LETTER_OR_NUMBER: (LETTER|DIGIT);
fragment ALPHANUMERIC_3: LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER;
fragment ALPHANUMERIC_4: LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER ;
fragment ALPHANUMERIC_8: LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER ;
fragment ALPHANUMERIC_12: LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER LETTER_OR_NUMBER ;

NAME: 'STARTNAME' WS PHRASE(DASH PHRASE)? WS 'ENDNAME';
ADDRESS: 'STARTADDRESS' WS PHRASE COMMA WS PHRASE COMMA WS PHRASE COMMA WS POSTAL_CODE COMMA WS PHRASE WS 'ENDADDRESS';
VAT: 'STARTVAT' WS LETTER LETTER DIGIT DIGIT DIGIT DIGIT DIGIT DIGIT DIGIT DIGIT DIGIT WS 'ENDVAT';
PROPOSAL_NUMBER: 'STARTREF' WS ALPHANUMERIC_8 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_12 WS 'ENDREF';
DRONE_MODEL: 'STARTMODEL' WS LETTER_OR_NUMBER+  DASH LETTER_OR_NUMBER+ WS 'ENDMODEL';
FIGURE_CODE: 'STARTFIGCODE' WS DIGIT+ WS 'ENDFIGCODE';
DATE: 'STARTDATE' WS DIGIT DIGIT DIGIT DIGIT DASH DIGIT DIGIT DASH DIGIT DIGIT WS 'ENDDATE';
TIME: 'STARTTIME' WS DIGIT DIGIT DOUBLE_QUOTE DIGIT DIGIT WS 'ENDTIME';
NUMBER: 'STARTNUMBER' WS (DIGIT)+ WS 'ENDNUMBER';
URL: 'STARTURL' WS 'uploads/videos/'ALPHANUMERIC_8 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_12'.mp4' WS 'ENDURL';
PRICE: 'STARTPRICE' WS (DIGIT)+ DOT (DIGIT)+ WS 'ENDPRICE';

NEWLINE: [\r\n];
WS : [ \r\t]+ -> skip ;
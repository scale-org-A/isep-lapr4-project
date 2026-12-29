grammar CommonDocument;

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
    'Dear Sirs,'
    NEWLINE
    company_name=NAME
    NEWLINE
    address=ADDRESS
    NEWLINE
    vat=VAT;

ref:
    'Reference'
    proposal_number=PROPOSAL_NUMBER
    ' / '
    date=DATE
    NEWLINE
    'Show Proposal';

body:
    'Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.'
    NEWLINE
    'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link ' url=URL ' there is a video with a simulation of the proposed show.'
    NEWLINE NEWLINE
    'With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of ' price=PRICE ' for the show. Detailed show data is presented in the attachment.'
    NEWLINE NEWLINE
    'Being certain that we will be the target of your preference.'
    NEWLINE NEWLINE
    'We subscribe at your disposal.';

farewell:
    'Best regards,'
    NEWLINE NEWLINE
    crm_name=NAME
    NEWLINE
    'CRM Manager';

show_details:
    'Attachment – Show Details '
    proposal_number=PROPOSAL_NUMBER
    NEWLINE NEWLINE
    'Location – '
    address=ADDRESS
    NEWLINE
    'Date – '
    date=DATE
    NEWLINE
    'Time – '
    time=TIME
    NEWLINE
    'Duration – '
    duration=NUMBER
    'minutes.';

drones:
    '#List of used drones'
    drone+;

drone:
    NEWLINE
    drone_model=DRONE_MODEL
    '–'
    units=NUMBER
    ' units.';

figures:
    '#List of figures'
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
DRONE_MODEL: 'STARTMODEL' WS LETTER_OR_NUMBER+ DASH LETTER_OR_NUMBER+  WS 'ENDMODEL';
FIGURE_CODE: 'STARTFIGCODE' WS DIGIT+ WS 'ENDFIGCODE';
DATE: 'STARTDATE' WS DIGIT DIGIT DIGIT DIGIT DASH DIGIT DIGIT DASH DIGIT DIGIT WS 'ENDDATE';
TIME: 'STARTTIME' WS DIGIT DIGIT DOUBLE_QUOTE DIGIT DIGIT WS 'ENDTIME';
NUMBER: 'STARTNUMBER' WS (DIGIT)+ WS 'ENDNUMBER';
URL: 'STARTURL' WS 'uploads/videos/'ALPHANUMERIC_8 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_4 DASH ALPHANUMERIC_12'.mp4' WS 'ENDURL';
PRICE: 'STARTPRICE' WS (DIGIT)+ DOT (DIGIT)+ WS 'ENDPRICE';

NEWLINE: [\r\n];
WS : [ \r\t]+ -> skip ;
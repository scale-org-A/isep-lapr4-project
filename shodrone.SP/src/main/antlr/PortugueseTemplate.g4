grammar PortugueseTemplate;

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


intro: 'Exmos. Senhores' NEWLINE company NEWLINE address NEWLINE vat;

body:
    'A Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo.'
    NEWLINE
    'A Shodrone é uma empresa que dá prioridade à segurança, pelo que usa a mais avançada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows são prévia e cuidadosamente testados/simulados com a tecnologia AI-Test© antes de serem apresentados ao cliente. No link ' url ' encontra-se um vídeo com a simulação do show proposto.'
    NEWLINE NEWLINE
    'Com a aplicação do AI-Test©, um exclusivo da Shodrone, temos a confiança de oferecer um seguro de responsabilidade civil no valor de ' price ' para o show. Os dados detalhados do show são apresentados em anexo.'
    NEWLINE NEWLINE
    'Estando certos que seremos alvo da V/ preferência.'
    NEWLINE NEWLINE
    'Subscrevemo-nos ao dispor.';

farewell:
    'Melhores cumprimentos,'
    NEWLINE NEWLINE
    crm_name
    NEWLINE
    'CRM Manager';

show_details:
    'Anexo – Detalhes do Show '
    proposal
    NEWLINE NEWLINE
    'Local de realização – '
    address2
    NEWLINE
    'Data – '
    date
    NEWLINE
    'Hora – '
    time
    NEWLINE
    'Duração – '
    duration
    ' minutos.';
drones:
    '#Lista de drones utilizados'
    NEWLINE
    drone_model
    '–'
    units
    'unidades.';

figures:
    '#Lista de figuras'
     NEWLINE
     position
     ('–' | '-')
     description;

company: '[Company name]';
address: '[Address with postal code and country]';
vat: '[VAT Number]';
ref: 'Referência ' proposal ' / ' date NEWLINE 'Proposta de Show';
proposal: '[proposal number]' | '[show proposal number]';
date: '[date]' | '[date of the event]';
url: '[link to show simulation video]';
price: '[valor do seguro]';
crm_name: '[CRM Manager Name]';
duration: '[duration]';
drone_model: '[model]';
units: '[quantity]';
position: '[position in show]';
description: '[figure name]';
time: '[date of the event]';
address2: '[GPS coordinates of the location]';


NEWLINE: [\r\n];
WS : [ \r\t]+ -> skip ;
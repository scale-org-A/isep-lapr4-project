grammar VIPTemplate;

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


intro: 'Dear,' NEWLINE customer NEWLINE company NEWLINE address NEWLINE vat;

body:
    company 'is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.'
    NEWLINE
    'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link 'url' there is a video with a simulation of the proposed show.'
    NEWLINE NEWLINE
    'With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of ' price ' for the show. Detailed show data is presented in the attachment.'
    NEWLINE NEWLINE
    'Looking forward to hearing from you soon.';

farewell:
    'Best regards,'
    NEWLINE NEWLINE
    crm_name
    NEWLINE
    'CRM Manager';

show_details:
    'Attachment – Show Details '
    proposal
    NEWLINE NEWLINE
    'Location – '
    address2
    NEWLINE
    'Date – '
    date
    NEWLINE
    'Time – '
    time
    NEWLINE
    'Duration – '
    duration
    ' minutes.';
drones:
    '#List of used drones'
    NEWLINE
    drone_model
    '–'
    units
    ' units.';

figures:
    '#List of figures'
     NEWLINE
     position
     ('–' | '-')
     description;

company: '[Company Name]' ;
address: '[Address with postal code and country]';
vat: '[VAT Number]';
ref: 'Reference ' proposal ' / ' date NEWLINE 'Show Proposal';
proposal: '[proposal number]' | '[show proposal number]';
date: '[date]' | '[date of the event]';
url: '[link to show video]';
price: '[insurance amount]';
crm_name: '[CRM Manager Name]';
duration: '[duration]';
drone_model: '[model]';
units: '[quantity]';
position: '[position in show]';
description: '[figure name]';
time: '[time of the event]';
address2: '[GPS coordinates of the location]';
customer: '[Customer Representative Name]';
NEWLINE: [\r\n];
WS : [ \r\t]+ -> skip ;
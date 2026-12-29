# Documentation: LPROG – US347

### Description

This document outlines the work developed for:

- **US347**: **Generation and validation of show proposals using grammar-based template handling.**

As a CRM Manager, I want the system to:

- Generate a proposal document from a predefined template.

- Replace placeholders with actual data from a ShowProposal object.

- Validate the replaced content against expected formats.

- Produce a clean, finalized proposal ready for use.ut is a clean, formatted proposal document ready for client delivery.

---

### System Design Overview

The proposal generation system handles three different templates, each with its own structure, formatting, and required placeholder fields. To support these templates, the system uses a total of six grammars, organized into two processing phases per template:

- Phase 1 – Template Grammar (Placeholder Replacement):
    - Each template has a dedicated grammar that parses its specific structure and recognizes placeholders.

    - A visitor replaces these placeholders with values from a ShowProposal object, while marking them with START_<field> and END_<field> to enable easy post-processing.

- Phase 2 – Document Grammar (Validation & Finalization):
    - Each template's output from Phase 1 is then parsed using a document grammar that is uniquely associated with that same template.
    - A second visitor:

    - Validates the replaced content (e.g., ensuring VAT numbers, dates, coordinates match expected regex patterns).

     - Removes the START_ / END_ markers.

     - Outputs the final, clean, ready-to-send proposal document.


| Template Type     | Template Grammar        | Document Grammar        |
|-------------------|-------------------------|-------------------------|
| Template 1        | `CommonTemplate.g4`     | `CommonDocument.g4`     |
| Template 2 | `PortugueseTemplate.g4` | `PortugueseTemplate.g4` |
| Template 3 | `VIPTemplate.g4`        | `VIPDocument.g4`        |

---

#### Examples:

For the following template:


```
Dear,
[Customer Representative Name]
[Company name]
[Address with postal code and country]
[VAT Number]

Reference [proposal number] / [date]
Show Proposal

[Company Name] is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.
Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link [link to show video] there is a video with a simulation of the proposed show.

With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of [insurance amount] for the show. Detailed show data is presented in the attachment.

Looking forward to hearing from you soon.

Best regards,

[CRM Manager Name]
CRM Manager

[page break]

Attachment – Show Details [show proposal number]

Location – [GPS coordinates of the location]
Date – [date of the event]
Time – [time of the event]
Duration – [duration] minutes

#List of used drones
[model] – [quantity] units.
...

#List of figures
[position in show] – [figure name]
...

```

The Visitor for template should output the following:
```
Dear,
STARTNAME Gabriela Teixeira ENDNAME
STARTNAME Companhia flor ENDNAME
STARTADDRESS Avenida dos Aliados, Porto, Porto, 4405-905, Portugal ENDADDRESS
STARTVAT PT123123123 ENDVAT

Reference STARTREF 8688ce3c-f8ad-4911-a08b-e84b40d21561 ENDREF / STARTDATE 2025-06-16 ENDDATE
Show Proposal

STARTNAME Companhia Flor ENDNAME is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.
Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link STARTURL uploads/videos/19085078-54f5-44b5-9070-3d4aefe13764.mp4 ENDURL there is a video with a simulation of the proposed show.

With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of STARTPRICE 200.0 ENDPRICE for the show. Detailed show data is presented in the attachment.

Looking forward to hearing from you soon.

Best regards,

STARTNAME CRM Gabi ENDNAME
CRM Manager

[page break]

Attachment – Show Details STARTREF 8688ce3c-f8ad-4911-a08b-e84b40d21561 ENDREF

Location – STARTADDRESS Rua da alegria, Porto, Porto, 4405-956, Portugal ENDADDRESS
Date – STARTDATE 2025-06-16 ENDDATE
Time – STARTTIME 10:36 ENDTIME
Duration – STARTNUMBER 10 ENDNUMBER minutes.

#List of used drones
STARTMODEL SKI-TO12 ENDMODEL – STARTNUMBER 10 ENDNUMBER units.

#List of figures
STARTFIGCODE 1 ENDFIGCODE – STARTNAME description ola ENDNAME
```

And then the visitor for the document should validate and generate the clean file

```
Dear,
Gabriela Teixeira  
Companhia flor  
Avenida dos Aliados, Porto, Porto, 4405-905, Portugal  
PT123123123

Reference 8688ce3c-f8ad-4911-a08b-e84b40d21561 / 2025-06-16  
Show Proposal

Companhia Flor is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.  
Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link uploads/videos/19085078-54f5-44b5-9070-3d4aefe13764.mp4 there is a video with a simulation of the proposed show.

With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of 200.0 for the show. Detailed show data is presented in the attachment.

Looking forward to hearing from you soon.

Best regards,  
CRM Gabi  
CRM Manager

[page break]

Attachment – Show Details 8688ce3c-f8ad-4911-a08b-e84b40d21561

Location – Rua da alegria, Porto, Porto, 4405-956, Portugal  
Date – 2025-06-16  
Time – 10:36  
Duration – 10 minutes.

#List of used drones  
SKI-TO12 – 10 units.

#List of figures  
1 – description ola

```

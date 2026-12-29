# US347-  Proposal generation

## 1. Requirements Engineering

### 1.1. User Story Description

As CRM Manager, I want the system to validate the proposal template and to generate the proposal11
document for the show proposal
### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> The CRM
Collaborator is then able to generate a show proposal with the figures the customer desires. If the
customer accepts the proposal, the CRM Collaborator updates the status of the request and the
proposal, and it goes into production.

**From the client clarifications:**


### 1.3. Acceptance Criteria
* **AC1**: The system must validate the syntax of any submitted proposal template using TemplateValidatorPlugin
* **AC2**: The system must generate a proposal document if the template was validated by replacing all placeholders in the template with corresponding variable values using ProposalDocumentGeneratorPlugin.
  using the correct plugin.


### 1.4. Found out Dependencies

* There is a dependency on "US310 - Create SHow Proposal, since it is needed the template of it to validate 



### 1.5 Input and Output Data

**Input Data:**
    - show proposal

**Output Data:**
* in(successfull) message

 
### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us234-system-sequence-diagram.png)


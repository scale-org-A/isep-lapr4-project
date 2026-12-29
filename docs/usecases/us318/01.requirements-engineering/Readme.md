# US318 - Templates for show proposals

## 1. Requirements Engineering

### 1.1. User Story Description

As CRM Manager, I want to be able to configure the template that formats the document to be sent to
the customer. The plugin used to validate the proposal template must be previously registered in the
system
### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> The CRM
Collaborator is then able to generate a show proposal with the figures the customer desires. If the
customer accepts the proposal, the CRM Collaborator updates the status of the request and the
proposal, and it goes into production.

**From the client clarifications:**


### 1.3. Acceptance Criteria
* **AC1**:
  The template should be validated using the ANTLRTemplateValidator


### 1.4. Found out Dependencies

* There is a dependency on "US347 - Since the ANTLRTemplateValidator should exist in order to validate the template before accepting the configuration



### 1.5 Input and Output Data

**Input Data:**
- show proposal

**Output Data:**
* in(successfull) message


### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us318-system-sequence-diagram.png)


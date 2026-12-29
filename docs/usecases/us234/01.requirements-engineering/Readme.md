# US234 - Decommission figure

## 1. Requirements Engineering

### 1.1. User Story Description

As CRM Manager, I want to decommission a figure from the catalogue so that it will not be used anymore
### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> "Shodrone has a library of figures and sequences and allows clients to select sets of them for their personalized shows."

> "In the system, a figure has a code, a description, a version and, if it is an exclusive one, the client, as well as the actual figure DSL code and DSL version."

> "Figures are classified with a category and a set of keywords. If a figure is custom-made to a customer's request it is not public and can only be used in shows for that customer."

> "A CRM Collaborator needs to list all public figures in the catalogue to select them during a show request proposal."

**From the client clarifications:**


### 1.3. Acceptance Criteria
* **AC1**: the status of a figure should change to decommissioned**
* **AC2**: only active figures can be decommissioned
* **AC3**: a figure can have more than one version, so when decommissioning a figure, the version of that figure should be chosen



### 1.4. Found out Dependencies

* There is a dependency on "US233 - Add Figure to the catalogue" because figures need to be added to the catalogue before they can be decommissioned



### 1.5 Input and Output Data

**Input Data:**
  - **Selected Data:**
    - figure to decommission

**Output Data:**
* **List of public figures in the catalogue including:**
- in(successfull) message

 
### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us234-system-sequence-diagram.png)


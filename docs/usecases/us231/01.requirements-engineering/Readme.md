# US231 - List Public Figures in Catalogue

## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator, I want to list all public figures in the catalogue so that I can select them during a show request proposal.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> "Shodrone has a library of figures and sequences and allows clients to select sets of them for their personalized shows."

> "In the system, a figure has a code, a description, a version and, if it is an exclusive one, the client, as well as the actual figure DSL code and DSL version."

> "Figures are classified with a category and a set of keywords. If a figure is custom-made to a customer's request it is not public and can only be used in shows for that customer."

> "A CRM Collaborator needs to list all public figures in the catalogue to select them during a show request proposal."

**From the client clarifications:**

> **Question:** What information should be shown when listing the figures in the catalogue?
>
> **Answer:** 
> When listing figures, show the figure code, description, category, and keywords for each figure.

### 1.3. Acceptance Criteria
* **AC1: Only public figures (non-exclusive) should be listed in the catalogue**
* **AC2: The listing should show the figure code, category, and keywords for each figure**
* **AC3: Decommissioned figures should not appear in the listing**

### 1.4. Found out Dependencies

* There is a dependency on "US233 - Add Figure to the catalogue" because figures need to be added to the catalogue before they can be listed.


### 1.5 Input and Output Data

**Input Data:**
  - **Selected Data:**
    - Option to list figures in the catalogue

**Output Data:**
* **List of public figures in the catalogue including:**
- Figure Code
- Figure Category name
- Figure Description
- Figure Keyword(s)
- Figure Version

* **Warnings or Errors (if applicable):**
- Message if no public figures are found in the catalogue

 
### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us231-system-sequence-diagram.png)


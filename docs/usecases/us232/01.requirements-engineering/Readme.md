# US232 - Search Figure in catalogue


## 1. Requirements Engineering

### 1.1. User Story Description

As CRM Collaborator, I want to search the figure catalogue by category and/or keyword.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> "Shodrone has a library of figures and sequences and allows clients to select sets of them for their personalized shows."

> "In the system, a figure has a code, a description, a version and, if it is an exclusive one, the client, as well as the actual figure DSL code and DSL version."

> "Figures are classified with a category and a set of keywords. If a figure is custom-made to a customer's request it is not public and can only be used in shows for that customer."

**From the client clarifications:**

### 1.3. Acceptance Criteria
* **AC1: The search should ignore accents and shouldn’t be case sensitive**

### 1.4. Found out Dependencies

* There is a dependency on "US233 - Add Figure to the catalogue" because figures need to be added to the catalogue before they can be searched

### 1.5 Input and Output Data

**Input Data:**
    - Category or/and keyword

**Output Data:**
* **List of public figures in the catalogue including:**
- Figure code
- Figure Description
- Figure Category
- Figure Keywords

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us232-system-sequence-diagram.png)


# US224 -  Disable a customer representative


## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator, I want to disable a customer representative so that they are not contacted in the future.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> A customer may have several representatives/employees interacting with the company, thus a list of
these representatives must be stored for each customer. Email (valid company email), name and
position will probably be enough for the purpose of the system. The set of active representatives may
change over time.
> 

**From the client clarifications:**

> **Question:**
>
> **Answer:**



### 1.3. Acceptance Criteria

* **AC1:** Representatives status must change to disabled

### 1.4. Found out Dependencies

* There is a dependency with "US220 - Register customer", given that, to be able to edit the representative, it must exist on the system along with its customer.
* There is a dependency with "US221 - Add a customer representative", given that, to be able to edit the representative, it must exist on the system.

### 1.5 Input and Output Data

* **Input Data:**
* **Selected Data:**
    - The representative it wishes to edit the information about

**Output Data:**
* **Confirmation of Operation:**
    - A message confirming that the operation has been completed successfully

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors

* **Operational Feedback:**
    - A message containing all the data of the representative.

### 1.6. System Sequence Diagram (SSD)

![us224-system-sequence-diagram.svg](png/us224-system-sequence-diagram.png)
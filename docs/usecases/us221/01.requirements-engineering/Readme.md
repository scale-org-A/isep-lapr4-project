# US221 - Add a Customer Representative

## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator, I want to register a new representative of a customer.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> "A customer may have several representatives/employees interacting with the company, thus a list of these representatives must be stored for each customer. Email (valid company email), name and position will probably be enough for the purpose of the system. The set of active representatives may change over time."

> "The customer representative will also be a user of the system (Customer App). There is no need to verify that customer representative's email in the customer's domain. Actually this could be extremely difficult or even impossible, and many users have emails outside the company's domain."


**From the client clarifications:**

> **Question:** 
>
> **Answer:** 



### 1.3. Acceptance Criteria
* **AC1: The customer representative will also be a user of the system (Customer App)**
* **AC2: There is no need to verify that customer representative's email is in the customer's domain**
* **AC3: For each representative, the system must store email, name, and position**

  

### 1.4. Found out Dependencies

* There is a dependency on "<u>US220 - Register customer</u>" because a customer must exist in the system before adding representatives for that customer.
* There is a dependency on "<u>US210 - Authentication and authorization</u>" because the customer representative will also be a user of the system.


### 1.5 Input and Output Data

**Input Data:**
  - **Selected Data:**
    - Customer (from a list of existing customers)

  - **Typed Data:**
    - Representative's name
    - Representative's email (valid email)
    - Representative's position in the company
    - Representative's phone number (optional)

**Output Data:**
* **Confirmation of Operation:**
  - Success message confirming the customer representative was added

* **Warnings or Errors (if applicable):**
  - If the email is already registered in the system
  - If required fields are missing
  - If email format is invalid

* **Operational Feedback:**
  - List of current representatives for the selected customer

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](svg/us221-system-sequence-diagram.svg)


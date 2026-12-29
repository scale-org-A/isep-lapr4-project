# US220 - Register Customer

## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator, I want to register a customer, and that the system automatically creates a customer representative for that customer.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> Shodrone works only in the European corporate and public markets.

> In the system, a customer has the usual information for an enterprise, public entity, etc., including a unique European VAT number, an address, etc.

> A customer may have several representatives/employees interacting with the company, thus a list of these representatives must be stored for each customer. Email (valid company email), name and position will probably be enough for the purpose of the system. The set of active representatives may change over time.

> A customer will also have status. A CRM collaborator can only submit show request of active customers and “VIP” customers have always priority over “Regular” customers.

> Only CRM Managers can register customers in the system and change their status (Deleted, Infringement, Created, Regular, VIP)

**From the client clarifications:**

> **Question:** 
>
> **Answer:** 



### 1.3. Acceptance Criteria

* **AC1:** For each customer, the system must store the (unique) European VAT, Name and Address
* **AC2:** The system must be able to distinguish between regular customers and VIP customers.
* **AC3:** The system must be able to attribute a Deleted, Infringement, Created, Regular or VIP status to a client.
* **AC4:** This must also be achieved by a bootstrap process.
* **AC5:** When creating the customer, a representative must also be created 

### 1.4. Found out Dependencies

There are no dependencies for this user story.

### 1.5 Input and Output Data

**Input Data:**
  - **Typed Data:**
    - Customer's name
    - Customer's VAT Number (must be unique)
    - Customer's address
    - Customer's status (Regular, VIP)

**Output Data:**
* **Confirmation of Operation:**
  - Success message confirming the customer was added
  - Execute Customer Representative creation process

* **Warnings or Errors (if applicable):**
  - If the vat number is already registered in the system
  - If required fields are missing
  - If email format is invalid

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us220-system-sequence-diagram.png)


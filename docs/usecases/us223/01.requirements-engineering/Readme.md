# US223 - Edit customer representative 

## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator, I want to edit the information (email and phone number) of a customer representative.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> Shodrone works only in the European corporate and public markets. In the system, a customer has the
 usual information for an enterprise, public entity, etc., including a unique European VAT number, an
 address, etc.
A customer may have several representatives/employees interacting with the company, thus a list of
these representatives must be stored for each customer. Email (valid company email), name and
position will probably be enough for the purpose of the system. The set of active representatives may
change over time.
> A customer will also have status. A CRM collaborator can only submit show request of active customers
and “VIP” customers have always priority over “Regular” customers. Only CRM Mangers can register
customers in the system and change their status (Deleted, Infringement, Created, Regular, VIP).

**From the client clarifications:**

> **Question:** Um representante pode atender vários clientes, ou cada cliente tem seus próprios representantes, sem compartilhamento entre eles?
>
> **Answer:** Os representantes não são partilhados entre clientes.

### 1.3. Acceptance Criteria

* **AC1:** The representative must exist on the system.
* **AC2:** The representative is only associated to one customer. 

### 1.4. Found out Dependencies

* There is a dependency with "US220 - Register customer", given that, to be able to edit the representative, it must exist on the system along with its customer. 
* There is a dependency with "US221 - Add a customer representative", given that, to be able to edit the representative, it must exist on the system.

### 1.5 Input and Output Data

**Input Data:**
* **Typed data:**
  - The email and phone number to change 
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

![System Sequence Diagram - Success Scenario](svg/png)


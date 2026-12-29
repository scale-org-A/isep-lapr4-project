# US212 - Disable/enable users

## 1. Requirements Engineering

### 1.1. User Story Description

As Administrator, I want to be able to disable/enable users of the backoffice.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> A user is someone with access to the system. It is identified by a unique valid email from Shodrone's domain (showdrone.com). A user also has a name and phone number. Users must authenticate into the system to do anything.

> As Project Manager, I want the system to support and apply authentication and authorization for all its users and functionalities.


**From the client clarifications:**

> **Question:** 
> 
> **Answer:** 



### 1.3. Acceptance Criteria
* **AC1: Administrators can disable any active user in the system**
* **AC2: Administrators can enable any disabled user in the system**
* **AC3: Disabled users cannot log into the system**
* **AC4: The user's status is properly maintained in the database**
* **AC5: The action should be logged for audit purposes**
  

### 1.4. Found out Dependencies

* There is a dependency on "<u>US211 (Register users): Newly registered users should start with an "active" status</u>" because the new users are always in the "active" status.

* There is a dependency on "<u>US213 (List users): The list of users should display their current status</u>" because the Admin needs to have an option for the User based on the current status

### 1.5 Input and Output Data

**Input Data:**
  - **Selected Data:**
    - UserID
    - Options(Enable/Disable based on the actual status)

**Output Data:**
* **Confirmation of Operation:**
  - A message confirming that the operation have been completed successfully
  
* **Warnings or Errors (if applicable):**
  - Notifications of any input errors

* **Operational Feedback:**
  - A message informing that the User can access the system again or cannot access the system after the operation.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us212-system-sequence-diagram.png)


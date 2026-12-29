# US211 - Register users

## 1. Requirements Engineering

### 1.1. User Story Description

As Administrator, I want to be able to register users of the backoffice.


### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> A user is someone with access to the system. It is identified by a unique valid email from Shodrone’s
domain (showdrone.com). A user also has a name and phone number. Users must authenticate into
the system to do anything.
At the moment, Shodrone’s management hasn’t yet decide if a user can have multiple roles in the
system. Right now, none has, but that may happen it the future. The number of roles is poised to rise
in the future.
> 

**From the client clarifications:**

> **Question:**
>
> **Answer:**



### 1.3. Acceptance Criteria

* **AC1:** This must also be achieved by a bootstrap process.
* **AC2:** A user only has one role associated with it. 

### 1.4. Found out Dependencies

* No found out dependencies 

### 1.5 Input and Output Data

**Input Data:**
* **Typed data:**
  - Email 
  - Password 
  - Name 
  - Phone Number 
* **Selected Data:**
  - Role of the User 

**Output Data:**
* **Confirmation of Operation:**
    - A message confirming that the operation has been completed successfully

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors

* **Operational Feedback:**
    - A message containing all the data of the user 

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us211-system-sequence-diagram-System_Sequence_Diagram__SSD____Register_Users_Success_Scenario.png)


# US210 - Authentication and Authorization

## 1. Requirements Engineering

### 1.1. User Story Description

As a Project Manager, I want the system to support and apply authentication and authorization for all its users and functionalities.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> A user is someone with access to the system. It is identified by a unique valid email from Shodrone’s domain (showdrone.com). A user also has a name and phone number. Users must authenƟcate into5
the system to do anything.
> At the moment, Shodrone’s management hasn’t yet decide if a user can have multiple roles in the system.
Right now, none has, but that may happen it the future. The number of roles is poised to rise in the future.


**From the client clarifications:**

> **Question:** 
>
> **Answer:** 

### 1.3. Acceptance Criteria

* **AC1: The system must require users to login before accessing any feature**
* **AC2: A user with administrative powers must be preloaded via a bootstrap process**
* **AC3: The system must support all business roles for authorization**
  

### 1.4. Found out Dependencies

There are no dependencies for this user story.

### 1.5 Input and Output Data

**Input Data:**
  - **Typed Data:**
    - User's email
    - Password

**Output Data:**
* **Confirmation of Operation:**
  - Access to the system granted

* **Warnings or Errors (if applicable):**
  - If the credentials are incorrect
  - If required fields are missing

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us210-system-sequence-diagram.png)


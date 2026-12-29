# US213 - List users

## 1. Requirements Engineering

### 1.1. User Story Description

As Administrator, I want to be able to list the users of the backoffice, including their status.


### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> A user is someone with access to the system. It is idenƟfied by a unique valid email from Shodrone’s
domain (showdrone.com). A user also has a name and phone number. Users must authenƟcate into
the system to do anything.
> At the moment, Shodrone’s management hasn’t yet decide if a user can have multiple roles in the
system. Right now, none has, but that may happen it the future. The number of roles is poised to rise
in the future.

**From the client clarifications:**

> **Question:**
>
> **Answer:**



### 1.3. Acceptance Criteria

* **AC1:** At least one User must exist in the system 
* **AC2:** The feature must show the status of the System Users too

### 1.4. Found out Dependencies

* u211 (register users) - in order to list the users in the system they should have been created 

### 1.5 Input and Output Data

**Input Data:**
* **none**
 

**Output Data:**
* **Users (User name and role) and their status**


### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us213-system-sequence-diagram.png)


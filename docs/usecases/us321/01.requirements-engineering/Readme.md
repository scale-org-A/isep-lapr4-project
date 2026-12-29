# US321 - Add maintenance type

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to add a maintenance type.


### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> The maintenance types apply to all drone models. 
> Some maintenance operations reset the usage time counter of the drone. 
> A drone is said to require preventive maintenance when its usage exceeds the maintenance threshold defined for that model.

**From the client clarifications:**

> **Question:** 
>
> **Answer:** 

### 1.3. Acceptance Criteria

* **AC1:** The maintenance types apply to all drone models.
* **AC2:** The user can define a name and description for the maintenance type.
* **AC3:** Duplicate type names are not allowed.

### 1.4. Found out Dependencies

* None

### 1.5 Input and Output Data

**Input Data:**
- **Typed Data:**
   - Maintenace type's name
   - Maintenace type's description
   - If the usage time needs to be reset when the maintenance is done 

**Output Data:**
* **Confirmation of Operation:**
  - Success message confirming the maintenance type was added

* **Warnings or Errors (if applicable):**
  - If the name is already registered in the system
  - If required fields are missing
  - If name format is invalid

* **Operational Feedback:**
  - Message of success indicating the maintenance type has been successfully added 

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us321-system-sequence-diagram.png)


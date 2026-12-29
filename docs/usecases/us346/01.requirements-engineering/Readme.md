# US346 - Validation of a drone program

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to validate the syntax of the code for a specific drone in a given show/figure,
so that I can later test the figure/show.


### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> The system shall expose a validation endpoint that accepts a generated drone program for a given show/figure 
> and returns syntactic validation results.

**From the client clarifications:**

> **Question:** 
>
> **Answer:** 

### 1.3. Acceptance Criteria

* **AC1:** User selects a generated drone program and runs validation.
* **AC2:** Syntax errors are reported with details.
* **AC3:** Successful validation locks the program for testing.
* **AC4:** The ANTLR tool should be used. 

### 1.4. Found out Dependencies

* There is a dependency with "US344 - Generation of a Drone Program", given that, to perform validation, the code must be generated first.
* There is a dependency with "US345 - Drone Language Plugin", given that the corresponding parser plugin must be deployed for the drone's language..

### 1.5 Input and Output Data

**Input Data:**
- **Typed Data:**
   - Drone program to be validated 

**Output Data:**
* **Confirmation of Operation:**
  - Success message confirming the drone program was validated 

* **Warnings or Errors (if applicable):**
  - If the drone program given is incorrect 

* **Operational Feedback:**
  - Message of success indicating the drone program has been validated 

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us346-system-sequence-diagram.png)


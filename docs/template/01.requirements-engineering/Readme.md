# US000 - Title

## 1. Requirements Engineering

### 1.1. User Story Description

As a <>, I wish <>.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**


> **

> **


**From the client clarifications:**

> **Question:** 
>
> **Answer:** 


### 1.3. Acceptance Criteria
* **AC1: **
 
### 1.4. Found out Dependencies

* There is a dependency on "<u>

### 1.5 Input and Output Data

**Input Data:**
  * **Typed Data**:

  * **Selected Data:**:

**Output Data:**

* **Confirmation of Registration**:
  - A message confirming that the check-up details have been successfully logged for the vehicle, with validation against the most recent prior data from <u>US006</u>.

* **Warnings or Errors (if applicable)**:
  - Notifications of any input errors, such as an invalid Vehicle ID format, a check-up date that precedes the last recorded date, or an odometer reading that is less than or equal to the previous entry.

* **Operational Feedback**:
  - Clear indication of whether the check-up registration was successful or not. If unsuccessful, detailed feedback will be provided, highlighting the nature of the issue, such as attempting to register a check-up with a date earlier than the last check-up or an odometer reading that does not reflect an increase, and instructions for rectifying the data to enable a valid re-entry.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](svg/usXXX-system-sequence-diagram.svg)


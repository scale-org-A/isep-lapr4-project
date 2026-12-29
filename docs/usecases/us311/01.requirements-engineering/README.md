# US311 - Add drones to Show Proposal

## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator,
I want to configure the list of drone models (quantity and type) in a show proposal,
so that the proposal reflects only drones available in Shodrone’s inventory.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> **The show proposal includes the total number of drones and their respective types to be used in the show.**

**From the client clarifications:**

> **Question:**
>
> **Answer:**

### 1.3. Acceptance Criteria

* **AC1:** The CRM Collaborator can add multiple drone models and specify quantities.
* **AC2:** Only models present in the inventory can be selected.
* **AC3:** No conflict check is performed against other shows on the same date.
* **AC4:** The number of drones of a given type in a proposal cannot exceed the total number of active drones of that type in the inventory.

### 1.4. Found out Dependencies

* There is a dependency on **US310 (Register show proposal)** - A show proposal must exist before drones can be added.

### 1.5 Input and Output Data

**Input Data:**

* **Selected Data:**
    - The type of drone to be added (from available drone models in the inventory)

* **Typed data:**
    - Amount of each drones to be added

**Output Data:**
* **Confirmation of Operation:**
    - A message confirming that the operation has been completed successfully

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us311-system-sequence-diagram.png)
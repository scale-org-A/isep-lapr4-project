
# US326 – Add Maintenance Record to a Drone

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to add a maintenance record to a given drone so that its service history is always complete and accurate.
A maintenance record refers to an existing maintenance type. Some maintenance operations reset the drone’s usage‐time counter.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> The system must allow a Drone Tech to select a drone and record a new maintenance event against it.
> Maintenance types are predefined (e.g., inspection, battery swap, firmware update).
> Certain maintenance types (e.g., full overhaul) reset the drone’s usage counter to zero.

**From Client Clarifications:**

* **Question:** Which fields are mandatory when creating a maintenance record?
  **Answer:** Date of maintenance, maintenance type, technician name, and a description/notes are all required.
* **Question:** Should the system prompt to reset the usage counter automatically when applicable?
  **Answer:** Yes—if the selected maintenance type resets usage, display “Reset usage counter?” with the default set to Yes.

### 1.3. Acceptance Criteria

* **AC1:** Drone Tech can select an existing drone by ID or name.
* **AC2:** Drone Tech can choose a maintenance type from the predefined list.
* **AC3:** Date, technician name, and description are required fields.
* **AC4:** If the chosen maintenance type resets usage, the system prompts for confirmation and, upon acceptance, zeroes the usage counter.
* **AC5:** After saving, the new record appears in the drone’s maintenance history, correctly ordered by date.
* **AC6:** Validation errors are shown if required fields are missing or invalid.

### 1.4. Dependencies

* **US320 (Manage Drone Inventory):** Drone must exist in the system before a record can be added.
* **US322 (Record Maintenance Results):** Maintenance types must be defined and available.
* **Maintenance Logging Service:** Backend endpoint for persisting maintenance records.

### 1.5. Input and Output Data

**Input Data:**

* **Typed Data:**

  * Maintenance date (date picker)
  * Technician name (text)
  * Description/notes (textarea)
* **Selected Data:**

  * Drone (dropdown of existing drones by ID/name)
  * Maintenance type (dropdown of predefined types)

**Output Data:**

* **Confirmation Message:** “Maintenance record added successfully.”
* **Updated History View:** The new entry at its chronological position in the drone’s history.
* **Error Messages:** Clear feedback for missing or invalid inputs.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram – Success Scenario](svg/us326-system-sequence-diagram.png)
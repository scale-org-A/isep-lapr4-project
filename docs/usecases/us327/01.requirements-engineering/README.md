

# US327 – Register Drone Usage Time

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to record the flying/usage time of a given drone so I can track total hours and plan preventive maintenance.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> The system should accept a time duration (in hours and minutes) and add it to the drone’s cumulative usage.
> Usage entries must include date, duration, and optional notes.

**From Client Clarifications:**

* **Question:** Can I back-date a usage entry?
  **Answer:** Yes—past dates are allowed; future dates are not.
* **Question:** Is there a maximum duration per entry?
  **Answer:** Yes—a maximum of 24 hours per entry.

### 1.3. Acceptance Criteria

* **AC1:** Drone Tech can select a drone by ID or name.
* **AC2:** Drone Tech can enter a date (on or before today) and usage time in hours and minutes.
* **AC3:** Notes are optional.
* **AC4:** On save, the system adds the entry to the drone’s cumulative usage counter.
* **AC5:** Entries exceeding 24 hours or with future dates are rejected with an error message.
* **AC6:** A confirmation “Usage time recorded successfully” is displayed.

### 1.4. Dependencies

* **US320 (Manage Drone Inventory):** Drone must exist in the system.
* **Usage Tracking Service:** Backend API to store and aggregate usage entries.

### 1.5. Input and Output Data

**Input Data:**

* **Typed Data:**

  * Usage date (date picker)
  * Hours (numeric)
  * Minutes (numeric)
  * Notes (textarea, optional)
* **Selected Data:**

  * Drone (dropdown of existing drones)

**Output Data:**

* **Confirmation Message:** “Recorded Xh Ym usage on Drone ID #.”
* **Updated Total Usage:** New cumulative total displayed.
* **Error Messages:** Feedback for invalid dates or durations >24h.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram – Success Scenario](svg/us327-system-sequence-diagram.png)
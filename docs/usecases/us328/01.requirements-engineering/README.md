
# US328 – List Drones Needing Preventive Maintenance

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to list all drones requiring preventive maintenance on a given date so I can schedule service before failures occur.
A drone requires preventive maintenance when its usage exceeds the maintenance threshold defined for its model.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> The system should compare each drone’s total usage against its model’s maintenance threshold and list those exceeding it.
> The list view must include drone ID, model, total usage, threshold, and days overdue.

**From Client Clarifications:**

* **Question:** Can I filter the list by model or base location?
  **Answer:** Yes—filters by drone model and/or base location are required.
* **Question:** How is “days overdue” calculated?
  **Answer:** (Total usage – Threshold) ÷ Average daily usage.

### 1.3. Acceptance Criteria

* **AC1:** Drone Tech inputs a reference date.
* **AC2:** System retrieves all active drones and computes usage versus threshold.
* **AC3:** Display a table of drones where usage ≥ threshold, with columns:

  * Drone ID
  * Model
  * Total Usage
  * Threshold
  * Days Overdue
* **AC4:** Provide filters for model (multi-select) and location (multi-select).
* **AC5:** Allow export of the resulting list to CSV or PDF.

### 1.4. Dependencies

* **US320 (Manage Drone Inventory)**
* **US322 (Record Maintenance Results)**
* **Usage Tracking Service**
* **Threshold Configuration Service**

### 1.5. Input and Output Data

**Input Data:**

* **Typed Data:** Reference date (date picker)
* **Selected Data:** Model filter, location filter (optional multi-selects)

**Output Data:**

* **Maintenance List:** Table as described in AC3.
* **Export Controls:** Buttons for CSV/PDF download.
* **No-Data Message:** “No drones require preventive maintenance on this date.”

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram – Success Scenario](svg/us328-system-sequence-diagram.png)

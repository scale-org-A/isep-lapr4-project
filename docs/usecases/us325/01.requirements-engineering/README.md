# US325 - List Maintenance History of a Drone

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to list a drone’s maintenance history between two dates so I can review past work and plan future servicing.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> **As a Drone Tech, I want to list a drone’s maintenance history between two dates so I can review past work and plan future servicing.**

> **The system should display a chronologically ordered list of maintenance records for the selected drone within the specified date range.**

> **Each maintenance record includes the date, technician name, maintenance type, and a brief description of the work performed.**

> **Records should be filterable by maintenance type (e.g., inspection, repair, replacement).**

**From the client clarifications:**

> **Question:** Can I filter by specific maintenance types and export the result?
>
> **Answer:** Yes. The list view should allow filtering by type and offer an export to CSV option.

> **Question:** What should happen if no records are found in the date range?
>
> **Answer:** Display a clear message indicating no maintenance history exists for that period, with an option to adjust the dates.

### 1.3. Acceptance Criteria

* **AC1:** The system must allow the Drone Tech to select a specific drone by ID or name.
* **AC2:** The system must allow the Drone Tech to input a start date and an end date for the query.
* **AC3:** The system must display all maintenance records for the selected drone that fall between the given dates, ordered by date ascending.
* **AC4:** Each record displayed must include: date, technician name, maintenance type, and description.
* **AC5:** The Drone Tech can filter the displayed list by maintenance type.
* **AC6:** The Drone Tech can export the filtered list to a CSV file.
* **AC7:** If no records exist in the date range, the system displays a friendly “no records found” message and suggests adjusting the dates.

### 1.4. Found out Dependencies

* **US320 (Manage Drone Inventory)** – Drone must exist in the system to query history.
* **US321 (Schedule Maintenance)** – Maintenance events must be scheduled and recorded.
* **US322 (Record Maintenance Results)** – Maintenance details must be saved in the maintenance database.
* Dependency on the maintenance logging service that stores records.

### 1.5. Input and Output Data

**Input Data:**

**Typed Data:**

* Start date (date picker)
* End date (date picker)

**Selected Data:**

* Drone ID or name (from existing drone list)
* Maintenance type filter (optional, multi-select)

**Output Data:**

* **Maintenance List:**

  * A table or list view of maintenance records, each including:

    * Date of maintenance
    * Technician name
    * Maintenance type
    * Description of work performed
* **Export Link/Button:**

  * Option to download the (filtered) records as a CSV file.
* **No Records Indicator:**

  * A message when no records match the criteria, with guidance on adjusting the date range.
* **Operational Feedback:**

  * Success states for exporting, errors for invalid dates (e.g., start date after end date), and loading indicators during queries.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](svg/us325-system-sequence-diagram.png)

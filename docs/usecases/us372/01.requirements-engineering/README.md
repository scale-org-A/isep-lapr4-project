
# US372 – Check Scheduled Shows for a Customer

## 1. Requirements Engineering

### 1.1. User Story Description

As a Customer, I want to list my scheduled shows so I can view upcoming events I have booked.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> The system must display a chronological list of shows booked by the logged-in customer.
> Each entry includes show date, location, number of tickets, and status (confirmed/canceled).

**From Client Clarifications:**

* **Question:** Can I sort or filter the list by date or status?
  **Answer:** Yes—allow ascending/descending sort by date and filtering by status.
* **Question:** Is there a “Download Ticket” link?
  **Answer:** Yes—confirmed shows should display a “Download PDF Ticket” action.

### 1.3. Acceptance Criteria

* **AC1:** Customer must be authenticated.
* **AC2:** System fetches all shows booked by the customer.
* **AC3:** Display a table with columns: Date, Location, Tickets, Status, Actions.
* **AC4:** Enable sorting by date and filtering by status.
* **AC5:** Provide “Download Ticket” action for confirmed shows (and “Cancel” if allowed).

### 1.4. Dependencies

* **US370 (User Authentication)**
* **US365 (Book Show Tickets)**
* **Ticket Generation Service**

### 1.5. Input and Output Data

**Input Data:**

* **Typed Data:** None (uses logged-in context)
* **Selected Data:** Status filter, sort order (optional)

**Output Data:**

* **Show List:** Table as described in AC3.
* **Actions:** Download PDF ticket, cancel request if applicable.
* **Empty State Message:** “You have no scheduled shows. Browse available events to book.”

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram – Success Scenario](svg/us372-system-sequence-diagram.png)

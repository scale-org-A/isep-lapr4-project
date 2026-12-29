# US370 - Analyse a Show Proposal

## 1. Requirements Engineering

### 1.1. User Story Description

As a Customer Representative, I want to have access to a show proposal of mine in the App. I received
a link/code to download the file.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> **The Customer Representative can see the details of a show request as well as the respective file**

**From the client clarifications:**

> **Question:**
>
> **Answer:**

### 1.3. Acceptance Criteria

* **AC1:** A link/code to download the file is provided to the Customer Representative.
* **AC2:** The Customer Representative can view the details of the show proposal, including the associated show request and any figures or drones included in the proposal.

### 1.4. Found out Dependencies

* There is a dependency on **US310 (Register show proposal)** - A show proposal must exist before it can be analyzed.

### 1.5 Input and Output Data

**Input Data:**

**Selected Data:**
* Show proposal ID

**Output Data:**
* **Show Proposal Details:**
    - Display of the show proposal with basic information: proposal ID, associated show request, customer details, creation date, and assigned template.
    - List of drones included in the proposal.
    - Figures included in the proposal.

* **Confirmation of Creation:**
    - A message confirming that the show proposal has been successfully marked as accepted.

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors, such as an invalid proposal ID or a proposal that does not exist.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us370-system-sequence-diagram.png)
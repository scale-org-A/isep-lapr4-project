# US230 - Register a Show request

## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator, I want to register a show request.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> A customer contacts a Shodrone’s CRM Collaborator to submit a request for a show.
The CRM Collaborator creates the show request into the system. If it is a new customer, it must be created in the system first.

> A show request includes the customer, place, time, number of drones requested (tentative) and duration.
It also should include the show’s description, i.e. a document with the sequence of figures from the Shodrone’s catalogue
and/or request of new figures, as well as customer’s exclusivity requirements.

**From the client clarifications:**

> **Question:**
>
> **Answer:**



### 1.3. Acceptance Criteria

* **AC1:** The system must allow the CRM Collaborator to register a show request.
* **AC2:** A show request must contain place, time, number of drones requested (tentative), and duration of the show, as well as a description of the show.

### 1.4. Found out Dependencies

* There are dependencies on "US210 - Authentication and Authorization" because there must be users in the system to execute the task and
"US220 - Register customer" because a customer must exist in the system before a show request can be registered.

### 1.5 Input and Output Data

**Input Data:**

* **Customer**
* **Place**
* **Time**
* **Number of drones requested (tentative)**
* **Duration of the show**
* **Description of the show**
 

**Output Data:**
* **(in)successful message**


### 1.6. System Sequence Diagram (SSD)

![us224-system-sequence-diagram.svg](svg/us224-system-sequence-diagram.svg)
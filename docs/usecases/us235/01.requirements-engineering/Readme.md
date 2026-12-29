# US235 - List Show Requests of a Client

## 1. Requirements Engineering

### 1.1. User Story Description

As CRM Manager or CRM Collaborator, I want to list all show requests of a client.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> "The show request status information should be provided. A show request includes the customer, place, time, number of drones requested (tentative) and duration. It also should include the show's description, i.e. a document with the sequence of figures from the Shodrone's catalogue and/or request of new figures, as well as customer's exclusivity requirements. A customer contacts a Shodrone's CRM Collaborator to submit a request for a show. The CRM Collaborator creates the show request into the system. If it is a new customer, it must be created in the system first."
 

**From the client clarifications:**

> **Question:** What are the possible status values for a show request?
>
> **Answer:** 

> **Question:** Should the listing include all show requests or only active ones?
>
> **Answer:** 


### 1.3. Acceptance Criteria
* **AC1: Only CRM Managers and CRM Collaborators can access this functionality**
* **AC2: The system must display all show requests associated with the selected client**

### 1.4. Found out Dependencies

* There is a dependency on "US220 Register customer" because a customer must exist in the system before show requests can be listed

* There is a dependency on "US230 Register Show request" because there must be show requests registered in the system to be listed


### 1.5 Input and Output Data

**Input Data:**
  - **Typed Data:**
    - N/A
  - **Selected Data:**
    - Client/Customer to view show requests for

**Output Data:**
* **List of show requests containing:**
    - Request ID
    - Date requested 
    - Place 
    - Time 
    - Number of drones requested 
    - Duration 
    - Status 
    - Description (optional in listing)

* **Warnings or Errors (if applicable):**
- If no client is selected
- If the selected client has no show requests


* **Operational Feedback:**
- Confirmation that the listing has been successfully retrieved
- Number of show requests displayed

 
### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](svg/us235-system-sequence-diagram.svg)


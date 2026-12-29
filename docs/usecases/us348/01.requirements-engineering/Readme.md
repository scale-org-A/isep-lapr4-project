# US348 - Show Generation 

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want the system to generate the show high-level descripƟon from its set of figures,
so that I can later generate the actual code for each drone. 

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> • Shodrone uses a **DSL (Domain-Specific Language) to describe each figure**. The DSL code is produced in an external specialised tool and **imported into the system**.
>
> • After import, the **system must generate the actual code for every drone** that participates in the show, through a **specific generation module / plugin** to avoid vendor lock-in.
>
> • A *show* is a **composition of multiple figures**. The generation process shall therefore combine the set of validated figure DSLs into a **single high-level show description** that can later be transformed into per-drone programs.
>
> • Shodrone aims to support **very large air shows (hundreds of drones)**. The generation mechanism must therefore be **scalable** so that large numbers of drone programs can be produced efficiently.
>
> • The system must allow subsequent **validation and simulation of the complete show**, coordinating each figure’s start and completion with a central orchestrator/maestro server.

**From the client clarifications:**

> **Question:** 
>
> **Answer:** 

### 1.3. Acceptance Criteria

* **AC1:** The given DSLs are valid. 

### 1.4. Found out Dependencies

* There is a dependency with "US341 - Validate figure description", given that, to perform the generation, all the DSLs must be validated first.


### 1.5 Input and Output Data

**Input Data:**
- **Typed Data:**
   - DSLs for the show 

**Output Data:**
* **Confirmation of Operation:**
  - Success message confirming the drone program was validated 

* **Warnings or Errors (if applicable):**
  - If the drone program given is incorrect 

* **Operational Feedback:**
  - Message of success indicating the show DSL has been generated

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us348-system-sequence-diagram.png)

# US312 – Add Figures to a Proposal

## 1. Requirements Engineering

### 1.1. User Story Description

**As a CRM Collaborator**,
I want to add one of the available figures to a show proposal
so that the proposal accurately reflects each drone‐type mapping and sequence of figures.

> **Any active figure can be added to the show proposal.**
> A figure may appear more than once in a show, but never in two consecutive positions.
> For each figure, it must be possible to establish the relation between each drone type in the figure and the drone models in the show.

---

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> **As CRM Collaborator, I want to add one of the available figures to a show proposal,**
> **any active figure can be added to the show proposal.** A figure may have more than one occurrence in a show, but never in two consecutive positions.
> **For each figure, it must be established the relation between each drone type in the figure and the drone models in the show.**

**From the Client Clarifications:**

> **Q:** Must the UI prevent adding the same figure twice in a row?
> **A:** Yes. The system should validate and refuse any attempt to insert a figure immediately adjacent to an identical one.

> **Q:** Should the CRM Collaborator choose both the figure and its position in one single flow?
> **A:** Yes. The UI flow is:
>
> 1. Select the show proposal
> 2. Select the figure
> 3. Map each drone type in the figure to a drone model and quantity
> 4. Choose the insertion position
> 5. Confirm and persist

---

### 1.3. Acceptance Criteria

1. **AC1:** The UI must list all active figures for selection.
2. **AC2:** The UI must prevent selection if no figures are active (show an error).
3. **AC3:** After figure selection, the system must prompt the CRM Collaborator to map each drone type in that figure to one of the drone models in the chosen proposal, specifying a quantity (0 ≤ qty ≤ model capacity).
4. **AC4:** The system must validate that:

   * Every drone model in the proposal is mapped at least once across all types.
   * No model is over‐allocated (sum of requested quantities ≤ model capacity).
5. **AC5:** The UI must allow the CRM Collaborator to specify the insertion index (1…n+1) in the current sequence of figures.
6. **AC6:** The backend must enforce authorization: only roles **CRM\_COLLABORATOR** or **POWER\_USER** may perform this operation.
7. **AC7:** The addition must occur within a transaction: either fully succeed (persist new sequence) or fully roll back on failure.
8. **AC8:** On success, the UI must display the updated sequence, marking the newly added figure’s position.
9. **AC9:** Attempting to insert the same figure in two consecutive positions must be rejected with a clear error.

---

### 1.4. Dependencies

* **US310 (Create Show Proposal):** A proposal must already exist.
* **US311 (Add Drones to a Proposal):** The proposal must have its drone models defined and capacities set.
* **Authorization Module:** Roles **CRM\_COLLABORATOR** / **POWER\_USER** must be available in the system.

---

### 1.5. Input and Output Data

**Input Data:**

* **Selected Data:**

  * Proposal ID
  * Figure ID
  * Mapping: Map\<String type, Integer qty>
  * Mapping: Map\<String type, DroneModel>
  * Insertion position (int)

**Output Data:**

* **On Success:**

  * Confirmation message: “Figure added successfully.”
  * Updated figure sequence (with NEW marker at insertion).

* **On Failure:**

  * Error messages for:

    * No active figures
    * Invalid mapping (missing or over-allocation)
    * Invalid position
    * Authorization failure
    * Consecutive‐duplicate figure insertion

---

### 1.6. System Sequence Diagram (SSD)


---

> **Notes:**
>
> * The diagram shows mapping‐construction, authorization, transaction management, and the loop that creates `FigureSP` entries.
> * Error branches (e.g. invalid mapping, duplicate positions) are omitted for clarity but must be implemented.

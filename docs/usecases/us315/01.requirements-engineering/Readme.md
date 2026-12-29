# US315 - Add Video of Simulation to the Proposal

## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator, I want to add a video of the simulated show so the customer can have a preview of the show.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> **As CRM Collaborator, I want to add a video of the simulated show so the customer can have a preview of the show.**

> **The proposal to be sent is a properly formatted document with the show details and a link to the video of the simulation.**

> **Any active figure can be added to the show proposal. A figure may have more than one occurrence in a show, but never in two consecutive positions.**

> **For each figure, it must be established the relation between each drone type in the figure and the drone models in the show.**

**From the client clarifications:**

> **Question:** What format should the video be in and are there any size limitations?
>
> **Answer:** The video should be in a standard web-compatible format (MP4, WebM) with a reasonable file size (under 100MB) to ensure it can be easily viewed by customers.

> **Question:** Can multiple videos be added to a single proposal?
>
> **Answer:** No, each proposal should have only one video that represents the complete simulated show.

### 1.3. Acceptance Criteria

* **AC1:** The system must allow a CRM Collaborator to upload a video file of the simulated show.
* **AC2:** The video must be associated with an existing show proposal.
* **AC3:** The video must be in a web-compatible format (MP4, WebM).
* **AC4:** The video file size should not exceed 100MB.
* **AC5:** The system must generate a unique, secure link to the video that can be included in the proposal document.
* **AC6:** The uploaded video must be stored securely and be accessible only to authorized users.

### 1.4. Found out Dependencies

* There is a dependency on **US310 (Create Show Proposal)** - A show proposal must exist before a video can be added to it.
* There is a dependency on **US311 (Add drones to a proposal)** and **US312 (Add figures to a proposal)** - The show must have drones and figures defined before a simulation video can be created.
* There is a dependency on the show simulation system that generates the video of the simulated show.

### 1.5 Input and Output Data

**Input Data:**

**Typed Data:**
* Video description/notes (optional)

**Selected Data:**
* Show proposal ID (from existing proposals)
* Video file to upload (from local storage)

**Output Data:**

* **Confirmation of Upload:**
  - A message confirming that the video has been successfully uploaded and associated with the show proposal.

* **Video Preview:**
  - A preview of the uploaded video with playback controls.

* **Video Link:**
  - A secure link to the video that can be shared with the customer.

* **Warnings or Errors (if applicable):**
  - Notifications of any upload errors, such as invalid file format, file size exceeding the limit, or issues with the selected proposal.

* **Operational Feedback:**
  - Clear indication of whether the video upload was successful or not. If unsuccessful, detailed feedback will be provided, highlighting the nature of the issue, such as format incompatibility or size limitations, and instructions for rectifying the problem.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](svg/us315-system-sequence-diagram.png)

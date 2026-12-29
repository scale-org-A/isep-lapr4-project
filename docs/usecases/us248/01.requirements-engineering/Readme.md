# US248 - Inactivate/Activate a figure category


## 1. Requirements Engineering

### 1.1. User Story Description

As a Show Designer, I want to inactivate/activate an existing figure category in the figure category
catalogue

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> Shodrone is a leading provider of large drone shows. A show is a sequence of figures, and a figure is a composition of a large set of drones, each one running a specific routine. In a static figure, the drones maintain their position in the air, while in a dynamic one they move in the air performing a routine
with a fix duration.
> Each figure has a category


**From the client clarifications:**


### 1.3. Acceptance Criteria

* **AC1:** The Figure Category to be activated/inactivated should exist in the system

### 1.4. Found out Dependencies

*  US245 (Add figure category) - the category should exist before being able to be activated/inactivated
### 1.5 Input and Output Data

**Input Data:**
* Figure Category name

**Output Data:**
* In(sucessfull) message
### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us248-system-sequence-diagram.svg)


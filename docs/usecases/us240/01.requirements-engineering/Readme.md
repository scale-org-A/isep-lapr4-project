# US240 - Drone model creation

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to create a drone model in the system.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> To generate the drones’ code for simulating a figure, one has to supply the actual drone model for each drone type 
in the figure. The same model can be supplied for all drone types, i.e. use a single drone model in the simulation.
One must not forget that, currently, all figures in a show use the same drone set. No drone can be left out.
The mapping of the drone types in the figure to drone models used in the simulation is always a surjective function.
Nevertheless, not all drone models have the same capabilities and an error will be generated if an unsupported feature 
is used when generating a drone’s code.

> A drone model includes its behaviour under wind as a tolerance of the drone’s position (x, y, z) as a function of the 
wind speed (x, y, z). In a first crude approach, this can be done in steps. Here is an example in a given direction (wind in m/s):
> - wind <= 5 -> 0,20
> - 5 < wind <= 7 -> 0.3 m,21
> - 7 < wind <= 10 -> 0.5 m,22
> - 10 < wind <= 15, 0.8 m,23
> - 15 < wind – not safe to fly.

**From the client clarifications:**

> **Question:** 
>
> **Answer:** 



### 1.3. Acceptance Criteria

* **AC1:** A drone model includes its behaviour under wind as a tolerance of the drone’s position (x, y, z) as a function of the wind speed (x, y, z).

### 1.4. Found out Dependencies

* There is a dependency on "US210 Authentication and Authorization" because only authenticated drone techs can create a drone model.

### 1.5 Input and Output Data

**Input Data:**
  - **Typed Data:**
    - Drone model name
    - Wind tolerance values (as a function of wind speed)

**Output Data:**
* **Confirmation of Operation:**
  - Success message

* **Warnings or Errors (if applicable):**
  - If wind tolerance math is invalid

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us240-system-sequence-diagram.png)


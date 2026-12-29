# US242 - Remove drone from inventory


## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to remove a specific drone from the inventory. 



### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> Shodrone may use dozens to hundreds of drones in a single show. Each figure has a script for each drone involved, i.e. a program routine run by the drone to implement that figure. 
> To be tested and run, the actual code for each drone must be generated from the high-level description (given the drone’s model and its role in the show).
> Each element of a figure, i.e., a geometric figure or a 3D bitmap, is implemented using a drone type. To generate the drones’ code for simulating a figure, one has to supply the actual drone model for each drone type in the figure. The same model can be supplied for all drone types, i.e., use a single drone model in the simulation. One must not forget that, currently, all figures in a show use the same drone set. No drone can be left out. The mapping of the drone types in the figure to drone models used in the simulation is always a surjective function.
Nevertheless, not all drone models have the same capabilities and an error will be generated if an unsupported feature is used when generating a drone’s code.
> Simulation of the code of the figure means simulating the operation of all drones involved and checking if there are no collisions. A collision is when two drones are in the same place at the same time. If you create a 3D matrix (e.g., 1 cell = 1 cubic meter) and use time-based simulation, it is possible to verify approximately that no collisions will occur.
The simulation involves the coordination with a central orchestrator/maestro server, that gives the order to initiate a figure and receives feedback from each drone regarding the completion of a figure.
> Shodrone thinks big and aims to become a leader in the drone air show business. One important requirement is to support large, very large air shows. Hundreds of drones flying simultaneously. The simulation of a large number of drones may not be possible using just one machine. The system should be scalable, so that the simulation can be parallelized. A possibility is to divide the air space of the show in several subareas and use a server for each subarea. The possibility of a drone moving from a subarea to another must be addressed.
A show/figure must be tested in a 3D space, a rectangle prismatic volume divided in cubic volumes. The dimensions of the volume must be the same for the whole show, as well as the size of the elemental volume.
In a simulation, the code of all drones involved is run “in parallel” to verify that there are no collisions. An orchestrator is used to synchronize all drones. To ensure safety, two drones cannot be in the same elemental volume at the same time. If this happens during a simulation, it must be halted and the collision reported so that the show/figure is redesigned.
 

**From the client clarifications:**



### 1.3. Acceptance Criteria

* **AC1:** The reason for removal and the
  date must be stored.


### 1.4. Found out Dependencies

* There is a dependency with "US240 - Drone model creation", given that, to remove a drone into the inventory, the drone model needs to exist. 

### 1.5 Input and Output Data

**Input Data:**
* **Typed Data:**
  - Reason for removal 
* **Selected Data:**
  - ID of the drone 

**Output Data:**
* **Confirmation of Operation:**
    - A message confirming that the operation has been completed successfully

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors

* **Operational Feedback:**
    - A message containing the ID of the removed drone 

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us242-system-sequence-diagram.png)


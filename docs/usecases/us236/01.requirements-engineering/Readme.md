# US236 - Edit show requests

## 1. Requirements Engineering

### 1.1. User Story Description

As CRM Collaborator, I want to edit a show requests of a client. 


### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> Shodrone may use dozens to hundreds of drones in a single show. Each figure has a script for each drone involved, i.e. a program routine run by the drone to implement that figure.
To avoid vendor lock-in, Shodrone wants to use a DSL (Domain Specific Language) to describe the figures. The DSL code is not generated in the system, but in an outside specialized tool. The code is then imported into the system and the generation of each drone’s actual code is done using a specific module/plugin.
Finally, there is also the need to test/validate figures and complete shows:
Simulation of the code of the figure, which means simulating the operation of all drones involved and checking if there are no collisions. A collision is when two drones are in the same place at the same time. If you create a 3D matrix (e.g., 1 cell = 1 cubic meter) and use time-based simulation, it is possible to verify approximately that no collisions will occur.
Finally, there is also the need to test a full show, which is a composition of multiple figures. In this one, the simulation involves the coordination with a central orchestrator/maestro server, that gives the order to initiate a figure and receives feedback from each drone regarding the completion of a figure.
Shodrone thinks big and aims to become a leader in the drone air show business. One important requirement is to support large, very large air shows. Hundreds of drones flying simultaneously. Thus, the simulation of a large number of drones may not be possible using just one machine. The system should be scalable, so that the simulation can be parallelized. A possibility is to divide the air space of the show in several subareas and use a server for each subarea. The possibility of a drone moving from a subarea to another must be addressed.
Each element of a figure, i.e. a geometric figure or a 3D bitmap, is implemented using a drone type. Please note that the same drone type may be used by more than one element. To generate the drones’ code for simulating a figure, one has to supply the actual drone model for each drone type in the figure. The same model can be supplied for all drone types, i.e. use a single drone model in the simulation. One must not forget that, currently, all figures in a show use the same drone set. No drone can be left out. The mapping of the drone types in the figure to drone models used in the simulation is always a surjective function.
Nevertheless, not all drone models have the same capabilities and an error will be generated if an unsupported feature is used when generating a drone’s code.
Shodrone has a strong commitment to quality and safety, thus all figures and shows must be simulated and tested by the Tech department before being deployed. In order to test a show or a figure, a drone technician has to generate actual code of the show/figure from the DSL code and deploy it on a testing environment. The actual drone programming language may be drone brand/type specific.
A show/figure must be tested in a 3D space, a rectangle prismatic volume divided in cubic volumes. The dimensions of the volume must be the same for the whole show, as well as the size of the elemental volume.
In a simulation, the code of all drones involved is run “in parallel” to verify that there are no collisions. An orchestrator is used to synchronize all drones. To ensure safety, two drones cannot be in the same elemental volume at the same time. If this happens during a simulation, it must be halted and the collision reported so that the show/figure is redesigned.

**From the client clarifications:**

> **Question:** Como é que os show requests
são identificados no sistema, ou seja, quando
se pesquisa por um show request por exemplo, pesquisa-se
pelo cliente ou outra coisa?
> 
> **Answer:** Seria interessante conseguir pesquisar por cliente e/ou intervalo de datas e/ou CRM Colaborator. 
> Ou seja, qualquer combinação dos três.
> 
> **Question:** Na seção 3.1.4 "Show Request" do enunciado, 
> é mencionado que um pedido de espetáculo inclui um "Time" ("A show request includes the customer, place, Time..."). 
> Gostaria de esclarecer se este "Time" refere-se apenas a um horário específico ou se inclui também uma data.
> 
> **Answer:** É de esperar que o cliente indique ao CRM Collaborator uma data e uma hora/instante para o show.
> 
> **Question:** É referido que um show request tem um número pedido de drones (tentativa). 
> Este número é o número total de drones ou é necessário perceber número total por tipo/modelo de drone pedido?
> 
> **Answer:** Faz sentido que seja o número total.

### 1.3. Acceptance Criteria

* **AC1:** Only show requests without a proposal can be edited.
* **AC2:** The show request must exist.  

### 1.4. Found out Dependencies

* There is a dependency with "US230 - Show Request" given that, in order to edit a show request, that show request needs to exist.
### 1.5 Input and Output Data

**Input Data:**
* **Typed data:**
  - The field requested to change 
  
* **Selected Data:**
  - The ID of the show request to be changed 
  - Field (Date, Place, Duration, Number of drones or Description) to be changed 

**Output Data:**
* **Confirmation of Operation:**
    - A message confirming that the operation has been completed successfully

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors

* **Operational Feedback:**
    - A message containing all the data of the show request that was changed 

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us236-system-sequence-diagram.png)


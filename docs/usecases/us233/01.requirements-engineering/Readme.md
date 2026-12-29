# US233 - Add Figure to the catalogue

## 1. Requirements Engineering

### 1.1. User Story Description

As Show designer I want to add a figure to the public catalogue.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> Figures are classified with a category and a set of keywords. If a figure is custom-made to a customer's request it is not public and can only be used in shows for that customer.

>"Shodrone has a strong commitment to continuous improvement, thus it's creative department is always designing new figures and updating existing ones. The current trend is "the bigger the better", so shows are increasing the number of drones used. But Shodrone also receives specific requests from customers, the most common being to display the logo of the client company in the sky."

>"Shodrone uses a special tool created in-house to design figures and shows and wants it to generate a figure/show description in a high-level DSL. This neutral description should be used in order to avoid vendor lock in and to be scalable, i.e. to allow its use with different number of drones. To be tested and run, the actual code for each drone must be generated from the high-level description (given the drone's model and its role in the show)."

>"In the system, a figure has a code, a description, a version and, if it is an exclusive one, the client, as well as the actual figure DSL code and DSL version. Please note that different versions of the figure can be in use."
 
**From the client clarifications:**




### 1.3. Acceptance Criteria


* **AC1: The Show Designer who created the figure should be stored**
* **AC2: the figure should be public**
* **AC3: A new version of an existing figure can also be created**


### 1.4. Found out Dependencies

* US245 Add figure category: because a figure needs to be associated to a figure category when creating it to the public catalogue


### 1.5 Input and Output Data

**Input Data:**
   
  - **Selected Data:**
    - Figure code
    - Figure Description
    - Figure Keyword(s)
    - Figure Category
    - Figure Version

    

**Output Data:**
* **Confirmation of the operation:**
- Success message confirming that the figure was added to the catalogue

* **Warnings or Errors (if applicable):**
- Error message if the figure code already exists
- Error message if mandatory fields are missing
- Error message if no customer is selected for an exclusive figure

* **Operational Feedback:**
- The figure is added to the catalogue and becomes available for selection in show proposals

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us233-system-sequence-diagram.png)


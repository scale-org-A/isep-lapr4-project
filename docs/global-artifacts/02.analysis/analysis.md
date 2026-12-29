# OO Analysis

The construction process of the domain model is based on the client specifications, particularly focusing on the nouns (for _concepts_) and verbs (for _relations_) present in the specifications.

## Rationale to identify domain conceptual classes
To identify domain conceptual classes, we initiated by making a list of candidate conceptual classes inspired by the list of categories suggested in the book "Applying UML and Patterns: An Introduction to Object-Oriented Analysis and Design and Iterative Development".


### _Conceptual Class Category List_

**Business Transactions**


---

**Transaction Line Items**


---

**Product/Service related to a Transaction or Transaction Line Item**


---

**Transaction Records**


---  

**Roles of People or Organizations**

---

**Places**


---

**Noteworthy Events**

---

**Physical Objects**

---

**Descriptions of Things**

---

**Catalogs**

---

**Containers**

---

**Elements of Containers**

---

**Organizations**

---

**Other External/Collaborating Systems**

---

**Records of finance, work, contracts, legal matters**

---

**Financial Instruments**

---

**Documents mentioned/used to perform some work/**


---


## Rationale to identify associations between conceptual classes

An association is a relationship between instances of objects that indicates a relevant connection and that is worth of remembering, or it is derivable from the List of Common Associations:



**HRM**
- **_HRM_** uses or manages **_Teams_**.
- **_HRM_** uses or manages **_Skills_**.

---
**HRM**, **VFM** and **GSM**

- **_Password_** is related with secure authentication for **_HRM_**, **_VFM_** and **_GSM_**.
- **_Email_** is a description of **_HRM_**, **_VFM_** and **_GSM_**.
---
**Vehicle**

- **_Plate_** is related with a unique identifier of **_Vehicle_**.
---




| Concept (A)       | Association | Concept (B) |
|-------------------|:-----------:|------------:|
| Organization      |  has        |   HRM       |





## Domain Model

**Do NOT forget to identify concept attributes too.**

![Domain Model](png/project-domain-model.svg)




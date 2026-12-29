# US247 – List Figure Categories

## 1. Requirements

**US247** – *As a Show Designer **or** as a CRM Collaborator, I want to list all figure categories in the catalogue. The category status information should be provided.*

**Acceptance Criteria:**
- Both Show Designers and CRM Collaborators can perform this functionality.
- The system must retrieve all figure categories from the repository.
- The system must display each category’s key information (e.g., name, status).

## 2. Analysis

### 2.1 Identifying the Problem
To implement this functionality:
- Provide a UI option to list all figure categories.
- Only Show Designers or CRM Collaborators are allowed to list them.
- The list must include basic category info (e.g., name) plus any relevant status or additional details.

### 2.2 Domain Excerpt
A diagram (e.g., `domain_excerpt_247.svg`) might show how **FigureCategory** has a status or additional fields. This is optional, but if status is stored (e.g., an enum or a separate field in the domain), it should appear here.

### 2.3 Unit Tests – Business Rules Testing
1. **Test 1:** Verify that the listing operation returns all categories.  
2. **Test 2:** Check that only Show Designers or CRM Collaborators can access the operation.  
3. **Test 3:** Validate that the correct status information is included in the result.

## 3. Design

### 3.1 Realization
1. **User Interface**: The user (Show Designer or CRM Collaborator) chooses to list all categories.
2. **Application Logic**:
   - The UI calls a *ListFigureCategoriesController* that checks authorization (Show Designer or CRM Collaborator).
   - It retrieves all categories from the FigureCategoryRepository.
   - Returns a list (or collection) to the UI.
   - The UI displays the list, including the status for each category.

### 3.2 Sequence Diagram

![System Sequence Diagram - Success Scenario](png/us247-system-sequence-diagram.png)

### 3.3 Applied Patterns
- **Application Controller** (ListFigureCategoriesController)
- **Repository** for retrieving categories
- **Authorization** service to validate either Show Designer or CRM Collaborator role
- **UI** to show the list and statuses

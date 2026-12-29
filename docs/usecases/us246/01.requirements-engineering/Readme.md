## 1. Requirements

**US246** – *As a Show Designer, I want to edit an existing figure category in the figure category catalogue.*

**Acceptance Criteria:**
- Only Show Designers are able to execute this functionality.
- The user must be able to update specific fields of the category (e.g., the category’s name).
- If the user attempts to set a new name that already exists (case-insensitive), the operation should be rejected.
- If the category does not exist, the operation should be aborted with an appropriate error message.

## 2. Analysis

### 2.1 Identifying the Problem
To implement this functionality:
- Provide the Show Designer with an interface to select an existing figure category to edit.
- Allow the user to update the relevant fields (e.g., the name).
- Ensure that any changes do not violate uniqueness constraints (name must be unique, ignoring letter case).
- If the new name conflicts with an existing category, reject the update.
- Otherwise, persist the changes.

### 2.2 Domain Excerpt
A diagram (e.g., `domain_excerpt_246.svg`) might show how **FigureCategory** is related to other entities. For example, if *FigureCategory* has additional status fields or auditing fields that can be changed, they should appear here.

### 2.3 Unit Tests – Business Rules Testing
1. **Test 1:** Ensure that the selected category exists (if not, editing fails).  
2. **Test 2:** Ensure that the new category name (if edited) is unique, ignoring case.  
3. **Test 3:** Verify that only a Show Designer can perform this edit.  

## 3. Design

### 3.1 Realization
1. **User Interface**: The Show Designer selects or searches for an existing figure category to edit.
2. **Application Logic**:
   - The UI calls an *EditFigureCategoryController*, passing the category identifier (or found category) and the new field values.
   - The controller first ensures that the user is authorized (Show Designer).
   - The controller retrieves the existing category from the repository. If none is found, it aborts with an error.
   - If the user wants to change the category name, the system checks if another category with that (case-insensitive) name already exists. If so, the operation is refused.
   - Otherwise, the updated data is saved, and the success is reported back to the UI.

### 3.2 Sequence Diagram

![System Sequence Diagram - Success Scenario](png/us246-system-sequence-diagram.png)

### 3.3 Applied Patterns
- **Application Controller** (EditFigureCategoryController)
- **Repository** for retrieving and updating existing categories
- **Authorization** service to validate roles
- **UI** for user input and result display


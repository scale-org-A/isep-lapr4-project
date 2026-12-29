
**US245** – *As a Show Designer, I want to add a figure category to the figure category catalogue.*

**Acceptance Criteria:**
- The category name must be unique (comparison is case insensitive).
- Only users with the **Show Designer** role are able to execute this functionality.

### 2. Analysis

#### 2.1 Identifying the Problem
To implement this functionality it is necessary to:
- Provide the Show Designer with an interface to add a new figure category.
- Allow the user to input the category name.
- The system must verify that the entered name does not already exist (ignoring differences in case).
- If the category name already exists, the operation must be aborted with an error message; otherwise, the new category is created and persisted.

#### 2.2 Domain Excerpt
_(A domain excerpt diagram named “domain_excerpt_245.svg” may be provided here to depict the FigureCategory entity and its value objects.)_

#### 2.3 Unit Tests – Business Rules Testing
- **Test 1:** Ensure that the category name is not null.
- **Test 2:** Ensure that the category name is unique regardless of letter case.
- **Test 3:** Verify that the category is correctly saved in the repository.

### 3. Design

#### 3.1 Realization

1. **User Interface:**  
   The Show Designer accesses the **AddFigureCategoryUI** which prompts for the category name.

2. **Data Flow:**
   - The UI reads the category name.
   - The UI calls the *CreateFigureCategoryController* to process the creation.
   - The controller first checks the authorization (ensuring the user has the *SHOW_DESIGNER* role).
   - Next, it queries the repository to check if a category with the same name (ignoring case) already exists.
   - If the category exists, an error is returned; if not, the controller uses the *FigureCategoryBuilder* to create a new FigureCategory.
   - Finally, the new category is saved via the *FigureCategoryRepository*, and the success (or failure) is returned to the UI.

#### 3.2 Sequence Diagram

![System Sequence Diagram - Success Scenario](png/us245-system-sequence-diagram.png)


#### 3.3 Applied Patterns
- **DTO:** For transferring entity data (if needed).
- **Persistence:** The use of a repository to encapsulate data storage.
- **Application/UseCase Controller:** Centralizes the use-case logic.
- **Controller & Service:** To orchestrate the creation and validation processes.
- **Domain & Value Objects:** Model the FigureCategory and ensure case-insensitive uniqueness.
- **UI:** Provides the console-based interface to interact with the use case.

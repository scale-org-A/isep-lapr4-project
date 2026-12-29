# US212 - Disable/enable users

## 2. Analysis

### 2.1. Domain Model Excerpt

The domain model for this user story is presented below:

![Domain Model](svg/us212-domain-model.png)

### 2.2. Domain Concepts

The main domain concepts for this user story are:

- **SystemUser**: Represents a user in the system
  - Attributes:
    - ID (unique identifier)
    - Name
    - Email (from showdrone.com domain)
    - Password
    - PhoneNumber
    - ActiveStatus
    - CreatedOn
  - Constraints:
    - Email must be from Shodrone's domain
    - Status must be either active or disabled

- **Admin**: Administrator with special privileges
  - Attributes:
    - ID
    - Name
    - Email
    - Password
  - Responsibilities:
    - Can enable/disable other users
    - Cannot be disabled

- **AuditLog**: Record of user status changes
  - Attributes:
    - Action (enable/disable)
    - Timestamp
    - AdminID (who performed the action)
    - UserID (affected user)
    - PreviousStatus
    - NewStatus

### 2.3. Functionality Requirements

The system must implement the following functionality:

1. **User Status Management**
   - Enable disabled users
   - Disable active users
   - Maintain user status in database
   - Prevent disabled users from logging in

2. **Audit Logging**
   - Log all enable/disable actions
   - Record who performed the action
   - Record when the action was performed
   - Record the affected user

3. **Status Validation**
   - Verify current user status
   - Validate status change permissions
   - Ensure admin cannot be disabled


### 2.4. Analysis Classes

The main analysis classes for this user story are:

1. **UserStatusController**
   - Manages user status changes
   - Validates permissions
   - Updates user status

2. **AuditLogger**
   - Records status changes
   - Maintains audit trail
   - Provides logging functionality

3. **AuthenticationValidator**
   - Checks user status during login
   - Prevents disabled users from accessing system

### 2.5. Acceptance Tests

The following acceptance tests should be implemented:

1. **Status Change Tests**
   - Test disabling active user
   - Test enabling disabled user
   - Test preventing admin disable
   - Test status persistence

2. **Authentication Tests**
   - Test disabled user login attempt
   - Test enabled user login
   - Test status check during authentication

3. **Audit Tests**
   - Test audit log creation
   - Test log completeness
   - Test log accuracy





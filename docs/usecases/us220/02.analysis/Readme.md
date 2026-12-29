# US220 - Register Customer

## 2. Analysis

### 2.1. Domain Model Excerpt

The domain model for this user story is presented below:

![Domain Model](svg/us220-domain-model.png)

### 2.2. Domain Concepts

The main domain concepts for this user story are:

- **CRMCollaborator**: Represents a CRM collaborator in the system
  - Attributes:
    - ID (unique identifier)
    - Name
    - Email
    - Password
  - Constraints:
    - Must have valid credentials
    - Must be authenticated to register customers

- **Customer**: Represents a customer in the system
  - Attributes:
    - VATNumber (unique European VAT number)
    - Name
    - Address
    - CustomerStatus
  - Constraints:
    - VAT number must be unique
    - Must have a valid European VAT number
    - Must have a defined status

- **CustomerRepresentative**: Represents a customer's representative
  - Attributes:
    - RepresentativeID
    - Name
    - Email (company email)
    - Password
    - PhoneNumber
    - Position
    - RepresentativeStatus
  - Constraints:
    - Email must be a valid company email
    - Must have a defined status
    - Must be associated with a customer

- **CustomerStatus**: Represents the status of a customer
  - Values:
    - DELETED
    - INFRINGEMENT
    - CREATED
    - REGULAR
    - VIP
  - Constraints:
    - Status must be defined
    - Only CRM Managers can change status

- **RepresentativeStatus**: Represents the status of a customer representative
  - Values:
    - Active
    - Disabled
  - Constraints:
    - Status must be defined
    - Affects representative's system access

### 2.3. Functionality Requirements

The system must implement the following functionality:

1. **Customer Registration**
  - Register new customers with required information
  - Validate customer data (VAT, name, address)
  - Automatically create customer representative
  - Set initial customer status

2. **Data Validation**
  - Validate European VAT number format
  - Ensure VAT number uniqueness
  - Validate company email format
  - Verify all required fields are provided

3. **Status Management**
  - Set initial customer status
  - Track customer status changes
  - Manage representative status

### 2.4. Other Non-Functional Requirements

1. **Security Requirements**
  - Only CRM Collaborators can register customers
  - Sensitive data must be protected
  - Access must be logged
  - Password must be securely stored

2. **Performance Requirements**
  - Registration process should be quick
  - Support for concurrent registrations
  - Efficient data validation

3. **Usability Requirements**
  - Clear registration form
  - Informative error messages
  - Simple status selection
  - Intuitive representative creation

### 2.5. Analysis Classes

The main analysis classes for this user story are:

1. **CustomerRegistrationController**
  - Handles customer registration process
  - Manages data validation
  - Coordinates representative creation

2. **CustomerDataValidator**
  - Validates customer information
  - Checks VAT number format and uniqueness
  - Verifies required fields

3. **CustomerRepresentativeManager**
  - Creates customer representatives
  - Manages representative status
  - Handles representative data

### 2.6. Acceptance Tests

The following acceptance tests should be implemented:

1. **Registration Tests**
  - Test successful customer registration
  - Test VAT number validation
  - Test required field validation
  - Test duplicate VAT number handling

2. **Representative Tests**
  - Test automatic representative creation
  - Test representative data validation
  - Test status management

3. **Status Tests**
  - Test initial status setting
  - Test status constraints
  - Test status display
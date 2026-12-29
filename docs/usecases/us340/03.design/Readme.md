# US340 - DSL Plugin

## 3. Design

### 3.1. Realization of Functionality

The DSL Plugin functionality is realized through a layered architecture that provides plugin deployment, configuration, and validation services. The implementation follows the existing system architecture patterns while introducing new components for DSL validation and user interaction.

![Realization Overview](png/us340-class-diagram.png)

### 3.2. Class Diagram

The following class diagram shows the detailed structure of the DSL Plugin implementation including the UI layer:

![Class Diagram](png/us340-class-diagram.png)

### 3.3. Design Patterns Applied

#### 3.3.1. Factory Pattern Implementation

**Pattern**: Abstract Factory
**Classes**: `GrammarToolFactory`, `ANTLRGrammarToolsFactory`
**Purpose**: Manages plugin lifecycle and provides abstraction for different grammar tool implementations.

```java
public interface GrammarToolFactory {
    ProposalDocumentParser proposalTemplateParserService(String templateType);
    Set<String> getSupportedTemplateTypes();
    DSLValidator getDSLValidator();
}

public class ANTLRGrammarToolsFactory implements GrammarToolFactory {
    private final DSLValidatorParser dslParser;
    
    @Override
    public DSLValidator getDSLValidator() {
        return dslParser;
    }
}
```

#### 3.3.2. Strategy Pattern Implementation

**Pattern**: Strategy
**Classes**: `DSLValidator`, `DSLValidatorParser`
**Purpose**: Provides abstraction for different validation implementations while maintaining consistent interface.

```java
public interface DSLValidator {
    Object validateDSL(String dslContent);
    boolean isValidDSL(String dslContent);
    Map<String, Integer> getCommandCounts(String dslContent);
    List<String> getValidationErrors(String dslContent);
    List<String> getValidationWarnings(String dslContent);
    int getCommandCountForFigure(String dslContent, String figureName);
}
```

#### 3.3.3. Service Layer Pattern

**Pattern**: Service Layer
**Classes**: `ValidateDSLService`
**Purpose**: Encapsulates business logic and provides clean interface for validation operations.

```java
@Slf4j
public class ValidateDSLService {
    private final DSLValidator dslValidator;
    
    public ValidateDSLService() {
        this.dslValidator = GrammarContext.grammarTools().getDSLValidator();
    }
    
    public DSLValidationResult validateDSLContent(String dslContent) {
        // Implementation with error handling and logging
    }
}
```

#### 3.3.4. Use Case Controller Pattern

**Pattern**: Use Case Controller
**Classes**: `ValidateDSLController`
**Purpose**: Handles authorization and orchestrates validation operations.

```java
@UseCaseController
@Slf4j
public class ValidateDSLController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ValidateDSLService service;
    
    public DSLValidationResult validateDSLContent(String dslContent) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        return service.validateDSLContent(dslContent);
    }
}
```

#### 3.3.5. Presentation Layer Pattern

**Pattern**: Console UI with Menu Navigation
**Classes**: `ValidateDSLUI`
**Purpose**: Provides user interface for DSL validation with multiple input modes and rich result display.

```java
public class ValidateDSLUI extends AbstractUI {
    private final ValidateDSLController controller = new ValidateDSLController();
    
    @Override
    protected boolean doShow() {
        // Display DSL validation system header
        // Launch file selection dialog using JFileChooser
        // Process selected file and validate DSL content
        // Display comprehensive validation results
        return validateDSLFromFile();
    }
    
    private boolean validateDSLFromFile() {
        // Create and configure JFileChooser with DSL file filters
        // Handle file selection and validation
        // Fallback to console input if needed
    }
    
    private void displayValidationResults(DetailedValidationResult result) {
        // Format and display validation results with visual indicators
        // Show validation status, messages, command counts, errors, warnings
        // Use emoji icons and formatted output for better UX
    }
}
```

### 3.4. Sequence Diagrams

#### 3.4.1. DSL Validation Sequence

![DSL Validation Sequence](puml/us340-sequence-diagram.puml)

The sequence shows the complete flow for DSL validation including UI interaction:

1. **User Interaction**: User selects validation option in ValidateDSLUI
2. **Input Collection**: UI collects DSL content (text or file)
3. **Authorization Check**: Controller validates user permissions
4. **Service Delegation**: Controller delegates to service layer
5. **Plugin Access**: Service accesses DSLValidator through factory
6. **ANTLR Processing**: Parser processes DSL content using ANTLR
7. **Result Assembly**: Results assembled and returned through layers
8. **UI Display**: ValidateDSLUI formats and displays results

#### 3.4.2. Plugin Deployment Sequence

![Plugin Deployment Sequence](svg/us340-deployment-sequence.svg)

The sequence shows plugin deployment and configuration:

1. **Factory Initialization**: ANTLRGrammarToolsFactory creates DSLValidatorParser
2. **Context Registration**: GrammarContext registers factory
3. **Plugin Activation**: System activates plugin for validation services
4. **Service Integration**: ValidateDSLService integrates with plugin
5. **UI Integration**: ValidateDSLUI integrates with controller for user access

### 3.5. Integration Points

#### 3.5.1. Domain Model Integration

The DSL Plugin integrates with the existing domain model through:

* **DSLCode Value Object**: Represents DSL content within figures
* **Figure Aggregate**: Contains DSL code and validation metadata
* **SystemUser Entity**: Provides role-based authorization context

#### 3.5.2. Infrastructure Integration

The plugin integrates with system infrastructure through:

* **GrammarContext**: Provides factory access and configuration management
* **AuthorizationService**: Enforces role-based security
* **PersistenceContext**: Manages data persistence (future extension)

#### 3.5.3. Presentation Integration

The UI integrates with the system presentation layer through:

* **MainMenu**: Provides access to DSL validation functionality
* **EAPLI Framework**: Consistent UI patterns and components
* **Console Utilities**: Input/output handling and formatting

### 3.6. Technology Stack

#### 3.6.1. Core Technologies

* **ANTLR 4**: Grammar parsing and validation engine
* **Java 17**: Core implementation language
* **Spring Framework**: Dependency injection and configuration
* **SLF4J + Logback**: Logging framework
* **JUnit 5**: Unit testing framework

#### 3.6.2. Architecture Technologies

* **EAPLI Framework**: Use case controllers and domain modeling
* **Jakarta Persistence**: Entity mapping and persistence
* **Lombok**: Code generation and boilerplate reduction

#### 3.6.3. UI Technologies

* **EAPLI Console Framework**: Console-based user interface components
* **Java NIO**: File system access for DSL file validation
* **Swing JFileChooser**: GUI file selection dialog
* **System Console**: Terminal-based user interaction and result display

### 3.7. Design Decisions

#### 3.7.1. Interface-Based Plugin Architecture

**Decision**: Use DSLValidator interface for plugin abstraction
**Rationale**: 
- Enables plugin hot-swapping without system restart
- Provides clean separation between core system and plugins
- Supports multiple plugin implementations simultaneously

#### 3.7.2. Factory Pattern for Plugin Management

**Decision**: Use GrammarToolFactory for plugin lifecycle management
**Rationale**:
- Centralizes plugin configuration and deployment
- Enables dynamic plugin loading and configuration
- Provides consistent access pattern for all grammar tools

#### 3.7.3. Service Layer Integration

**Decision**: Implement ValidateDSLService as intermediary layer
**Rationale**:
- Encapsulates business logic and error handling
- Provides clean interface for controller layer
- Enables consistent validation result handling

#### 3.7.4. Authorization at Controller Level

**Decision**: Implement role-based authorization in controller
**Rationale**:
- Follows existing system security patterns
- Provides centralized authorization control
- Enables comprehensive audit logging

#### 3.7.5. File-Based User Interface with JFileChooser

**Decision**: Implement file-based validation UI using JFileChooser dialog
**Rationale**:
- Provides intuitive file selection experience for users
- Supports standard file system navigation and filtering
- Reduces user errors through visual file selection
- Follows established patterns for file-based operations
- Includes fallback to console input for compatibility

### 3.8. Configuration Management

#### 3.8.1. Plugin Configuration

The plugin configuration is managed through:

* **GrammarContext**: Provides factory access and initialization
* **Application Settings**: Configures factory class names and parameters
* **Runtime Configuration**: Enables dynamic plugin switching

#### 3.8.2. Validation Configuration

Validation behavior is configured through:

* **ANTLR Grammar Files**: Define DSL syntax and semantics
* **Validation Rules**: Configure error and warning thresholds
* **Command Analysis**: Configure figure command counting rules

#### 3.8.3. UI Configuration

User interface behavior is configured through:

* **Menu Options**: Configurable validation modes and options
* **Display Formatting**: Customizable result display templates
* **Input Handling**: Configurable input validation and processing

### 3.9. Error Handling Strategy

#### 3.9.1. Validation Errors

The system handles validation errors through:

* **DSLValidationResult**: Encapsulates validation status and messages
* **Error Classification**: Separates syntax errors, semantic errors, and warnings
* **Detailed Reporting**: Provides line numbers and context information

#### 3.9.2. System Errors

The system handles system errors through:

* **Exception Wrapping**: Converts plugin exceptions to system exceptions
* **Logging Strategy**: Comprehensive logging for debugging and audit
* **Graceful Degradation**: Continues operation with reduced functionality

#### 3.9.3. UI Error Handling

The user interface handles errors through:

* **User-Friendly Messages**: Clear, actionable error messages
* **Input Validation**: Proactive validation of user inputs
* **Recovery Options**: Options to retry or modify invalid inputs

### 3.10. Performance Considerations

#### 3.10.1. Validation Performance

* **Parser Reuse**: DSLValidatorParser instances are reused across requests
* **Caching Strategy**: Validation results can be cached for repeated requests
* **Memory Management**: ANTLR parser state is properly managed

#### 3.10.2. Plugin Performance

* **Lazy Loading**: Plugins are loaded only when needed
* **Resource Management**: Plugin resources are properly cleaned up
* **Concurrent Access**: Thread-safe access to plugin instances

#### 3.10.3. UI Performance

* **Efficient Display**: Optimized result formatting and display
* **Memory Usage**: Efficient handling of large DSL content
* **Response Time**: Quick feedback for user interactions

### 3.11. Testing Strategy

#### 3.11.1. Unit Testing

* **Service Layer Tests**: Test business logic and error handling
* **Controller Tests**: Test authorization and delegation
* **Plugin Tests**: Test ANTLR parsing and validation logic
* **UI Tests**: Test user interaction flows and result display

#### 3.11.2. Integration Testing

* **Factory Integration**: Test plugin deployment and configuration
* **End-to-End Testing**: Test complete validation workflow including UI
* **Security Testing**: Test authorization and audit logging

#### 3.11.3. User Interface Testing

* **File Selection**: Test JFileChooser dialog integration and file filtering
* **Input Validation**: Test various file input scenarios and edge cases
* **Result Display**: Test formatting and display of validation results with visual indicators

### 3.12. Deployment Considerations

#### 3.12.1. Plugin Deployment

* **JAR Packaging**: Plugins packaged as JAR files with dependencies
* **Classloader Management**: Proper isolation of plugin classes
* **Configuration Management**: External configuration for plugin parameters

#### 3.12.2. System Integration

* **Database Schema**: No schema changes required for basic functionality
* **Configuration Files**: Updates to application.properties for factory classes
* **Service Registration**: Automatic service discovery through factory pattern

#### 3.12.3. UI Deployment

* **Menu Integration**: Automatic integration with MainMenu (VALIDATE_DSL_OPTION = 7)
* **JFileChooser Dependencies**: Proper handling of GUI capabilities and fallback mechanisms
* **Cross-Platform**: Consistent file selection behavior across different operating systems
* **File System Access**: Proper handling of file permissions and path validation 
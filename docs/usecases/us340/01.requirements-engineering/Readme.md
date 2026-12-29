# US340 - DSL Plugin

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse the figure high-level description.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> **To avoid vendor lock-in, Shodrone wants to use a DSL (Domain Specific Language) to describe the figures. The DSL code it's not generated in the system, but in an outside specialized tool. The code is then imported into the system and the generation of each drone's actual code is done using a specific module/plugin.**

> **As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse the figure high-level description.**

> **The support for this functionality must follow specific technical requirements provided in LPROG. The ANTLR tool should be used (https://www.antlr.org/).**

**From the client clarifications:**

> **Question:** What are the specific requirements for the DSL plugin architecture?
>
> **Answer:** The plugin should be modular and follow a standard interface that allows for easy replacement or updates. It should be able to parse and validate the DSL code for figures, ensuring it follows the defined grammar rules.

> **Question:** Should the plugin support multiple DSL versions or dialects?
>
> **Answer:** Yes, the plugin architecture should be designed to accommodate different versions of the DSL or even entirely different DSLs through a common interface, allowing for future extensibility.

### 1.3. Acceptance Criteria

* **AC1:** The system must provide a mechanism to deploy and configure DSL plugins through the GrammarToolFactory interface.
* **AC2:** The plugin must be able to parse and analyze figure descriptions written in the specified DSL through the DSLValidator interface.
* **AC3:** The plugin must validate the syntax of the DSL code according to the defined grammar and return detailed validation results.
* **AC4:** The plugin must be able to report syntax errors, semantic errors, and warnings with clear error messages.
* **AC5:** The UI must display detailed validation results including errors, warnings, and command statistics with visual indicators and formatted output.

### 1.4. Found out Dependencies

* There is a dependency on **LPROG technical requirements** - The plugin must follow specific technical requirements provided in LPROG and use the ANTLR tool.
* There is a dependency on **US341 (Validate figure description)** - The plugin will be used to validate the syntax of figure descriptions through the ValidateDSLController.


### 1.5 Input and Output Data

**Input Data:**

**File-Based Input:**
* DSL files selected through JFileChooser dialog (.dsl, .txt extensions)
    * File path validation and accessibility checks
    * DSL content as String extracted from selected files
    * DSLCode objects containing figure descriptions for validation

**Output Data:**

* **File Processing Results:**
  - File selection confirmation with absolute path display
  - File size information in bytes
  - File accessibility validation status
  - Content extraction success/failure status

* **DSL Validation Results:**
  - Boolean validation status (✅ VALID / ❌ INVALID)
  - Comprehensive validation messages with detailed descriptions
  - List of syntax and semantic errors with specific details
  - List of validation warnings with context information
  - Command counts per figure in DSL content (🚁 figureName: X commands)

* **Detailed Analysis Results:**
  - Figure-specific command counts with validation requirements
  - Complete DSLExecutionContext with all parsed information
  - DSL version, drone type, and pause duration extraction
  - Position, velocity, and distance variable analysis
  - Command phase categorization (before, after, pause commands)

* **Error Handling and Feedback:**
  - Graceful file access error handling with clear messages
  - Authorization failure notifications for unauthorized users
  - JFileChooser fallback to console input when GUI fails
  - Comprehensive exception logging for debugging
  - User-friendly error descriptions for validation failures

* **Interactive User Experience:**
  - "Press Enter to continue..." prompts for user pacing
  - Detailed validation summaries with success/failure indicators
  - Clear instructions for file selection and navigation
  - Formatted output with visual separators and professional layout
  - Immediate feedback for all user actions and system responses

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us340-system-sequence-diagram.puml)

### 1.7. Technical Implementation Details

**Architecture Components:**

* **DSLValidator Interface** (`shodrone.base.dsl.application.parser.DSLValidator`)
  - Defines the contract for DSL validation functionality
  - Provides methods for validation, error retrieval, and command analysis

* **DSLValidatorParser Implementation** (`dsl.DSLValidatorParser`)
  - Implements DSLValidator interface using ANTLR-based parsing
  - Integrates with DSLExecutionVisitor for comprehensive analysis

* **ValidateDSLService** (`shodrone.base.dsl.application.service.ValidateDSLService`)
  - Service layer providing DSL validation business logic
  - Handles DSLCode objects and string content validation
  - Integrates with GrammarContext for plugin access

* **ValidateDSLController** (`shodrone.base.dsl.application.controller.ValidateDSLController`)
  - Use case controller with role-based authorization
  - Provides complete API for DSL validation operations
  - Supports detailed validation reporting

* **ValidateDSLUI** (`presentation.dsl.ValidateDSLUI`)
  - Console-based user interface for DSL validation
  - Provides file-based validation using JFileChooser dialog
  - Displays formatted results with visual indicators and comprehensive statistics
  - Integrates with EAPLI framework for consistent UI patterns

* **GrammarToolFactory Integration** (`shodrone.base.infrastructure.persistence.grammar.GrammarToolFactory`)
  - Factory pattern for plugin management
  - Provides access to DSLValidator implementations
  - Enables plugin hot-swapping without system restart

**User Interface Features:**

* **File-Based Input Support:**
  - JFileChooser dialog for DSL file selection
  - Support for .dsl and .txt file extensions
  - File validation (existence, readability, content)
  - Fallback to console input if JFileChooser fails

* **Rich Result Display:**
  - Visual validation status indicators (✅/❌)
  - Comprehensive command count analysis with figure-specific statistics
  - Detailed error and warning lists with clear formatting
  - Summary validation messages and analysis results

* **User Experience:**
  - Intuitive file selection with visual dialog
  - Clear instructions and detailed feedback messages
  - Formatted output with visual separators and emoji icons
  - Press-to-continue interaction patterns

**Security Considerations:**

* Role-based authorization enforced at controller level
* Only DRONE_TECH and POWER_USER roles can access DSL validation
* Comprehensive logging for audit trails
* Secure file access validation

**Error Handling Strategy:**

* Graceful degradation with detailed error messages
* Exception handling with proper logging
* Validation result encapsulation for consistent API responses
* User-friendly error display in console interface

# Supplementary Specification (FURPS+)

## Functionality
- Authentication and authorization for all users and system functionalities

## Usability
- Include a readme.md file with execution instructions improves the usability of the system by providing clear guidance on how to build, deploy, and execute the solution.

## Reliability
- Support for data persistence both in-memory and via relational database
- Ability to initialize default data (Mocks)

## Performance
- Support for simulation of large numbers of drones (potentially hundreds)
- Multithreaded design for efficient simulation processing

## Supportability
- Test-driven development approach
- Technical documentation maintained in Markdown format in the repository
- UML notation and PlantUML for diagrams
- Comprehensive documentation of development process for each user story
- Inclusion of scripts for building and deploying the solution on multiple systems (Linux and Windows)
###### Built and Release Management:
- Source control using GitHub repository (main branch for releases)
- Continuous integration with night builds and metrics publishing

## Others +
### Design Constraints
- Use of Scrum for project management
- Weekly scrum meetings with the LAPR4 PL teacher as Scrum Master
- Use the ANTLR tool for language analysis and validation.

### Implementation Constraints
- Java as the main programming language
- Use of other languages for specific requirements
- ANTLR tool for high-level DSL and drone language analysis/validation
- Multithreaded parent process with child drone processes for simulation
- Communication via shared memory
- Dedicated threads for collision detection and report generation
- Synchronization using semaphores

### Interface Constraints
- Network sockets APIs (custom protocol or standard HTTP)


### Physical Constraints
- Cross-platform deployment (at least Linux and Windows)
- Scripts for building and deploying the solution


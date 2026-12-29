# Project Shodrone

## 1. Description of the Project

The project involves developing a back-office system for "Shodrone," a company specializing in drone light shows. 
It includes client management, handling show requests, a DSL for drone scripting, and large-scale 
show simulations with collision detection, ensuring smooth and scalable drone performances.

## 2. Planning and Technical Documentation

[Planning and Technical Documentation](docs/readme.md)

## 3. How to Build

To build the project, run:

```
./run.sh clean-build   # Linux/macOS
run.bat clean-build    # Windows
```

or directly with Maven:

```
mvn clean install
```

ANTLR grammars will be automatically compiled during the build process. For more information about ANTLR setup in this project, see [ANTLR Setup](docs/antlr-setup.md).

## 4. How to Execute Tests

To run tests:

```
./run.sh test          # Linux/macOS
run.bat test           # Windows
```

To run tests with coverage reports:

```
./run.sh test-coverage  # Linux/macOS
run.bat test-coverage   # Windows
```

Coverage reports will be generated in the `target/site/jacoco/` directory of each module.

## 5. How to Run

To run App1:

```
./run.sh run-app1      # Linux/macOS
run.bat run-app1       # Windows
```

To run App2:

```
./run.sh run-app2      # Linux/macOS
run.bat run-app2       # Windows
```

### 5.1 Running with Docker

Build Docker images:

```
./run.sh docker-build  # Linux/macOS
run.bat docker-build   # Windows
```

Run applications with Docker Compose:

```
./run.sh docker-run    # Linux/macOS
run.bat docker-run     # Windows
```

To run in detached mode, add the `-d` parameter:

```
./run.sh docker-run -d # Linux/macOS
run.bat docker-run -d  # Windows
```

## 6. How to Install/Deploy into Another Machine (or Virtual Machine)

1. Clone the repository
2. Run the build script:
   ```
   ./run.sh clean-build  # Linux/macOS
   run.bat clean-build   # Windows
   ```
3. Run the application(s) as described in section 5.

### 6.1 Docker Deployment

The project can also be deployed using Docker:

1. Clone the repository
2. Build and run with Docker Compose:
   ```
   ./run.sh docker-run  # Linux/macOS
   run.bat docker-run   # Windows
   ```

## 7. How to Generate PlantUML Diagrams

To generate PlantUML diagrams for documentation:

```
./run.sh generate-diagrams  # Linux/macOS
```

Or use the direct script:

```
./generate-plantuml-diagrams.sh  # Linux/macOS
```

## 8. Available Scripts

This project includes several utility scripts to simplify common tasks. Use the main script to see all available commands:

```
./run.sh               # Linux/macOS
run.bat                # Windows
```

Available commands:

- `clean-build` - Clean and build the project
- `run-app1` - Run the ShoDrone App1
- `run-app2` - Run the ShoDrone App2
- `test` - Run all tests
- `test-coverage` - Run tests with coverage report
- `docker-build` - Build Docker images
- `docker-run` - Run applications with Docker Compose
- `generate-grammar [module]` - Generate ANTLR grammar for module
- `generate-diagrams` - Generate PlantUML diagrams

Examples:
```
./run.sh clean-build                     # Linux/macOS
run.bat run-app1                         # Windows
./run.sh generate-grammar shodrone.app1  # Linux/macOS
```



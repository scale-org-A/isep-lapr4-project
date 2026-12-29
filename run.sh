#!/usr/bin/env bash

# ShoDrone Project Utility Script
# Usage: ./run.sh [command]

set -e

SCRIPT_DIR="scripts"
YELLOW='\033[1;33m'
GREEN='\033[0;32m'
NC='\033[0m' # No Color

show_help() {
    echo -e "${YELLOW}ShoDrone Project Utility Script${NC}"
    echo ""
    echo "Usage: $0 [command]"
    echo ""
    echo "Available commands:"
    echo -e "  ${GREEN}clean-build${NC}            - Clean and build the project"
    echo -e "  ${GREEN}run-bootstrap${NC}          - Run the ShoDrone Bootstrap"
    echo -e "  ${GREEN}run-backoffice${NC}         - Run the ShoDrone BackOffice"
    echo -e "  ${GREEN}run-backoffice-rest-app${NC} - Run the ShoDrone BackOffice REST API"
    echo -e "  ${GREEN}run-capp${NC}               - Run the ShoDrone CAPP"
    echo -e "  ${GREEN}test${NC}                   - Run all tests"
    echo -e "  ${GREEN}test-coverage${NC}          - Run tests with coverage report"
    echo -e "  ${GREEN}docker-build${NC}           - Build Docker images"
    echo -e "  ${GREEN}docker-run${NC}             - Run applications with Docker Compose"
    echo -e "  ${GREEN}generate-grammar${NC} [mod] - Generate ANTLR grammar for module"
    echo -e "  ${GREEN}generate-diagrams${NC}      - Generate PlantUML diagrams"
    echo ""
    echo "Examples:"
    echo "  $0 clean-build"
    echo "  $0 run-backoffice"
    echo "  $0 run-backoffice-rest-app"
    echo "  $0 generate-grammar shodrone.DSL"
}

run_script() {
    CMD=$1
    shift
    
    case $CMD in
        "clean-build")
            $SCRIPT_DIR/clean-build.sh "$@"
            ;;
        "run-bootstrap")
            $SCRIPT_DIR/run-bootstrap.sh "$@"
            ;;
        "run-backoffice")
            $SCRIPT_DIR/run-backoffice.sh "$@"
            ;;
        "run-backoffice-rest-app")
            $SCRIPT_DIR/run-backoffice-rest-app.sh "$@"
            ;;
        "run-capp")
            $SCRIPT_DIR/run-capp.sh "$@"
            ;;
        "test")
            $SCRIPT_DIR/run-tests.sh "$@"
            ;;
        "test-coverage")
            $SCRIPT_DIR/run-tests-with-coverage.sh "$@"
            ;;
        "docker-build")
            $SCRIPT_DIR/docker-build.sh "$@"
            ;;
        "docker-run")
            $SCRIPT_DIR/docker-run.sh "$@"
            ;;
        "generate-grammar")
            $SCRIPT_DIR/generate-grammar.sh "$@"
            ;;
        "generate-diagrams")
            ./generate-plantuml-diagrams.sh "$@"
            ;;
        *)
            echo "Unknown command: $CMD"
            echo ""
            show_help
            exit 1
            ;;
    esac
}

if [ $# -eq 0 ]; then
    show_help
    exit 0
fi

run_script "$@"
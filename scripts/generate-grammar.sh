#!/usr/bin/env bash

# Generate ANTLR grammar files
# Usage: ./scripts/generate-grammar.sh [module-name]

set -e

if [ "$1" == "" ]; then
    echo "Usage: $0 [module-name]"
    echo "Example: $0 shodrone.DSL"
    exit 1
fi

MODULE=$1

echo "=== Generating ANTLR grammar files for $MODULE ==="
mvn -pl $MODULE antlr4:antlr4

echo "=== Grammar files generated successfully ==="
echo "Generated files can be found in $MODULE/target/generated-sources/antlr4/" 
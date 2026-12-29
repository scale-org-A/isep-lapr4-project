@echo off

rem Generate ANTLR grammar files
rem Usage: scripts\generate-grammar.bat [module-name]

if "%1"=="" (
    echo Usage: %0 [module-name]
    echo Example: %0 shodrone.DSL
    exit /b 1
)

set MODULE=%1

echo === Generating ANTLR grammar files for %MODULE% ===
mvn -pl %MODULE% antlr4:antlr4

echo === Grammar files generated successfully ===
echo Generated files can be found in %MODULE%\target\generated-sources\antlr4\ 
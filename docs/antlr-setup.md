# ANTLR Setup in ShoDrone Project

This document describes how ANTLR is set up in the ShoDrone project and how to use it.

## Project Structure

ANTLR grammars are organized in the following way:

- Grammar files (`.g4`) are stored in the `src/main/antlr4` directory of each module that needs them
- The ANTLR Maven plugin is configured to generate Java code from these grammar files
- Generated code will be placed in `target/generated-sources/antlr4`

## How to Create a New Grammar

1. Create a `.g4` file in the `src/main/antlr4` directory of your module
2. Define your grammar using ANTLR syntax
3. Run `mvn compile` to generate Java code from your grammar

Example:
```
# Create a grammar file
touch shodrone.app1/src/main/antlr4/MyGrammar.g4

# Edit the file with your grammar
# ...

# Generate the code
mvn compile
```

## Using Generated ANTLR Code

The ANTLR plugin will generate several classes for each grammar:
- `<GrammarName>Lexer.java`: The lexer that tokenizes input
- `<GrammarName>Parser.java`: The parser that constructs parse trees
- `<GrammarName>Listener.java`: Interface for the parse tree listener pattern
- `<GrammarName>BaseListener.java`: Base implementation of the listener
- `<GrammarName>Visitor.java`: Interface for the visitor pattern (if visitor=true)
- `<GrammarName>BaseVisitor.java`: Base implementation of the visitor

### Basic Usage Example

```java
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

// Create lexer
MyGrammarLexer lexer = new MyGrammarLexer(CharStreams.fromString(inputText));

// Create token stream
CommonTokenStream tokens = new CommonTokenStream(lexer);

// Create parser
MyGrammarParser parser = new MyGrammarParser(tokens);

// Parse at the starting rule
ParseTree tree = parser.startRule();

// Use a visitor
MyCustomVisitor visitor = new MyCustomVisitor();
visitor.visit(tree);

// Or use a listener
ParseTreeWalker walker = new ParseTreeWalker();
MyCustomListener listener = new MyCustomListener();
walker.walk(listener, tree);
```

## Maven Configuration

The ANTLR plugin is configured in each module's `pom.xml`:

```xml
<plugin>
    <groupId>org.antlr</groupId>
    <artifactId>antlr4-maven-plugin</artifactId>
    <version>4.13.1</version>
    <configuration>
        <sourceDirectory>${project.basedir}/src/main/antlr4</sourceDirectory>
        <outputDirectory>${project.build.directory}/generated-sources/antlr4</outputDirectory>
        <visitor>true</visitor>
        <listener>true</listener>
    </configuration>
    <executions>
        <execution>
            <goals>
                <goal>antlr4</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

This configuration ensures that:
- ANTLR looks for grammar files in `src/main/antlr4`
- Generated code is placed in `target/generated-sources/antlr4`
- Both visitor and listener interfaces are generated

## Best Practices

1. Keep grammar files modular and reusable
2. Use listener pattern for simple traversals
3. Use visitor pattern for more complex operations
4. Add good error handling to your grammar
5. Test your grammar with various inputs

## Useful ANTLR Tools

- ANTLR4 Grammar Test Tool: Helps you debug grammars
- ANTLR4 IntelliJ Plugin: Syntax highlighting and testing support
- grun: Command-line tool for testing ANTLR grammars 
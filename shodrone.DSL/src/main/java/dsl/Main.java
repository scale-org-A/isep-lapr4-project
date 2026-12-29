package dsl;

import dsl.core.DSLExecutionVisitor;
import shodrone.base.dsl.domain.DSLExecutionContext;
import shodrone.base.figure.domain.Figure;

import java.util.Map;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Main class to demonstrate DSL processing and command counting functionality
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== DSL Execution Visitor Demo ===\n");
        
        // Create a DSL execution visitor
        DSLExecutionVisitor visitor = new DSLExecutionVisitor();
        
        // Get DSL file path from command line args or use default
        String dslContentPath = args.length > 0 ? args[0] : "/home/defa0lt/sem4pi-2024-2025-sem4pi_2024_2025_g67/shodrone.DSL/src/main/resources/sample_DSL_figure_2.txt";
        System.out.println("Using DSL file: " + dslContentPath);
        
        // Read and process the DSL script
        String dslScript = readDSLFromFile(dslContentPath);
        if (dslScript == null) {
            System.err.println("Failed to read DSL script from file: " + dslContentPath);
            System.err.println("Creating a fallback example instead...\n");
            dslScript = createFallbackDSLScript();
        }
        
        // Process the DSL script
        System.out.println("Processing DSL script...\n");
        DSLExecutionContext context = visitor.processDSLScript(dslScript);
        
        // Display basic information
        displayBasicInfo(context);
        
        // Display command counts
        displayCommandCounts(visitor);
        
        // Display figures
        displayFigures(context);
        
        // Display any errors or warnings
        displayErrorsAndWarnings(context);
        
        // Demonstrate reset functionality
        demonstrateReset(visitor);
    }
    
    private static void displayBasicInfo(DSLExecutionContext context) {
        System.out.println("=== Basic DSL Information ===");
        System.out.println("DSL Version: " + context.getDslVersion());
        System.out.println("Drone Type: " + context.getDroneType());
        System.out.println("Pause Duration: " + context.getPauseDuration() + " ms");
        System.out.println();
    }
    
    private static void displayCommandCounts(DSLExecutionVisitor visitor) {
        System.out.println("=== Command Counts by Figure ===");
        Map<String, Integer> commandCounts = visitor.getCommandCounts();
        
        if (commandCounts.isEmpty()) {
            System.out.println("No commands found.");
        } else {
            for (Map.Entry<String, Integer> entry : commandCounts.entrySet()) {
                String figureName = entry.getKey();
                int count = entry.getValue();
                System.out.println(figureName + ": " + count + " commands (including declaration)");
            }
        }
        System.out.println();
        
        // Show specific figure counts
        System.out.println("=== Specific Figure Command Counts ===");
        System.out.println("aRectangle commands: " + visitor.getCommandCountForFigure("aRectangle"));
        System.out.println("aCircle commands: " + visitor.getCommandCountForFigure("aCircle"));
        System.out.println("nonExistentFigure commands: " + visitor.getCommandCountForFigure("nonExistentFigure"));
        System.out.println();
    }
    
    private static void displayFigures(DSLExecutionContext context) {
        System.out.println("=== Declared Figures ===");
        for (DSLExecutionContext.Figure figure : context.getFigures()) {
            System.out.println("Figure: " + figure.getName() + 
                             " (Type: " + figure.getType() + 
                             ", Position: " + figure.getPositionVar() + 
                             ", Distance1: " + figure.getDistanceVar1() + 
                             ", Distance2: " + figure.getDistanceVar2() + 
                             ", DroneType: " + figure.getDroneType() + ")");
        }
        System.out.println();
        
        System.out.println("=== Declared Positions ===");
        for (Map.Entry<String, DSLExecutionContext.Position> entry : context.getPositions().entrySet()) {
            DSLExecutionContext.Position pos = entry.getValue();
            System.out.println(entry.getKey() + ": (" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + ")");
        }
        System.out.println();
        
        System.out.println("=== Declared Distances ===");
        for (Map.Entry<String, Integer> entry : context.getDistances().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println();
    }
    
    private static void displayErrorsAndWarnings(DSLExecutionContext context) {
        if (!context.getErrors().isEmpty()) {
            System.out.println("=== Errors ===");
            for (String error : context.getErrors()) {
                System.out.println("ERROR: " + error);
            }
            System.out.println();
        }
        
        if (!context.getWarnings().isEmpty()) {
            System.out.println("=== Warnings ===");
            for (String warning : context.getWarnings()) {
                System.out.println("WARNING: " + warning);
            }
            System.out.println();
        }
        
        if (context.getErrors().isEmpty() && context.getWarnings().isEmpty()) {
            System.out.println("=== No Errors or Warnings ===");
            System.out.println("DSL script processed successfully!");
            System.out.println();
        }
    }
    
    private static void demonstrateReset(DSLExecutionVisitor visitor) {
        System.out.println("=== Demonstrating Reset Functionality ===");
        System.out.println("Command counts before reset: " + visitor.getCommandCounts().size() + " figures");
        
        visitor.reset();
        
        System.out.println("Command counts after reset: " + visitor.getCommandCounts().size() + " figures");
        System.out.println("Reset completed successfully!");
        System.out.println();
        
        // Process a simple script to show it works after reset
        String simpleScript = """
            DSL version 2.0.0;
            DroneType droneType B;
            Position testPos = (5, 10, 15);
            Distance testDist = 25;
            Line aLine(testPos, testDist, B);
            aLine.lightsOn(YELLOW);
            """;
        
        DSLExecutionContext newContext = visitor.processDSLScript(simpleScript);
        System.out.println("After reset - new DSL version: " + newContext.getDslVersion());
        System.out.println("After reset - new drone type: " + newContext.getDroneType());
        System.out.println("After reset - aLine command count: " + visitor.getCommandCountForFigure("aLine"));
    }
    
    private static String readDSLFromFile(String filePath) {
        try {
            Path path = Paths.get(filePath);
            if (!Files.exists(path)) {
                System.err.println("File does not exist: " + filePath);
                return null;
            }
            
            String content = Files.readString(path);
            if (content.trim().isEmpty()) {
                System.err.println("File is empty: " + filePath);
                return null;
            }
            
            System.out.println("Successfully read DSL script from: " + filePath);
            return content;
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return null;
        }
    }
    
    private static String createFallbackDSLScript() {
        return """
            DSL version 1.0.0;
            
            DroneType droneType A;
            
            Position aPos = (5, 10, 15);
            Position anotherPos = (10, 20, 30);
            
            Velocity aVelocity = 5.0;
            Velocity rotVelocity = PI/10;
            
            Distance aLenght = 50;
            
            Rectangle aRectangle(anotherPos,aLenght,aLenght,droneType A);
            Line aLine(aPos,aLenght,droneType A);
            
            before
                aRectangle.lightsOn(RED);
                aRectangle.move((0,0,1),30,aVelocity);
                aLine.lightsOn(YELLOW);
                aLine.move((1,0,0),25,aVelocity);
            endbefore
            
            group
                aRectangle.rotate(aPos,anotherPos,2*PI,rotVelocity);
                aLine.rotate(aPos,anotherPos,-PI,rotVelocity);
            endgroup
            
            pause(5000);
            
            aRectangle.lightsOn(GREEN);
            aLine.lightsOn(RED);
            
            after
                aRectangle.move((0,0,-1),30,aVelocity);
                aLine.move((-1,0,0),25,aVelocity);
                aRectangle.lightsOff;
                aLine.lightsOff;
            endafter
            """;
    }
}

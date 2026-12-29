package dsl.core;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

import dsl.gen.DSLBaseVisitor;
import dsl.gen.DSLParser;
import shodrone.base.dsl.domain.DSLExecutionContext;

/**
 * DSL Visitor implementation that processes DSL scripts and builds an execution context.
 * This visitor traverses the parse tree and extracts all relevant information including
 * variables, figures, commands, and validates the DSL structure.
 * 
 * This implementation provides visitor methods that can be called with ANTLR context objects
 * or can process DSL scripts using string parsing as a fallback.
 */
public class DSLExecutionVisitor extends DSLBaseVisitor<Void> {

    private Map<String,Integer> commandCounts;
    private Map<String, List<String>> afterCommands; // Track AFTER section commands per figure

    private static final int COMMANDS_PER_FIGURE_WITH_DECLARATION = 7; // 7 commands per figure with declaration if not need to return false

    private static final String COMMAND_FOR_CIRCLE_OR_CIRCUMFERENCE_AFTER_SECTION = ".move(aPos,aVelocity)";
    private static final String COMMAND_FOR_OTHER_FIGURES_AFTER_SECTION = ".move((%%, %%, %%),%%, aVelocity);";
   

    
    private DSLExecutionContext context;
    
    public DSLExecutionVisitor() {
        this.context = new DSLExecutionContext();
        this.commandCounts = new HashMap<>();
        this.afterCommands = new HashMap<>();
    }
    
    public DSLExecutionContext getContext() {
        return context;
    }
    
    /**
     * Get the command counts for all figures
     */
    public Map<String, Integer> getCommandCounts() {
        return new HashMap<>(commandCounts);
    }
    
    /**
     * Get the command count for a specific figure name
     */
    public int getCommandCountForFigure(String figureName) {
        return commandCounts.getOrDefault(figureName, 0);
    }
    
    /**
     * Reset the context for processing a new DSL script
     */
    public void reset() {
        this.context = new DSLExecutionContext();
        this.commandCounts.clear();
        this.afterCommands.clear();
    }
    
    /**
     * Process the start rule of the DSL grammar
     */
    @Override
    public Void visitStart(DSLParser.StartContext ctx) {
        try {
            // Process all components of the DSL script
            return visitChildren(ctx);
        } catch (Exception e) {
            context.addError("Error processing DSL script: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Process version declaration: DSL version X.Y.Z;
     */
    @Override
    public Void visitVersionDecl(DSLParser.VersionDeclContext ctx) {
        try {
            // Extract version from context
            String version = ctx.VERSION().getText();
            if (version != null) {
                context.setDslVersion(version);
                
                // Validate version format (should be x.y.z)
                if (!version.matches("\\d+\\.\\d+\\.\\d+")) {
                    context.addError("Invalid version format: " + version + ". Expected format: x.y.z");
                }
            } else {
                context.addError("Could not extract version from declaration");
            }
        } catch (Exception e) {
            context.addError("Error processing version declaration: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process drone type declaration: DroneType droneType X;
     */
    @Override
    public Void visitVersionDrone(DSLParser.VersionDroneContext ctx) {
        try {
            String droneType = ctx.droneType().ONE_LETTER().getText();
            if (droneType != null) {
                context.setDroneType(droneType);
                
                // Validate drone type (should be a single uppercase letter)
                if (!droneType.matches("[A-Z]")) {
                    context.addError("Invalid drone type: " + droneType + ". Expected single uppercase letter.");
                }
            } else {
                context.addError("Missing drone type declaration");
            }
        } catch (Exception e) {
            context.addError("Error processing drone type: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process position declaration: Position varName = (x, y, z);
     */
    @Override
    public Void visitPos(DSLParser.PosContext ctx) {
        try {
            String varName = ctx.ID_VARI().getText();
            DSLParser.Expr_posContext exprPos = ctx.expr_pos();
            
            if (varName != null && exprPos != null && exprPos.INT().size() == 3) {
                int x = Integer.parseInt(exprPos.INT(0).getText());
                int y = Integer.parseInt(exprPos.INT(1).getText());
                int z = Integer.parseInt(exprPos.INT(2).getText());
                
                DSLExecutionContext.Position position = new DSLExecutionContext.Position(x, y, z);
                context.addPosition(varName, position);
            } else {
                context.addError("Invalid position declaration");
            }
        } catch (NumberFormatException e) {
            context.addError("Invalid number format in position declaration: " + e.getMessage());
        } catch (Exception e) {
            context.addError("Error processing position: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process velocity declaration: Velocity varName = value;
     */
    @Override
    public Void visitVelocitys(DSLParser.VelocitysContext ctx) {
        try {
            String varName = ctx.ID_VARI_VELOCITYS().getText();
         //   double velocity = extractVelocityFromContext(ctx.valueVelocity());
            
            if (varName != null) {
          //      context.addVelocity(varName, velocity);
            } else {
                context.addError("Missing velocity variable name");
            }
        } catch (Exception e) {
            context.addError("Error processing velocity: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process distance declaration: Distance varName = value;
     */
    @Override
    public Void visitDistanceVariable(DSLParser.DistanceVariableContext ctx) {
        try {
            String varName = ctx.distanceNameVariable().getText();
            int distance = Integer.parseInt(ctx.INT().getText());
            
            if (varName != null) {
                context.addDistance(varName, distance);
                
                // Validate distance is positive
                if (distance <= 0) {
                    context.addWarning("Distance should be positive: " + varName + " = " + distance);
                }
            } else {
                context.addError("Missing distance variable name");
            }
        } catch (NumberFormatException e) {
            context.addError("Invalid distance value: " + e.getMessage());
        } catch (Exception e) {
            context.addError("Error processing distance variable: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process figure declaration: FigureType aFigureType(params);
     */
    @Override
    public Void visitFigureDeclaration(DSLParser.FigureDeclarationContext ctx) {
        try {
            String figureType = ctx.figureName().getText();
            String figureName = "a" + figureType;
            
            // Extract figure parameters from the expression
            DSLParser.FigureExpressionContext figureExpr = ctx.figureExpression();
            String[] params = extractFigureParametersFromExpression(figureExpr);
            
            if (figureType != null && params != null) {
                String positionVar = params.length > 0 ? params[0].trim() : null;
                String distanceVar1 = params.length > 1 ? params[1].trim() : null;
                String distanceVar2 = params.length > 2 && !params[2].trim().matches("[A-Z]") ? params[2].trim() : null;
                String droneType = params.length > 2 ? params[params.length - 1].trim() : null;
                
                // Handle droneType extraction from variable names like "droneTypeA"
                if (droneType != null && droneType.startsWith("droneType") && droneType.length() > 9) {
                    droneType = droneType.substring(9);
                }
                
                DSLExecutionContext.Figure figure = new DSLExecutionContext.Figure(figureType, figureName, positionVar, distanceVar1, distanceVar2, droneType);
                context.addFigure(figure);
                
                // Count the figure declaration as a command
                commandCounts.put(figureName, commandCounts.getOrDefault(figureName, 0) + 1);
            } else {
                context.addError("Invalid figure declaration");
            }
        } catch (Exception e) {
            context.addError("Error processing figure declaration: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process before commands: figure.action(params);
     */
    @Override
    public Void visitCommandBefore(DSLParser.CommandBeforeContext ctx) {
        try {
            String commandText = ctx.getText();
            DSLExecutionContext.Command command = parseCommand(commandText, "before");
            
            if (command != null) {
                context.addBeforeCommand(command);
            }
        } catch (Exception e) {
            context.addError("Error processing before command: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process before pause commands (rotation commands)
     */
    @Override
    public Void visitCommandBeforePauseColors(DSLParser.CommandBeforePauseColorsContext ctx) {
        try {
            String commandText = ctx.getText();
            DSLExecutionContext.Command command = parseCommand(commandText, "beforePause");
            
            if (command != null) {
                context.addBeforePauseCommand(command);
            }
        } catch (Exception e) {
            context.addError("Error processing before pause command: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process pause declaration: pause(duration);
     */
    @Override
    public Void visitPause(DSLParser.PauseContext ctx) {
        try {
            int duration = Integer.parseInt(ctx.INT().getText());
            context.setPauseDuration(duration);
            
            // Validate pause duration
            if (duration <= 0) {
                context.addError("Pause duration must be positive: " + duration);
            } else if (duration > Integer.MAX_VALUE / 1000) { // Reasonable upper limit
                context.addWarning("Very long pause duration: " + duration);
            }
        } catch (NumberFormatException e) {
            context.addError("Invalid pause duration: " + e.getMessage());
        } catch (Exception e) {
            context.addError("Error processing pause: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process after pause commands (light commands)
     */
    @Override
    public Void visitCommandAfterPauseColors(DSLParser.CommandAfterPauseColorsContext ctx) {
        try {
            String commandText = ctx.getText();
            DSLExecutionContext.Command command = parseCommand(commandText, "afterPause");
            
            if (command != null) {
                context.addAfterPauseCommand(command);
            }
        } catch (Exception e) {
            context.addError("Error processing after pause command: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    /**
     * Process after commands: figure.action(params);
     */
    @Override
    public Void visitCommandAfter(DSLParser.CommandAfterContext ctx) {
        try {
            String commandText = ctx.getText();
            DSLExecutionContext.Command command = parseCommand(commandText, "after");
            
            if (command != null) {
                context.addAfterCommand(command);
            }
        } catch (Exception e) {
            context.addError("Error processing after command: " + e.getMessage());
        }
        return visitChildren(ctx);
    }
    
    // Helper methods for extracting information from context objects
    /*
    private double extractVelocityFromContext(DSLParser.ValueVelocityContext ctx) {
        if (ctx.valuePi() != null) {
            // Handle PI/n format
            DSLParser.ValuePiContext piCtx = ctx.valuePi();
            if (piCtx.INT() != null) {
                int divisor = Integer.parseInt(piCtx.INT().getText());
                return Math.PI / divisor;
            }
            return Math.PI;
        } else if (ctx.DOUBLE() != null) {
            return Double.parseDouble(ctx.DOUBLE().getText());
        } else if (ctx.INT() != null) {
            return Double.parseDouble(ctx.INT().getText());
        }
        return 1.0; // Default value
    }
    */
    private String[] extractFigureParametersFromExpression(DSLParser.FigureExpressionContext ctx) {
        if (ctx == null) return new String[0];
        
        // This is a simplified extraction - in a real implementation,
        // you would parse the specific figure expression structure
        String text = ctx.getText();
        if (text.contains("(") && text.contains(")")) {
            String params = text.substring(text.indexOf("(") + 1, text.lastIndexOf(")"));
            return params.split(",");
        }
        return new String[0];
    }
    
    private DSLExecutionContext.Command parseCommand(String commandText, String phase) {
        Map<String, Object> params = new HashMap<>();
        
        // Extract figure name from command (e.g., "aRectangle.lightsOn()" -> "aRectangle")
        String figureName = extractFigureNameFromCommand(commandText);
        if (figureName != null) {
            // Increment command count for this figure
            commandCounts.put(figureName, commandCounts.getOrDefault(figureName, 0) + 1);
            
            // Track AFTER section commands for validation
            if ("after".equals(phase)) {
                afterCommands.computeIfAbsent(figureName, k -> new ArrayList<>()).add(commandText);
            }
        }
        
        if (commandText.contains(".lightsOn(")) {
            String color = extractParameter(commandText, ".lightsOn(", ")");
            params.put("color", color);
            return new DSLExecutionContext.Command("figure", "lightsOn", params);
        } else if (commandText.contains(".lightsOff")) {
            return new DSLExecutionContext.Command("figure", "lightsOff", params);
        } else if (commandText.contains(".move(")) {
            String moveParams = extractParameter(commandText, ".move(", ")");
            params.put("moveParams", moveParams);
            return new DSLExecutionContext.Command("figure", "move", params);
        } else if (commandText.contains(".rotate(")) {
            String rotateParams = extractParameter(commandText, ".rotate(", ")");
            params.put("rotateParams", rotateParams);
            return new DSLExecutionContext.Command("figure", "rotate", params);
        }
        
        return null;
    }
    
    private String extractParameter(String command, String startMarker, String endMarker) {
        int start = command.indexOf(startMarker);
        if (start != -1) {
            start += startMarker.length();
            int end = command.indexOf(endMarker, start);
            if (end != -1) {
                return command.substring(start, end).trim();
            }
        }
        return "";
    }
    
    /**
     * Extract figure name from command text (e.g., "aRectangle.lightsOn()" -> "aRectangle")
     */
    private String extractFigureNameFromCommand(String commandText) {
        if (commandText != null && commandText.contains(".")) {
            int dotIndex = commandText.indexOf(".");
            if (dotIndex > 0) {
                return commandText.substring(0, dotIndex).trim();
            }
        }
        return null;
    }
    
    /**
     * Validates the complete DSL context after parsing
     */
    public void validateContext() {
        // Check if required components are present
        if (context.getDslVersion() == null) {
            context.addError("Missing DSL version declaration");
        }
        
        if (context.getDroneType() == null) {
            context.addError("Missing drone type declaration");
        }
        
        // Validate variable references
        for (DSLExecutionContext.Figure figure : context.getFigures()) {
            if (figure.getPositionVar() != null && !context.getPositions().containsKey(figure.getPositionVar())) {
                context.addError("Undefined position variable: " + figure.getPositionVar());
            }
            
            if (figure.getDistanceVar1() != null && !isValidDistanceReference(figure.getDistanceVar1())) {
                context.addError("Undefined distance variable: " + figure.getDistanceVar1());
            }
            
            if (figure.getDistanceVar2() != null && !isValidDistanceReference(figure.getDistanceVar2())) {
                context.addError("Undefined distance variable: " + figure.getDistanceVar2());
            }
        }
        
        // Check if pause duration is set
        if (context.getPauseDuration() <= 0) {
            context.addWarning("No pause duration specified or invalid duration");
        }
        
        // Validate command counts (must be exactly 7 per figure including declaration)
        validateCommandCounts();
        
        // Validate AFTER section commands based on figure type
        validateAfterSectionCommands();
    }
    
    /**
     * Process a DSL script using string parsing (fallback method)
     * This method provides functionality when ANTLR parsing is not available
     */
    public DSLExecutionContext processDSLScript(String dslScript) {
        reset();
        
        try {
            String[] lines = dslScript.split("\n");
            boolean inBeforeBlock = false;
            boolean inAfterBlock = false;
            boolean inGroupBlock = false;
            
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("//")) {
                    continue; // Skip empty lines and comments
                }
                
                // Handle block structure
                if (line.equals("before")) {
                    inBeforeBlock = true;
                    continue;
                } else if (line.equals("endbefore")) {
                    inBeforeBlock = false;
                    continue;
                } else if (line.equals("after")) {
                    inAfterBlock = true;
                    continue;
                } else if (line.equals("endafter")) {
                    inAfterBlock = false;
                    continue;
                } else if (line.equals("group")) {
                    inGroupBlock = true;
                    continue;
                } else if (line.equals("endgroup")) {
                    inGroupBlock = false;
                    continue;
                }
                
                processLine(line, inBeforeBlock, inAfterBlock, inGroupBlock);
            }
            
            validateContext();
            
        } catch (Exception e) {
            context.addError("Error processing DSL script: " + e.getMessage());
        }
        
        return context;
    }
    
    private void processLine(String line, boolean inBeforeBlock, boolean inAfterBlock, boolean inGroupBlock) {
        try {
            if (line.startsWith("DSL version")) {
                processVersionLine(line);
            } else if (line.startsWith("DroneType")) {
                processDroneTypeLine(line);
            } else if (line.startsWith("Position")) {
                processPositionLine(line);
            } else if (line.startsWith("Velocity")) {
                processVelocityLine(line);
            } else if (line.startsWith("Distance")) {
                processDistanceLine(line);
            } else if (line.startsWith("pause(")) {
                processPauseLine(line);
            } else if (line.contains(".lightsOn(") || line.contains(".lightsOff") || 
                      line.contains(".move(") || line.contains(".rotate(")) {
                // This is a command, not a figure declaration
                processCommandLine(line, inBeforeBlock, inAfterBlock, inGroupBlock);
            } else if ((line.startsWith("Circle") || line.startsWith("Rectangle") || 
                       line.startsWith("Line") || line.startsWith("Circumference")) &&
                       !line.contains(".")) {
                // This is a figure declaration (starts with figure type and has no dot)
                processFigureLine(line);
            }
        } catch (Exception e) {
            context.addError("Error processing line '" + line + "': " + e.getMessage());
        }
    }
    
    private void processVersionLine(String line) {
        String[] parts = line.split("\\s+");
        if (parts.length >= 3) {
            String version = parts[2].replace(";", "");
            context.setDslVersion(version);
            
            if (!version.matches("\\d+\\.\\d+\\.\\d+")) {
                context.addError("Invalid version format: " + version + ". Expected format: x.y.z");
            }
        } else {
            context.addError("Invalid version declaration: " + line);
        }
    }
    
    private void processDroneTypeLine(String line) {
        // Handle multiple formats: "DroneType droneType A;", "DroneType droneTypeA;", and "DroneType A;"
        if (line.contains("droneType")) {
            String[] parts = line.split("\\s+");
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].equals("droneType") && i + 1 < parts.length) {
                    // Format: DroneType droneType A;
                    String droneType = parts[i + 1].replace(";", "").trim();
                    context.setDroneType(droneType);
                    
                    if (!droneType.matches("[A-Z]")) {
                        context.addError("Invalid drone type: " + droneType + ". Expected single uppercase letter.");
                    }
                    return;
                } else if (parts[i].startsWith("droneType") && parts[i].length() > 9) {
                    // Format: DroneType droneTypeA;
                    String droneTypePart = parts[i].replace(";", "");
                    String droneType = droneTypePart.substring(9).trim(); // Extract the letter after "droneType"
                    context.setDroneType(droneType);
                    
                    if (!droneType.matches("[A-Z]")) {
                        context.addError("Invalid drone type: " + droneType + ". Expected single uppercase letter.");
                    }
                    return;
                }
            }
        }
        
        // If no "droneType" pattern is found, check if this is a direct declaration like "DroneType A;"
        // This also handles cases where the line just declares a variable of type DroneType
        String[] parts = line.split("\\s+");
        if (parts.length >= 2 && parts[0].equals("DroneType")) {
            String varName = parts[1].replace(";", "").trim();
            
            // If it's a single uppercase letter, treat it as the drone type directly
            if (varName.matches("[A-Z]")) {
                context.setDroneType(varName);
            } 
            // If it's a variable name like "droneTypeA", extract the letter at the end
            else if (varName.matches(".*[A-Z]$")) {
                String droneType = varName.substring(varName.length() - 1);
                context.setDroneType(droneType);
            }
            // For other cases, we'll handle this as a variable declaration without setting drone type
            // The actual drone type will be inferred from figure declarations
        }
    }
    
    private void processPositionLine(String line) {
        if (line.contains("=") && line.contains("(") && line.contains(")")) {
            String[] parts = line.split("=");
            if (parts.length == 2) {
                String varName = parts[0].replace("Position", "").trim();
                String coords = parts[1].trim().replace(";", "");
                
                if (coords.startsWith("(") && coords.endsWith(")")) {
                    coords = coords.substring(1, coords.length() - 1);
                    String[] coordParts = coords.split(",");
                    
                    if (coordParts.length == 3) {
                        try {
                            int x = Integer.parseInt(coordParts[0].trim());
                            int y = Integer.parseInt(coordParts[1].trim());
                            int z = Integer.parseInt(coordParts[2].trim());
                            
                            DSLExecutionContext.Position position = new DSLExecutionContext.Position(x, y, z);
                            context.addPosition(varName, position);
                        } catch (NumberFormatException e) {
                            context.addError("Invalid coordinates in position declaration: " + line);
                        }
                    } else {
                        context.addError("Position requires 3 coordinates: " + line);
                    }
                }
            }
        }
    }
    
    private void processVelocityLine(String line) {
        if (line.contains("=")) {
            String[] parts = line.split("=");
            if (parts.length == 2) {
                String varName = parts[0].replace("Velocity", "").trim();
                String value = parts[1].trim().replace(";", "");
                
                try {
                    double velocity;
                    if (value.contains("PI/")) {
                        String[] piParts = value.split("/");
                        if (piParts.length == 2) {
                            int divisor = Integer.parseInt(piParts[1]);
                            velocity = Math.PI / divisor;
                        } else {
                            velocity = Double.parseDouble(value);
                        }
                    } else {
                        velocity = Double.parseDouble(value);
                    }
                    
                    context.addVelocity(varName, velocity);
                } catch (NumberFormatException e) {
                    context.addError("Invalid velocity value: " + value);
                }
            }
        }
    }
    
    private void processDistanceLine(String line) {
        if (line.contains("=")) {
            String[] parts = line.split("=");
            if (parts.length == 2) {
                String varName = parts[0].replace("Distance", "").trim();
                String value = parts[1].trim().replace(";", "");
                
                try {
                    int distance = Integer.parseInt(value);
                    context.addDistance(varName, distance);
                    
                    if (distance <= 0) {
                        context.addWarning("Distance should be positive: " + varName + " = " + distance);
                    }
                } catch (NumberFormatException e) {
                    context.addError("Invalid distance value: " + value);
                }
            }
        }
    }
    
    private void processFigureLine(String line) {
        String figureType = null;
        if (line.contains("Circle")) figureType = "Circle";
        else if (line.contains("Rectangle")) figureType = "Rectangle";
        else if (line.contains("Line")) figureType = "Line";
        else if (line.contains("Circumference")) figureType = "Circumference";
        
        if (figureType != null) {
            String figureName = "a" + figureType;
            
            // Count the figure declaration
            commandCounts.put(figureName, commandCounts.getOrDefault(figureName, 0) + 1);
            
            if (line.contains("(") && line.contains(")")) {
                String params = line.substring(line.indexOf("(") + 1, line.lastIndexOf(")"));
                String[] parts = params.split(",");
                
                String positionVar = null;
                String distanceVar1 = null;
                String distanceVar2 = null;
                String droneType = null;
                
                // Parse parameters - handle both "droneType A" and "droneTypeA" formats
                for (int i = 0; i < parts.length; i++) {
                    String part = parts[i].trim();
                    if (i == 0) {
                        positionVar = part;
                    } else if (i == 1) {
                        // Handle distance expressions like "aRadius+1"
                        distanceVar1 = part;
                        // If it contains expressions, validate the base variables
                        validateDistanceExpression(part);
                    } else if (i == 2) {
                        // Could be distance or droneType variable
                        if (part.startsWith("droneType")) {
                            // Format: droneTypeA -> extract "A"
                            if (part.length() > 9) {
                                droneType = part.substring(9).trim();
                            }
                        } else if (part.matches("[A-Z]")) {
                            // Direct drone type (single letter)
                            droneType = part;
                        } else {
                            distanceVar2 = part;
                            // If it contains expressions, validate the base variables
                            validateDistanceExpression(part);
                        }
                    } else if (i == 3) {
                        // Should be droneType part
                        if (part.startsWith("droneType")) {
                            // Format: droneTypeA -> extract "A"
                            if (part.length() > 9) {
                                droneType = part.substring(9).trim();
                            }
                        } else if (part.matches("[A-Z]")) {
                            // Direct drone type (single letter)
                            droneType = part;
                        }
                    }
                }
                
                DSLExecutionContext.Figure figure = new DSLExecutionContext.Figure(figureType, figureName, positionVar, distanceVar1, distanceVar2, droneType);
                context.addFigure(figure);
            }
        }
    }
    
    /**
     * Validates distance expressions like "aRadius+1" by checking if base variables exist
     */
    private void validateDistanceExpression(String expression) {
        if (expression != null && expression.contains("+")) {
            // Extract the base variable name (part before the +)
            String baseVar = expression.split("\\+")[0].trim();
            // Don't validate here - delay until validateContext() where all variables are defined
        } else if (expression != null && expression.contains("-")) {
            // Extract the base variable name (part before the -)
            String baseVar = expression.split("\\-")[0].trim();
            // Don't validate here - delay until validateContext() where all variables are defined
        }
    }
    
    /**
     * Validates if a distance reference is valid, handling both simple variables and expressions
     */
    private boolean isValidDistanceReference(String distanceRef) {
        if (distanceRef == null) {
            return true; // null is valid (optional parameter)
        }
        
        // Check if it's a simple variable reference
        if (context.getDistances().containsKey(distanceRef)) {
            return true;
        }
        
        // Check if it's an expression like "aRadius+1" or "aRadius-1"
        if (distanceRef.contains("+")) {
            String baseVar = distanceRef.split("\\+")[0].trim();
            return context.getDistances().containsKey(baseVar);
        } else if (distanceRef.contains("-")) {
            String baseVar = distanceRef.split("\\-")[0].trim();
            return context.getDistances().containsKey(baseVar);
        }
        
        return false;
    }
    
    private void processPauseLine(String line) {
        if (line.contains("(") && line.contains(")")) {
            String duration = line.substring(line.indexOf("(") + 1, line.lastIndexOf(")"));
            try {
                int pauseDuration = Integer.parseInt(duration);
                context.setPauseDuration(pauseDuration);
                
                if (pauseDuration <= 0) {
                    context.addError("Pause duration must be positive: " + pauseDuration);
                }
            } catch (NumberFormatException e) {
                context.addError("Invalid pause duration: " + duration);
            }
        }
    }
    
    private void processCommandLine(String line, boolean inBeforeBlock, boolean inAfterBlock, boolean inGroupBlock) {
        String phase = "general";
        if (inBeforeBlock) {
            phase = "before";
        } else if (inAfterBlock) {
            phase = "after";
        }
        
        DSLExecutionContext.Command command = parseCommand(line, phase);
        if (command != null) {
            // Add to appropriate command list based on context
            if (inBeforeBlock) {
                context.addBeforeCommand(command);
            } else if (inAfterBlock) {
                context.addAfterCommand(command);
            } else {
                // Default to before commands for standalone commands
                context.addBeforeCommand(command);
            }
        }
    }
    
    /**
     * Validates AFTER section commands based on figure type
     */
    private void validateAfterSectionCommands() {
        for (DSLExecutionContext.Figure figure : context.getFigures()) {
            String figureName = figure.getName();
            String figureType = figure.getType();
            List<String> figureAfterCommands = afterCommands.get(figureName);
            
            if (figureAfterCommands != null) {
                for (String command : figureAfterCommands) {
                    if (command.contains(".move(")) {
                        String expectedPattern;
                        if ("Circle".equals(figureType) || "Circumference".equals(figureType)) {
                            expectedPattern = COMMAND_FOR_CIRCLE_OR_CIRCUMFERENCE_AFTER_SECTION;
                            // Check if command matches pattern: figureName.move(aPos,aVelocity) with optional semicolon
                            if (!command.matches(figureName + "\\.move\\(aPos,aVelocity\\);?")) {
                                context.addError("Invalid AFTER section move command for " + figureType + " '" + figureName + 
                                               "'. Expected: " + figureName + expectedPattern + ", but found: " + command);
                            }
                        } else {
                            // For Rectangle, Line, and other figures
                            expectedPattern = COMMAND_FOR_OTHER_FIGURES_AFTER_SECTION;
                            // Check if command matches pattern: figureName.move((x, y, z),distance, aVelocity); with optional semicolon
                            if (!command.matches(figureName + "\\.move\\(\\([^)]+\\),[^,]+,\\s*aVelocity\\);?")) {
                                context.addError("Invalid AFTER section move command for " + figureType + " '" + figureName + 
                                               "'. Expected pattern: " + figureName + expectedPattern + ", but found: " + command);
                            }
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Validates that each figure has exactly 7 commands (including declaration)
     */
    private void validateCommandCounts() {
        for (DSLExecutionContext.Figure figure : context.getFigures()) {
            String figureName = figure.getName();
            int commandCount = commandCounts.getOrDefault(figureName, 0);
            
            if (commandCount != COMMANDS_PER_FIGURE_WITH_DECLARATION) {
                context.addError("Figure '" + figureName + "' must have exactly " + 
                               COMMANDS_PER_FIGURE_WITH_DECLARATION + " commands (including declaration), but found " + 
                               commandCount + " commands");
            }
        }
    }
}

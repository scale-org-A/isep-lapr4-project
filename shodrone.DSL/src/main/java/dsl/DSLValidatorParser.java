package dsl;

import dsl.core.DSLExecutionVisitor;
import shodrone.base.dsl.application.parser.DSLValidator;
import shodrone.base.dsl.domain.DSLExecutionContext;
import shodrone.base.dsl.domain.DSLValidationResult;

import java.util.Map;
import java.util.List;
import java.util.HashMap;

/**
 * DSLValidatorParser serves as a bridge between the backoffice system and the DSL plugin.
 * It provides a clean API for validating and processing DSL content from strings.
 */
public class DSLValidatorParser implements DSLValidator {
    
    private final DSLExecutionVisitor visitor;
    
    /**
     * Constructor initializes the DSL execution visitor
     */
    public DSLValidatorParser() {
        this.visitor = new DSLExecutionVisitor();
    }
    
    /**
     * Validates and processes DSL content from a string
     * 
     * @param dslContent The DSL script content as a string
     * @return DSLValidationResult containing validation results and execution context
     */
    public DSLValidationResult validateDSL(String dslContent) {
        if (dslContent == null || dslContent.trim().isEmpty()) {
            return new DSLValidationResult(false, "DSL content cannot be null or empty", null, null);
        }
        
        try {
            // Reset visitor state before processing
            visitor.reset();
            
            // Process the DSL content
            DSLExecutionContext context = visitor.processDSLScript(dslContent);
            
            // Get command counts
            Map<String, Integer> commandCounts = visitor.getCommandCounts();
            
            // Determine if validation was successful
            boolean isValid = context.isValid() && context.getErrors().isEmpty();
            
            // Create result summary
            String resultMessage = createResultMessage(context, commandCounts);
            
            return new DSLValidationResult(isValid, resultMessage, context, commandCounts);
            
        } catch (Exception e) {
            return new DSLValidationResult(false, "Error processing DSL: " + e.getMessage(), null, null);
        }
    }
    
    /**
     * Validates DSL content and returns only the command counts for figures
     * 
     * @param dslContent The DSL script content as a string
     * @return Map of figure names to their command counts (including declarations)
     */
    public Map<String, Integer> getCommandCounts(String dslContent) {
        DSLValidationResult result = validateDSL(dslContent);
        return result.getCommandCounts() != null ? result.getCommandCounts() : new HashMap<>();
    }
    
    /**
     * Checks if DSL content is valid
     * 
     * @param dslContent The DSL script content as a string
     * @return true if valid, false otherwise
     */
    public boolean isValidDSL(String dslContent) {
        DSLValidationResult result = validateDSL(dslContent);
        return result.isValid();
    }
    
    /**
     * Gets the command count for a specific figure
     * 
     * @param dslContent The DSL script content as a string
     * @param figureName The name of the figure to get command count for
     * @return The command count for the specified figure, or 0 if not found
     */
    public int getCommandCountForFigure(String dslContent, String figureName) {
        Map<String, Integer> commandCounts = getCommandCounts(dslContent);
        return commandCounts.getOrDefault(figureName, 0);
    }
    
    /**
     * Gets detailed information about all figures declared in the DSL
     * 
     * @param dslContent The DSL script content as a string
     * @return List of Figure objects with their details
     */
    public List<DSLExecutionContext.Figure> getFigures(String dslContent) {
        DSLValidationResult result = validateDSL(dslContent);
        if (result.getContext() != null) {
            return result.getContext().getFigures();
        }
        return List.of();
    }
    
    /**
     * Gets all validation errors from the DSL content
     * 
     * @param dslContent The DSL script content as a string
     * @return List of error messages
     */
    public List<String> getValidationErrors(String dslContent) {
        DSLValidationResult result = validateDSL(dslContent);
        if (result.getContext() != null) {
            return result.getContext().getErrors();
        }
        return List.of();
    }
    
    /**
     * Gets all validation warnings from the DSL content
     * 
     * @param dslContent The DSL script content as a string
     * @return List of warning messages
     */
    public List<String> getValidationWarnings(String dslContent) {
        DSLValidationResult result = validateDSL(dslContent);
        if (result.getContext() != null) {
            return result.getContext().getWarnings();
        }
        return List.of();
    }
    
    /**
     * Creates a summary message of the validation results
     */
    private String createResultMessage(DSLExecutionContext context, Map<String, Integer> commandCounts) {
        StringBuilder message = new StringBuilder();
        
        if (context.isValid() && context.getErrors().isEmpty()) {
            message.append("DSL validation successful. ");
        } else {
            message.append("DSL validation failed. ");
        }
        
        message.append("Found ").append(context.getFigures().size()).append(" figure(s), ");
        message.append(commandCounts.size()).append(" figure(s) with commands. ");
        
        if (!context.getErrors().isEmpty()) {
            message.append("Errors: ").append(context.getErrors().size()).append(". ");
        }
        
        if (!context.getWarnings().isEmpty()) {
            message.append("Warnings: ").append(context.getWarnings().size()).append(". ");
        }
        
        // Add command count summary
        if (!commandCounts.isEmpty()) {
            message.append("Command counts: ");
            commandCounts.forEach((figureName, count) -> 
                message.append(figureName).append("=").append(count).append(" "));
        }
        
        return message.toString().trim();
    }

}

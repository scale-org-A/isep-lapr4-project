package shodrone.base.dsl.domain;



import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Result class that encapsulates DSL validation results
 */
public class DSLValidationResult {
    private final boolean isValid;
    private final String message;
    private final DSLExecutionContext context;
    private final Map<String, Integer> commandCounts;

    public DSLValidationResult(boolean isValid, String message, DSLExecutionContext context, Map<String, Integer> commandCounts) {
        this.isValid = isValid;
        this.message = message;
        this.context = context;
        this.commandCounts = commandCounts;
    }

    public DSLValidationResult(boolean isValid, String message) {
        this.isValid = isValid;
        this.message = message;
        this.context = null;
        this.commandCounts = null;
    }

    public boolean isValid() {
        return isValid;
    }

    public String getMessage() {
        return message;
    }

    public DSLExecutionContext getContext() {
        return context;
    }

    public Map<String, Integer> getCommandCounts() {
        return commandCounts;
    }

    /**
     * Gets the DSL version from the context
     */
    public String getDslVersion() {
        return context != null ? context.getDslVersion() : null;
    }

    /**
     * Gets the drone type from the context
     */
    public String getDroneType() {
        return context != null ? context.getDroneType() : null;
    }

    /**
     * Gets the pause duration from the context
     */
    public int getPauseDuration() {
        return context != null ? context.getPauseDuration() : 0;
    }

    /**
     * Gets all figures from the context
     */
    public List<DSLExecutionContext.Figure> getFigures() {
        return context != null ? context.getFigures() : List.of();
    }

    /**
     * Gets all errors from the context
     */
    public List<String> getErrors() {
        return context != null ? context.getErrors() : List.of();
    }

    /**
     * Gets all warnings from the context
     */
    public List<String> getWarnings() {
        return context != null ? context.getWarnings() : List.of();
    }

    /**
     * Gets all declared positions from the context
     */
    public Map<String, DSLExecutionContext.Position> getPositions() {
        return context != null ? context.getPositions() : new HashMap<>();
    }

    /**
     * Gets all declared distances from the context
     */
    public Map<String, Integer> getDistances() {
        return context != null ? context.getDistances() : new HashMap<>();
    }

    /**
     * Gets all declared velocities from the context
     */
    public Map<String, Double> getVelocities() {
        return context != null ? context.getVelocities() : new HashMap<>();
    }

    @Override
    public String toString() {
        return String.format("DSLValidationResult{isValid=%s, message='%s', figureCount=%d, commandCounts=%s}",
                isValid, message, getFigures().size(), commandCounts);
    }
}
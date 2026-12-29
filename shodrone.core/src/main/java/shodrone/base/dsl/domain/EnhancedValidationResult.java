package shodrone.base.dsl.domain;

import java.util.List;
import java.util.Map;

/**
 * Enhanced validation result containing detailed information from DSLValidatorParser.
 */
public class EnhancedValidationResult {
    private final boolean valid;
    private final String message;
    private final String droneType;
    private final int pauseDuration;
    private final int figureCount;
    private final List<String> errors;
    private final List<String> warnings;
    private final Map<String, Integer> commandCounts;

    public EnhancedValidationResult(boolean valid, String message, String droneType,
                                    int pauseDuration, int figureCount, List<String> errors,
                                    List<String> warnings, Map<String, Integer> commandCounts) {
        this.valid = valid;
        this.message = message;
        this.droneType = droneType;
        this.pauseDuration = pauseDuration;
        this.figureCount = figureCount;
        this.errors = errors != null ? errors : List.of();
        this.warnings = warnings != null ? warnings : List.of();
        this.commandCounts = commandCounts != null ? commandCounts : Map.of();
    }

    public boolean isValid() { return valid; }
    public String getMessage() { return message; }
    public String getDroneType() { return droneType; }
    public int getPauseDuration() { return pauseDuration; }
    public int getFigureCount() { return figureCount; }
    public List<String> getErrors() { return errors; }
    public List<String> getWarnings() { return warnings; }
    public Map<String, Integer> getCommandCounts() { return commandCounts; }

    @Override
    public String toString() {
        return "EnhancedValidationResult{" +
                "valid=" + valid +
                ", message='" + message + '\'' +
                ", droneType='" + droneType + '\'' +
                ", pauseDuration=" + pauseDuration +
                ", figureCount=" + figureCount +
                ", errors=" + errors.size() +
                ", warnings=" + warnings.size() +
                ", commandCounts=" + commandCounts.size() +
                '}';
    }
}
package shodrone.base.dsl.domain;

import java.util.List;
import java.util.Map;

/**
 * Detailed validation result containing comprehensive validation information.
 */
public class DetailedValidationResult {
    private final boolean valid;
    private final String message;
    private final List<String> errors;
    private final List<String> warnings;
    private final Map<String, Integer> commandCounts;

    public DetailedValidationResult(boolean valid, String message, List<String> errors,
                                    List<String> warnings, Map<String, Integer> commandCounts) {
        this.valid = valid;
        this.message = message;
        this.errors = errors;
        this.warnings = warnings;
        this.commandCounts = commandCounts;
    }

    public DetailedValidationResult(boolean valid, String message) {
        this.valid = valid;
        this.message = message;
        this.errors = null;
        this.warnings = null;
        this.commandCounts = null;
    }


    public boolean isValid() {
        return valid;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getErrors() {
        return errors;
    }

    public List<String> getWarnings() {
        return warnings;
    }

    public Map<String, Integer> getCommandCounts() {
        return commandCounts;
    }

    public boolean hasErrors() {
        return errors != null && !errors.isEmpty();
    }

    public boolean hasWarnings() {
        return warnings != null && !warnings.isEmpty();
    }

    @Override
    public String toString() {
        return "DetailedValidationResult{" +
                "valid=" + valid +
                ", message='" + message + '\'' +
                ", errorCount=" + (errors != null ? errors.size() : 0) +
                ", warningCount=" + (warnings != null ? warnings.size() : 0) +
                ", figureCount=" + (commandCounts != null ? commandCounts.size() : 0) +
                '}';
    }
}


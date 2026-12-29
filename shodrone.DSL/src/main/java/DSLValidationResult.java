import java.util.List;
import java.util.ArrayList;

public class DSLValidationResult {
    private boolean valid;
    private List<String> errors;
    private List<String> warnings;
    private List<String> semanticErrors;
    private String summary;

    public DSLValidationResult() {
        this.valid = true;
        this.errors = new ArrayList<>();
        this.warnings = new ArrayList<>();
        this.semanticErrors = new ArrayList<>();
        this.summary = "";
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void addError(String error) {
        this.errors.add(error);
        this.valid = false;
    }

    public List<String> getWarnings() {
        return warnings;
    }

    public void addWarning(String warning) {
        this.warnings.add(warning);
    }

    public List<String> getSemanticErrors() {
        return semanticErrors;
    }

    public void addSemanticError(String error) {
        this.semanticErrors.add(error);
        this.valid = false;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public boolean hasErrors() {
        return !errors.isEmpty() || !semanticErrors.isEmpty();
    }

    public boolean hasWarnings() {
        return !warnings.isEmpty();
    }

    @Override
    public String toString() {
        return "DSLValidationResult{" +
                "valid=" + valid +
                ", errors=" + errors.size() +
                ", warnings=" + warnings.size() +
                ", semanticErrors=" + semanticErrors.size() +
                '}';
    }
} 
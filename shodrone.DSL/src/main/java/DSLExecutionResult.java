import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class DSLExecutionResult {
    private boolean success;
    private List<String> droneCommands;
    private List<String> figureDefinitions;
    private Map<String, Object> variables;
    private List<String> errors;
    private String finalOutput;

    public DSLExecutionResult() {
        this.success = true;
        this.droneCommands = new ArrayList<>();
        this.figureDefinitions = new ArrayList<>();
        this.variables = new HashMap<>();
        this.errors = new ArrayList<>();
        this.finalOutput = "";
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<String> getDroneCommands() {
        return droneCommands;
    }

    public void addDroneCommand(String command) {
        this.droneCommands.add(command);
    }

    public List<String> getFigureDefinitions() {
        return figureDefinitions;
    }

    public void addFigureDefinition(String figure) {
        this.figureDefinitions.add(figure);
    }

    public Map<String, Object> getVariables() {
        return variables;
    }

    public void addVariable(String name, Object value) {
        this.variables.put(name, value);
    }

    public List<String> getErrors() {
        return errors;
    }

    public void addError(String error) {
        this.errors.add(error);
        this.success = false;
    }

    public String getFinalOutput() {
        return finalOutput;
    }

    public void setFinalOutput(String finalOutput) {
        this.finalOutput = finalOutput;
    }

    @Override
    public String toString() {
        return "DSLExecutionResult{" +
                "success=" + success +
                ", droneCommands=" + droneCommands.size() +
                ", figureDefinitions=" + figureDefinitions.size() +
                ", variables=" + variables.size() +
                ", errors=" + errors.size() +
                '}';
    }
} 
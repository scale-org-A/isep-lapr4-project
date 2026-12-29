package shodrone.base.dsl.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Context class that holds the execution state and results during DSL script processing.
 * This includes variables, figures, commands, and execution results.
 */
public class DSLExecutionContext {
    
    // DSL metadata
    private String dslVersion;
    private String droneType;
    
    // Variables
    private Map<String, Position> positions = new HashMap<>();
    private Map<String, Double> velocities = new HashMap<>();
    private Map<String, Integer> distances = new HashMap<>();
    
    // Figures
    private List<Figure> figures = new ArrayList<>();
    
    // Commands
    private List<Command> beforeCommands = new ArrayList<>();
    private List<Command> beforePauseCommands = new ArrayList<>();
    private int pauseDuration;
    private List<Command> afterPauseCommands = new ArrayList<>();
    private List<Command> afterCommands = new ArrayList<>();
    
    // Execution results
    private List<String> errors = new ArrayList<>();
    private List<String> warnings = new ArrayList<>();
    private boolean isValid = true;
    
    // Getters and setters
    public String getDslVersion() { return dslVersion; }
    public void setDslVersion(String dslVersion) { this.dslVersion = dslVersion; }
    
    public String getDroneType() { return droneType; }
    public void setDroneType(String droneType) { this.droneType = droneType; }
    
    public Map<String, Position> getPositions() { return positions; }
    public void addPosition(String name, Position position) { this.positions.put(name, position); }
    
    public Map<String, Double> getVelocities() { return velocities; }
    public void addVelocity(String name, Double velocity) { this.velocities.put(name, velocity); }
    
    public Map<String, Integer> getDistances() { return distances; }
    public void addDistance(String name, Integer distance) { this.distances.put(name, distance); }
    
    public List<Figure> getFigures() { return figures; }
    public void addFigure(Figure figure) { this.figures.add(figure); }
    
    public List<Command> getBeforeCommands() { return beforeCommands; }
    public void addBeforeCommand(Command command) { this.beforeCommands.add(command); }
    
    public List<Command> getBeforePauseCommands() { return beforePauseCommands; }
    public void addBeforePauseCommand(Command command) { this.beforePauseCommands.add(command); }
    
    public int getPauseDuration() { return pauseDuration; }
    public void setPauseDuration(int pauseDuration) { this.pauseDuration = pauseDuration; }
    
    public List<Command> getAfterPauseCommands() { return afterPauseCommands; }
    public void addAfterPauseCommand(Command command) { this.afterPauseCommands.add(command); }
    
    public List<Command> getAfterCommands() { return afterCommands; }
    public void addAfterCommand(Command command) { this.afterCommands.add(command); }
    
    public List<String> getErrors() { return errors; }
    public void addError(String error) { 
        this.errors.add(error); 
        this.isValid = false;
    }
    
    public List<String> getWarnings() { return warnings; }
    public void addWarning(String warning) { this.warnings.add(warning); }
    
    public boolean isValid() { return isValid; }
    
    // Helper classes
    public static class Position {
        private final int x, y, z;
        
        public Position(int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        public int getX() { return x; }
        public int getY() { return y; }
        public int getZ() { return z; }
        
        @Override
        public String toString() {
            return String.format("(%d, %d, %d)", x, y, z);
        }
    }
    
    public static class Figure {
        private final String type;
        private final String name;
        private final String positionVar;
        private final String distanceVar1;
        private final String distanceVar2;
        private final String droneType;
        
        public Figure(String type, String name, String positionVar, String distanceVar1, String distanceVar2, String droneType) {
            this.type = type;
            this.name = name;
            this.positionVar = positionVar;
            this.distanceVar1 = distanceVar1;
            this.distanceVar2 = distanceVar2;
            this.droneType = droneType;
        }
        
        public String getType() { return type; }
        public String getName() { return name; }
        public String getPositionVar() { return positionVar; }
        public String getDistanceVar1() { return distanceVar1; }
        public String getDistanceVar2() { return distanceVar2; }
        public String getDroneType() { return droneType; }
        
        @Override
        public String toString() {
            return String.format("%s %s(%s, %s, %s, %s)", 
                type, name, positionVar, distanceVar1, distanceVar2 != null ? distanceVar2 : "", droneType);
        }
    }
    
    public static class Command {
        private final String figureRef;
        private final String action;
        private final Map<String, Object> parameters;
        
        public Command(String figureRef, String action, Map<String, Object> parameters) {
            this.figureRef = figureRef;
            this.action = action;
            this.parameters = parameters != null ? parameters : new HashMap<>();
        }
        
        public String getFigureRef() { return figureRef; }
        public String getAction() { return action; }
        public Map<String, Object> getParameters() { return parameters; }
        
        @Override
        public String toString() {
            return String.format("%s.%s(%s)", figureRef, action, parameters);
        }
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DSL Execution Context:\n");
        sb.append("  Version: ").append(dslVersion).append("\n");
        sb.append("  Drone Type: ").append(droneType).append("\n");
        sb.append("  Positions: ").append(positions.size()).append("\n");
        sb.append("  Velocities: ").append(velocities.size()).append("\n");
        sb.append("  Distances: ").append(distances.size()).append("\n");
        sb.append("  Figures: ").append(figures.size()).append("\n");
        sb.append("  Before Commands: ").append(beforeCommands.size()).append("\n");
        sb.append("  Before Pause Commands: ").append(beforePauseCommands.size()).append("\n");
        sb.append("  Pause Duration: ").append(pauseDuration).append("\n");
        sb.append("  After Pause Commands: ").append(afterPauseCommands.size()).append("\n");
        sb.append("  After Commands: ").append(afterCommands.size()).append("\n");
        sb.append("  Errors: ").append(errors.size()).append("\n");
        sb.append("  Warnings: ").append(warnings.size()).append("\n");
        sb.append("  Valid: ").append(isValid).append("\n");
        return sb.toString();
    }
} 
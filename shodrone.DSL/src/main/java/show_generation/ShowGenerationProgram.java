package show_generation;

import org.antlr.v4.runtime.tree.ParseTree;
import show_generation.gen.*;

import java.util.*;

public class ShowGenerationProgram extends dsl_show_grammarBaseVisitor<String> {
    Set<String> droneTypes = new LinkedHashSet<>();
    Map<String, DroneGroup> droneGroups = new LinkedHashMap<>();

    // Track object creations with their type
    Map<String, String> objectTypes = new HashMap<>();
    List<String> objectCreations = new ArrayList<>();

    // Track method calls by figure and block type
    Map<String, Map<String, List<String>>> figureBlocks = new HashMap<>();

    List<String> pauses = new ArrayList<>();

    Map<String, Integer> nameCounters = new HashMap<>();
    Map<String, String> nameMap = new HashMap<>();

    private String currentDroneType = null;
    private String currentBlockType = null;

    // Helper class to group related fields under a DroneType
    static class DroneGroup {
        List<String> positions = new ArrayList<>();
        List<String> velocities = new ArrayList<>();
        List<String> distances = new ArrayList<>();
    }

    @Override
    public String visitVariableDecl(dsl_show_grammarParser.VariableDeclContext ctx) {
        String type = ctx.type().getText();
        String baseName = ctx.ID().getText();
        String newName = getRenamedVar(baseName, type);

        String value = ctx.expr() != null ? "=" + ctx.expr().getText() : "";
        String line = type + " " + newName + value + ";";

        if (type.equals("DroneType")) {
            currentDroneType = baseName;
            if (!droneGroups.containsKey(currentDroneType)) {
                droneTypes.add(line); // only keep the first declaration
                droneGroups.put(currentDroneType, new DroneGroup());
            }
        } else if (currentDroneType != null) {
            DroneGroup group = droneGroups.get(currentDroneType);
            if (group != null) {
                switch (type) {
                    case "Position" -> group.positions.add(line);
                    case "Velocity" -> group.velocities.add(line);
                    case "Distance" -> group.distances.add(line);
                }
            }
        }

        return null;
    }

    @Override
    public String visitObjectCreation(dsl_show_grammarParser.ObjectCreationContext ctx) {
        String type = ctx.ID(0).getText();
        String baseName = ctx.ID(1).getText();
        String newName = getRenamedVar(baseName, type);

        String args = ctx.exprList().getText();

        for (String oldVar : nameCounters.keySet()) {
            if (!isDroneType(oldVar)) {
                for (int i = 0; i < nameCounters.get(oldVar); i++) {
                    String key = oldVar + "#" + i;
                    String val = nameMap.get(key);
                    args = args.replace(oldVar, val);
                }
            }
        }

        String creationLine = type + " " + newName + " = new " + type + "(" + args + ");";
        objectCreations.add(creationLine);

        // Store both the original name and the renamed name with their type
        objectTypes.put(baseName, type);
        objectTypes.put(newName, type);

        // Initialize the figure blocks map for this object using the renamed name
        figureBlocks.put(newName, new HashMap<>());
        figureBlocks.get(newName).put("before", new ArrayList<>());
        figureBlocks.get(newName).put("group", new ArrayList<>());
        figureBlocks.get(newName).put("after", new ArrayList<>());
        figureBlocks.get(newName).put("main", new ArrayList<>());

        // Also map the original name to the renamed name for method calls
        nameMap.put(baseName, newName);

        return null;
    }

    @Override
    public String visitPauseStmt(dsl_show_grammarParser.PauseStmtContext ctx) {
        pauses.add(ctx.getText());
        return null;
    }

    @Override
    public String visitBlock(dsl_show_grammarParser.BlockContext ctx) {
        // Set the current block type (before, group, after)
        currentBlockType = ctx.getStart().getText();

        // Visit all children in the block body
        for (ParseTree child : ctx.blockBody().children) {
            visit(child);
        }

        // Reset the block type when done
        currentBlockType = null;
        return null;
    }

    @Override
    public String visitMethodCallStmt(dsl_show_grammarParser.MethodCallStmtContext ctx) {
        String text = ctx.getText();

        // Extract the object name from the method call text
        // Format is: objectName.methodName(...)
        String objectName = text.split("\\.")[0];

        // Get the renamed object name if it exists
        String renamedObjectName = nameMap.getOrDefault(objectName, objectName);

        // Replace all variable references in the method call
        for (String oldVar : nameCounters.keySet()) {
            if (!isDroneType(oldVar)) {
                for (int i = 0; i < nameCounters.get(oldVar); i++) {
                    String key = oldVar + "#" + i;
                    String val = nameMap.get(key);
                    text = text.replace(oldVar, val);
                }
            }
        }

        String statement = text.endsWith(";") ? text : text + ";";

        // Add the method call to the appropriate figure and block
        if (figureBlocks.containsKey(renamedObjectName)) {
            String blockType = currentBlockType != null ? currentBlockType : "main";
            figureBlocks.get(renamedObjectName).get(blockType).add(statement);
        }

        return null;
    }

    public String buildFinalOutput() {
        StringBuilder sb = new StringBuilder();

        // Output drone types and variables
        for (String droneLine : droneTypes) {
            String droneName = droneLine.split(" ")[1].replace(";", "");
            sb.append(droneLine).append("\n");

            DroneGroup group = droneGroups.get(droneName);
            if (group != null) {
                appendBlock(sb, group.positions, "    ");
                appendBlock(sb, group.velocities, "    ");
                appendBlock(sb, group.distances, "    ");
            }

            sb.append("\n");
        }

        // Output object creations
        appendBlock(sb, objectCreations, "");
        sb.append("\n");

        // Output pauses
        appendBlock(sb, pauses, "");
        sb.append("\n");

        // Output figure blocks
        for (String figureName : figureBlocks.keySet()) {
            sb.append("figure ").append(figureName).append("\n");

            // Before block
            List<String> beforeStatements = figureBlocks.get(figureName).get("before");
            if (!beforeStatements.isEmpty()) {
                sb.append("    before\n");
                appendBlock(sb, beforeStatements, "        ");
                sb.append("    endbefore\n\n");
            }

            // Main statements (outside any block)
            List<String> mainStatements = figureBlocks.get(figureName).get("main");
            appendBlock(sb, mainStatements, "    ");

            // Group block
            List<String> groupStatements = figureBlocks.get(figureName).get("group");
            if (!groupStatements.isEmpty()) {
                sb.append("    group\n");
                appendBlock(sb, groupStatements, "        ");
                sb.append("    endgroup\n\n");
            }

            // After block
            List<String> afterStatements = figureBlocks.get(figureName).get("after");
            if (!afterStatements.isEmpty()) {
                sb.append("    after\n");
                appendBlock(sb, afterStatements, "        ");
                sb.append("    endafter\n");
            }

            sb.append("endfigure\n\n");
        }

        return sb.toString();
    }

    private void appendBlock(StringBuilder sb, Collection<String> lines, String indent) {
        for (String line : lines) {
            sb.append(indent).append(line).append("\n");
        }
    }

    private String getRenamedVar(String baseName, String type) {
        if (type.equals("DroneType")) {
            return baseName;
        }

        int count = nameCounters.getOrDefault(baseName, 0);
        String newName;

        if (count == 0) {
            newName = baseName;
        } else if (baseName.length() <= 5) {
            char prefix = (char) ('a' + count);
            newName = baseName.replaceFirst("^[a-zA-Z]", String.valueOf(prefix));
        } else {
            newName = baseName + count;
        }

        nameCounters.put(baseName, count + 1);
        nameMap.put(baseName + "#" + count, newName);

        // For figure objects, also map the base name directly to the new name
        // This helps with method calls that reference the original object name
        if (type.equals("Line") || type.equals("Rectangle") || type.equals("Circle") ||
                type.equals("Circumference") || type.equals("Spiral") || type.equals("Cylinder")) {
            nameMap.put(baseName, newName);
        }

        return newName;
    }

    private boolean isDroneType(String varName) {
        return droneTypes.stream().anyMatch(line -> line.contains(" " + varName + ";"));
    }
}
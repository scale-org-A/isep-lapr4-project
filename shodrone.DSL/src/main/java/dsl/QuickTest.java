package dsl;

import dsl.DSLValidatorParser;
import shodrone.base.dsl.domain.DSLValidationResult;

public class QuickTest {
    public static void main(String[] args) {
        String dslContent = "DSL version 1.1.23;\n\n" +
                           "DroneType droneTypeA;\n\n" +
                           "Position aPos = (0,0,0);\n" +
                           "Position yAxis = (0,1,0);\n\n" +
                           "Velocity aVelocity = 6;\n" +
                           "Velocity rotVelocity = PI/10;\n\n" +
                           "Distance aRadius = 19;\n\n" +
                           "Circle aCircle(aPos,aRadius,droneTypeA);\n" +
                           "Circumference aCircumference(aPos,aRadius+1,droneTypeA);\n\n" +
                           "before\n" +
                           "   aCircle.lightsOn(GREEN);\n" +
                           "   aCircumference.lightsOn(RED);\n" +
                           "   group\n" +
                           "\t\taCircle.move((0,0,1),50,aVelocity);\n" +
                           "\t\taCircumference.move((0,0,1),50,aVelocity);\n" +
                           "   endgroup\n" +
                           "endbefore\n\n" +
                           "group\n" +
                           "\taCircle.rotate(aPos,yAxis,-2*PI,rotVelocity);\n" +
                           "\taCircumference.rotate(aPos,yAxis,2*PI,rotVelocity);\n" +
                           "endgroup\n\n" +
                           "pause(10);\n\n" +
                           "aCircle.lightsOn(RED);\n" +
                           "aCircumference.lightsOn(GREEN);\n\n" +
                           "after\n" +
                           "\tgroup\n" +
                           "\t\taCircle.move(aPos,aVelocity);\n" +
                           "\t\taCircumference.move(aPos,aVelocity);\n" +
                           "\tendgroup\n" +
                           "\taCircle.lightsOff;\n" +
                           "\taCircumference.lightsOff;\n" +
                           "endafter\n";
        
        System.out.println("Testing DSL content:");
        System.out.println("====================");
        System.out.println(dslContent);
        System.out.println("====================");
        System.out.println();
        
        DSLValidatorParser validator = new DSLValidatorParser();
        DSLValidationResult result = validator.validateDSL(dslContent);
        
        System.out.println("VALIDATION RESULTS:");
        System.out.println("===================");
        System.out.println("Valid: " + result.isValid());
        System.out.println("Message: " + result.getMessage());
        System.out.println("Drone Type: " + result.getDroneType());
        System.out.println("Pause Duration: " + result.getPauseDuration());
        System.out.println("Figures: " + result.getFigures().size());
        
        if (!result.getErrors().isEmpty()) {
            System.out.println("\nErrors:");
            for (String error : result.getErrors()) {
                System.out.println("  - " + error);
            }
        }
        
        if (!result.getWarnings().isEmpty()) {
            System.out.println("\nWarnings:");
            for (String warning : result.getWarnings()) {
                System.out.println("  - " + warning);
            }
        }
        
        System.out.println("\nCommand Counts:");
        if (result.getCommandCounts() != null) {
            result.getCommandCounts().forEach((figureName, count) -> 
                System.out.println("  " + figureName + ": " + count + " commands"));
        }
    }
} 
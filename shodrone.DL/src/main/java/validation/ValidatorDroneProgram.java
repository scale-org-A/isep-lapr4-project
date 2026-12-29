package validation;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import shodrone.base.programminglanguage.application.ProgrammingLanguagePlugin;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTO;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;


public class ValidatorDroneProgram extends dronesBaseListener implements ProgrammingLanguagePlugin {

    /** The program will contain two types of errors:
     * - Syntax errors: checks for missing semicolons, malformed expressions, invalid tokens, etc...
     * - Semantic errors: (only done if syntax is correct) checks for invalid values or incorrect instructions
     * */
    private List<String> errors =new ArrayList<>();
    @Override
    public List<String> validateProgrammingLanguageInput(InputStream filename) throws IOException{
        boolean isSyntaxWrong = false;
        try {
            CharStream input = CharStreams.fromStream(filename);
            dronesLexer lexer = new dronesLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            dronesParser parser = new dronesParser(tokens);

            //to be able to stop the validation as soon as syntax errors are picked up:
            CollectSyntaxErrorListener syntaxListener = new CollectSyntaxErrorListener();
            lexer.removeErrorListeners();
            lexer.addErrorListener(syntaxListener);
            parser.removeErrorListeners();
            parser.addErrorListener(syntaxListener);

            ParseTree tree = parser.program();

            errors=syntaxListener.getErrors();
            if (!errors.isEmpty()) {
                isSyntaxWrong=true;
            }

            //will walk the tree to check for semantic errors only if syntax is correct
            if(!isSyntaxWrong){
                ParseTreeWalker.DEFAULT.walk(this, tree);
            }
        }
        catch (IOException io) {
            System.out.println(io.getMessage());
        }
        return errors;
    }

    @Override
    public void exitProgram(dronesParser.ProgramContext ctx) {
        if (ctx.statements() == null && ctx.statements().statement().isEmpty()) {
            errors.add("Program must contain at least one statement.");
        }
    }

    @Override
    public void exitLanguageDefinition(dronesParser.LanguageDefinitionContext ctx) {
        String floatPart = ctx.drone_id().FLOAT().getText();

        double version = Double.parseDouble(floatPart);
        if (version < 0.1 || version > 1.0) {
            errors.add(String.format(
                    "Unsupported language version %s at line %d.", floatPart, ctx.start.getLine()));
        }
    }

    @Override
    public void exitVariableDeclaration(dronesParser.VariableDeclarationContext ctx) {
        String varName = ctx.IDENTIFIER().getText();
        if (!Character.isLowerCase(varName.charAt(0))) {
            errors.add(String.format(
                    "Variable '%s' should start with lowercase at line %d.",
                    varName, ctx.start.getLine()));
        }
    }

    @Override
    public void exitCoordinateArrayValue(dronesParser.CoordinateArrayValueContext ctx) {
        int count = ctx.coordinateArray().coordinateList().coordinate().size();
        if (count < 2) {
            errors.add(String.format(
                    "Coordinate array must contain at least two points at line %d.",
                    ctx.start.getLine()));
        }
    }

    @Override
    public void exitTakeoffInstruction(dronesParser.TakeoffInstructionContext ctx) {
        try {
            double height = Double.parseDouble(ctx.expression(0).getText());
            double velocity = Double.parseDouble(ctx.expression(1).getText());

            if (height <= 0) {
                errors.add(String.format("takeOff height must be > 0 at line %d.", ctx.start.getLine()));
            }
            if (velocity <= 0) {
                errors.add(String.format("takeOff velocity must be > 0 at line %d.", ctx.start.getLine()));
            }
        } catch (Exception e) {
            errors.add("Invalid numeric value in takeOff instruction.");
        }
    }

    @Override
    public void exitLandInstruction(dronesParser.LandInstructionContext ctx) {
        try {
            double velocity = Double.parseDouble(ctx.expression().getText());
            if (velocity <= 0) {
                errors.add(String.format("land velocity must be > 0 at line %d.", ctx.start.getLine()));
            }
        } catch (Exception e) {
            errors.add("Invalid numeric value in land instruction.");
        }
    }

    @Override
    public void exitMoveToPosInstruction(dronesParser.MoveToPosInstructionContext ctx) {
        try {
            double velocity = Double.parseDouble(ctx.expression().getText());
            if (velocity <= 0) {
                errors.add(String.format("move velocity must be > 0 at line %d.", ctx.start.getLine()));
            }
        } catch (Exception e) {
            errors.add("Invalid numeric value in move instruction.");
        }
    }


    @Override
    public void exitMoveWithVectorInstruction(dronesParser.MoveWithVectorInstructionContext ctx) {
        try {
            double velocity = Double.parseDouble(ctx.expression(0).getText());
            double duration = Double.parseDouble(ctx.expression(1).getText());

            if (velocity <= 0) {
                errors.add(String.format("move-with-vector velocity must be > 0 at line %d.", ctx.start.getLine()));
            }
            if (duration <= 0) {
                errors.add(String.format("move-with-vector duration must be > 0 at line %d.", ctx.start.getLine()));
            }
        } catch (Exception e) {
            errors.add("Invalid numeric values in move-with-vector instruction.");
        }
    }


    @Override
    public void exitMovePathInstruction(dronesParser.MovePathInstructionContext ctx) {
        try {
            double velocity = Double.parseDouble(ctx.expression().getText());
            if (velocity <= 0) {
                errors.add(String.format("movePath velocity must be > 0 at line %d.", ctx.start.getLine()));
            }
        } catch (Exception e) {
            errors.add("Invalid numeric value in movePath instruction.");
        }
    }


    @Override
    public void exitMoveCircleInstruction(dronesParser.MoveCircleInstructionContext ctx) {
        try {
            double angleOrDuration = Double.parseDouble(ctx.expression(1).getText());
            double angularVelocity = Double.parseDouble(ctx.expression(2).getText());

            if (angleOrDuration <= 0) {
                errors.add(String.format("moveCircle angle/duration must be > 0 at line %d.", ctx.start.getLine()));
            }
            if (angularVelocity <= 0) {
                errors.add(String.format("moveCircle angular velocity must be > 0 at line %d.", ctx.start.getLine()));
            }
        } catch (Exception e) {
            errors.add("Invalid numeric values in moveCircle instruction.");
        }
    }


    @Override
    public void exitHooverInstruction(dronesParser.HooverInstructionContext ctx) {
        try {
            double time = Double.parseDouble(ctx.expression().getText());
            if (time <= 0) {
                errors.add(String.format("hoover time must be > 0 at line %d.", ctx.start.getLine()));
            }
        } catch (Exception e) {
            errors.add("Invalid numeric value in hoover instruction.");
        }
    }

    @Override
    public void exitBlinkInstruction(dronesParser.BlinkInstructionContext ctx) {
        try {
            double period = Double.parseDouble(ctx.expression().getText());
            if (period <= 0) {
                errors.add(String.format("blink period must be > 0 at line %d.", ctx.start.getLine()));
            }
        } catch (Exception e) {
            errors.add("Invalid numeric value in blink instruction.");
        }
    }

    @Override
    public void exitDivideExpr(dronesParser.DivideExprContext ctx) {
        if (ctx.expression(1).getText().equals("0")) {
            errors.add(String.format("Division by zero at line %d.", ctx.start.getLine()));
        }
    }

    @Override
    public ProgrammingLanguageDTO getProgrammingLanguageDetails() throws IOException {
        return new ProgrammingLanguageDTO(
                1L,
                "Drone Programming Language",
                "1.0",
                this.getClass().getName()
        );
    }

}

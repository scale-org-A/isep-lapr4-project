package validation;// Generated from C:/Users/Asus/Desktop/c�pias/LPROG_2ANO/pl4_antlr/g4_files/drones.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link dronesParser}.
 */
public interface dronesListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link dronesParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(dronesParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(dronesParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#languageDefinition}.
	 * @param ctx the parse tree
	 */
	void enterLanguageDefinition(dronesParser.LanguageDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#languageDefinition}.
	 * @param ctx the parse tree
	 */
	void exitLanguageDefinition(dronesParser.LanguageDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#statements}.
	 * @param ctx the parse tree
	 */
	void enterStatements(dronesParser.StatementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#statements}.
	 * @param ctx the parse tree
	 */
	void exitStatements(dronesParser.StatementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(dronesParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(dronesParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(dronesParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(dronesParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(dronesParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(dronesParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numericValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 */
	void enterNumericValue(dronesParser.NumericValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numericValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 */
	void exitNumericValue(dronesParser.NumericValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code coordinateValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 */
	void enterCoordinateValue(dronesParser.CoordinateValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code coordinateValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 */
	void exitCoordinateValue(dronesParser.CoordinateValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code coordinateArrayValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 */
	void enterCoordinateArrayValue(dronesParser.CoordinateArrayValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code coordinateArrayValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 */
	void exitCoordinateArrayValue(dronesParser.CoordinateArrayValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code vectorValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 */
	void enterVectorValue(dronesParser.VectorValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code vectorValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 */
	void exitVectorValue(dronesParser.VectorValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#coordinate}.
	 * @param ctx the parse tree
	 */
	void enterCoordinate(dronesParser.CoordinateContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#coordinate}.
	 * @param ctx the parse tree
	 */
	void exitCoordinate(dronesParser.CoordinateContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#coordinateArray}.
	 * @param ctx the parse tree
	 */
	void enterCoordinateArray(dronesParser.CoordinateArrayContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#coordinateArray}.
	 * @param ctx the parse tree
	 */
	void exitCoordinateArray(dronesParser.CoordinateArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#coordinateList}.
	 * @param ctx the parse tree
	 */
	void enterCoordinateList(dronesParser.CoordinateListContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#coordinateList}.
	 * @param ctx the parse tree
	 */
	void exitCoordinateList(dronesParser.CoordinateListContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterInstruction(dronesParser.InstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitInstruction(dronesParser.InstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#takeoffInstruction}.
	 * @param ctx the parse tree
	 */
	void enterTakeoffInstruction(dronesParser.TakeoffInstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#takeoffInstruction}.
	 * @param ctx the parse tree
	 */
	void exitTakeoffInstruction(dronesParser.TakeoffInstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#landInstruction}.
	 * @param ctx the parse tree
	 */
	void enterLandInstruction(dronesParser.LandInstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#landInstruction}.
	 * @param ctx the parse tree
	 */
	void exitLandInstruction(dronesParser.LandInstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code moveToPosInstruction}
	 * labeled alternative in {@link dronesParser#moveInstruction}.
	 * @param ctx the parse tree
	 */
	void enterMoveToPosInstruction(dronesParser.MoveToPosInstructionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code moveToPosInstruction}
	 * labeled alternative in {@link dronesParser#moveInstruction}.
	 * @param ctx the parse tree
	 */
	void exitMoveToPosInstruction(dronesParser.MoveToPosInstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code moveWithVectorInstruction}
	 * labeled alternative in {@link dronesParser#moveInstruction}.
	 * @param ctx the parse tree
	 */
	void enterMoveWithVectorInstruction(dronesParser.MoveWithVectorInstructionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code moveWithVectorInstruction}
	 * labeled alternative in {@link dronesParser#moveInstruction}.
	 * @param ctx the parse tree
	 */
	void exitMoveWithVectorInstruction(dronesParser.MoveWithVectorInstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#movePathInstruction}.
	 * @param ctx the parse tree
	 */
	void enterMovePathInstruction(dronesParser.MovePathInstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#movePathInstruction}.
	 * @param ctx the parse tree
	 */
	void exitMovePathInstruction(dronesParser.MovePathInstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#moveCircleInstruction}.
	 * @param ctx the parse tree
	 */
	void enterMoveCircleInstruction(dronesParser.MoveCircleInstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#moveCircleInstruction}.
	 * @param ctx the parse tree
	 */
	void exitMoveCircleInstruction(dronesParser.MoveCircleInstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#hooverInstruction}.
	 * @param ctx the parse tree
	 */
	void enterHooverInstruction(dronesParser.HooverInstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#hooverInstruction}.
	 * @param ctx the parse tree
	 */
	void exitHooverInstruction(dronesParser.HooverInstructionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code simpleLightsOn}
	 * labeled alternative in {@link dronesParser#lightsOnInstruction}.
	 * @param ctx the parse tree
	 */
	void enterSimpleLightsOn(dronesParser.SimpleLightsOnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code simpleLightsOn}
	 * labeled alternative in {@link dronesParser#lightsOnInstruction}.
	 * @param ctx the parse tree
	 */
	void exitSimpleLightsOn(dronesParser.SimpleLightsOnContext ctx);
	/**
	 * Enter a parse tree produced by the {@code colorLightsOn}
	 * labeled alternative in {@link dronesParser#lightsOnInstruction}.
	 * @param ctx the parse tree
	 */
	void enterColorLightsOn(dronesParser.ColorLightsOnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code colorLightsOn}
	 * labeled alternative in {@link dronesParser#lightsOnInstruction}.
	 * @param ctx the parse tree
	 */
	void exitColorLightsOn(dronesParser.ColorLightsOnContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#lightsOffInstruction}.
	 * @param ctx the parse tree
	 */
	void enterLightsOffInstruction(dronesParser.LightsOffInstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#lightsOffInstruction}.
	 * @param ctx the parse tree
	 */
	void exitLightsOffInstruction(dronesParser.LightsOffInstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#blinkInstruction}.
	 * @param ctx the parse tree
	 */
	void enterBlinkInstruction(dronesParser.BlinkInstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#blinkInstruction}.
	 * @param ctx the parse tree
	 */
	void exitBlinkInstruction(dronesParser.BlinkInstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#colorValue}.
	 * @param ctx the parse tree
	 */
	void enterColorValue(dronesParser.ColorValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#colorValue}.
	 * @param ctx the parse tree
	 */
	void exitColorValue(dronesParser.ColorValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code divideExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDivideExpr(dronesParser.DivideExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code divideExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDivideExpr(dronesParser.DivideExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code subtractExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterSubtractExpr(dronesParser.SubtractExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code subtractExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitSubtractExpr(dronesParser.SubtractExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code primaryExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpr(dronesParser.PrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code primaryExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpr(dronesParser.PrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAddExpr(dronesParser.AddExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAddExpr(dronesParser.AddExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code negativeNumber}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNegativeNumber(dronesParser.NegativeNumberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code negativeNumber}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNegativeNumber(dronesParser.NegativeNumberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code multiplyExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplyExpr(dronesParser.MultiplyExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code multiplyExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplyExpr(dronesParser.MultiplyExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(dronesParser.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(dronesParser.ParenExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code floatPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterFloatPrimary(dronesParser.FloatPrimaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code floatPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitFloatPrimary(dronesParser.FloatPrimaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code integerPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterIntegerPrimary(dronesParser.IntegerPrimaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code integerPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitIntegerPrimary(dronesParser.IntegerPrimaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code piPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPiPrimary(dronesParser.PiPrimaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code piPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPiPrimary(dronesParser.PiPrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link dronesParser#drone_id}.
	 * @param ctx the parse tree
	 */
	void enterDrone_id(dronesParser.Drone_idContext ctx);
	/**
	 * Exit a parse tree produced by {@link dronesParser#drone_id}.
	 * @param ctx the parse tree
	 */
	void exitDrone_id(dronesParser.Drone_idContext ctx);
}
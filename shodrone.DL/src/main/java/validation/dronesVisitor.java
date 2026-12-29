package validation;// Generated from C:/Users/Asus/Desktop/c�pias/LPROG_2ANO/pl4_antlr/g4_files/drones.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link dronesParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface dronesVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link dronesParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(dronesParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#languageDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLanguageDefinition(dronesParser.LanguageDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#statements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatements(dronesParser.StatementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(dronesParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(dronesParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(dronesParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numericValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumericValue(dronesParser.NumericValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code coordinateValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoordinateValue(dronesParser.CoordinateValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code coordinateArrayValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoordinateArrayValue(dronesParser.CoordinateArrayValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code vectorValue}
	 * labeled alternative in {@link dronesParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorValue(dronesParser.VectorValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#coordinate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoordinate(dronesParser.CoordinateContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#coordinateArray}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoordinateArray(dronesParser.CoordinateArrayContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#coordinateList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoordinateList(dronesParser.CoordinateListContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruction(dronesParser.InstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#takeoffInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTakeoffInstruction(dronesParser.TakeoffInstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#landInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLandInstruction(dronesParser.LandInstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code moveToPosInstruction}
	 * labeled alternative in {@link dronesParser#moveInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMoveToPosInstruction(dronesParser.MoveToPosInstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code moveWithVectorInstruction}
	 * labeled alternative in {@link dronesParser#moveInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMoveWithVectorInstruction(dronesParser.MoveWithVectorInstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#movePathInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMovePathInstruction(dronesParser.MovePathInstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#moveCircleInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMoveCircleInstruction(dronesParser.MoveCircleInstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#hooverInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHooverInstruction(dronesParser.HooverInstructionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code simpleLightsOn}
	 * labeled alternative in {@link dronesParser#lightsOnInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleLightsOn(dronesParser.SimpleLightsOnContext ctx);
	/**
	 * Visit a parse tree produced by the {@code colorLightsOn}
	 * labeled alternative in {@link dronesParser#lightsOnInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColorLightsOn(dronesParser.ColorLightsOnContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#lightsOffInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLightsOffInstruction(dronesParser.LightsOffInstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#blinkInstruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlinkInstruction(dronesParser.BlinkInstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#colorValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColorValue(dronesParser.ColorValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code divideExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivideExpr(dronesParser.DivideExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code subtractExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubtractExpr(dronesParser.SubtractExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code primaryExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpr(dronesParser.PrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code addExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddExpr(dronesParser.AddExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code negativeNumber}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegativeNumber(dronesParser.NegativeNumberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code multiplyExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplyExpr(dronesParser.MultiplyExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link dronesParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(dronesParser.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code floatPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatPrimary(dronesParser.FloatPrimaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code integerPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntegerPrimary(dronesParser.IntegerPrimaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code piPrimary}
	 * labeled alternative in {@link dronesParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPiPrimary(dronesParser.PiPrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link dronesParser#drone_id}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrone_id(dronesParser.Drone_idContext ctx);
}
package dsl.gen;// Generated from /home/defa0lt/sem4pi-2024-2025-sem4pi_2024_2025_g67/shodrone.DSL/src/main/antlr/DSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link DSLParser}.
 */
public interface DSLListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link DSLParser#start}.
	 * @param ctx the parse tree
	 */
	void enterStart(DSLParser.StartContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#start}.
	 * @param ctx the parse tree
	 */
	void exitStart(DSLParser.StartContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#versionDecl}.
	 * @param ctx the parse tree
	 */
	void enterVersionDecl(DSLParser.VersionDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#versionDecl}.
	 * @param ctx the parse tree
	 */
	void exitVersionDecl(DSLParser.VersionDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#versionDrone}.
	 * @param ctx the parse tree
	 */
	void enterVersionDrone(DSLParser.VersionDroneContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#versionDrone}.
	 * @param ctx the parse tree
	 */
	void exitVersionDrone(DSLParser.VersionDroneContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#droneType}.
	 * @param ctx the parse tree
	 */
	void enterDroneType(DSLParser.DroneTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#droneType}.
	 * @param ctx the parse tree
	 */
	void exitDroneType(DSLParser.DroneTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#pos}.
	 * @param ctx the parse tree
	 */
	void enterPos(DSLParser.PosContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#pos}.
	 * @param ctx the parse tree
	 */
	void exitPos(DSLParser.PosContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#expr_pos}.
	 * @param ctx the parse tree
	 */
	void enterExpr_pos(DSLParser.Expr_posContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#expr_pos}.
	 * @param ctx the parse tree
	 */
	void exitExpr_pos(DSLParser.Expr_posContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#velocitys}.
	 * @param ctx the parse tree
	 */
	void enterVelocitys(DSLParser.VelocitysContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#velocitys}.
	 * @param ctx the parse tree
	 */
	void exitVelocitys(DSLParser.VelocitysContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#valueVelocity}.
	 * @param ctx the parse tree
	 */
	void enterValueVelocity(DSLParser.ValueVelocityContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#valueVelocity}.
	 * @param ctx the parse tree
	 */
	void exitValueVelocity(DSLParser.ValueVelocityContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#distanceVariable}.
	 * @param ctx the parse tree
	 */
	void enterDistanceVariable(DSLParser.DistanceVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#distanceVariable}.
	 * @param ctx the parse tree
	 */
	void exitDistanceVariable(DSLParser.DistanceVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#distanceNameVariable}.
	 * @param ctx the parse tree
	 */
	void enterDistanceNameVariable(DSLParser.DistanceNameVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#distanceNameVariable}.
	 * @param ctx the parse tree
	 */
	void exitDistanceNameVariable(DSLParser.DistanceNameVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#figureDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFigureDeclaration(DSLParser.FigureDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#figureDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFigureDeclaration(DSLParser.FigureDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#figureName}.
	 * @param ctx the parse tree
	 */
	void enterFigureName(DSLParser.FigureNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#figureName}.
	 * @param ctx the parse tree
	 */
	void exitFigureName(DSLParser.FigureNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#figureExpression}.
	 * @param ctx the parse tree
	 */
	void enterFigureExpression(DSLParser.FigureExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#figureExpression}.
	 * @param ctx the parse tree
	 */
	void exitFigureExpression(DSLParser.FigureExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#figureExpressionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFigureExpressionDeclaration(DSLParser.FigureExpressionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#figureExpressionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFigureExpressionDeclaration(DSLParser.FigureExpressionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#exprFigureDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterExprFigureDeclaration(DSLParser.ExprFigureDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#exprFigureDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitExprFigureDeclaration(DSLParser.ExprFigureDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#beforeGroup}.
	 * @param ctx the parse tree
	 */
	void enterBeforeGroup(DSLParser.BeforeGroupContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#beforeGroup}.
	 * @param ctx the parse tree
	 */
	void exitBeforeGroup(DSLParser.BeforeGroupContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#codesBefore}.
	 * @param ctx the parse tree
	 */
	void enterCodesBefore(DSLParser.CodesBeforeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#codesBefore}.
	 * @param ctx the parse tree
	 */
	void exitCodesBefore(DSLParser.CodesBeforeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#codeExpressionBefore}.
	 * @param ctx the parse tree
	 */
	void enterCodeExpressionBefore(DSLParser.CodeExpressionBeforeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#codeExpressionBefore}.
	 * @param ctx the parse tree
	 */
	void exitCodeExpressionBefore(DSLParser.CodeExpressionBeforeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#commandBefore}.
	 * @param ctx the parse tree
	 */
	void enterCommandBefore(DSLParser.CommandBeforeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#commandBefore}.
	 * @param ctx the parse tree
	 */
	void exitCommandBefore(DSLParser.CommandBeforeContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#beforePause}.
	 * @param ctx the parse tree
	 */
	void enterBeforePause(DSLParser.BeforePauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#beforePause}.
	 * @param ctx the parse tree
	 */
	void exitBeforePause(DSLParser.BeforePauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#commandBeforePauseColors}.
	 * @param ctx the parse tree
	 */
	void enterCommandBeforePauseColors(DSLParser.CommandBeforePauseColorsContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#commandBeforePauseColors}.
	 * @param ctx the parse tree
	 */
	void exitCommandBeforePauseColors(DSLParser.CommandBeforePauseColorsContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#valuePi}.
	 * @param ctx the parse tree
	 */
	void enterValuePi(DSLParser.ValuePiContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#valuePi}.
	 * @param ctx the parse tree
	 */
	void exitValuePi(DSLParser.ValuePiContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#pause}.
	 * @param ctx the parse tree
	 */
	void enterPause(DSLParser.PauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#pause}.
	 * @param ctx the parse tree
	 */
	void exitPause(DSLParser.PauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#afterPause}.
	 * @param ctx the parse tree
	 */
	void enterAfterPause(DSLParser.AfterPauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#afterPause}.
	 * @param ctx the parse tree
	 */
	void exitAfterPause(DSLParser.AfterPauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#commandAfterPauseColors}.
	 * @param ctx the parse tree
	 */
	void enterCommandAfterPauseColors(DSLParser.CommandAfterPauseColorsContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#commandAfterPauseColors}.
	 * @param ctx the parse tree
	 */
	void exitCommandAfterPauseColors(DSLParser.CommandAfterPauseColorsContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#afterGroup}.
	 * @param ctx the parse tree
	 */
	void enterAfterGroup(DSLParser.AfterGroupContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#afterGroup}.
	 * @param ctx the parse tree
	 */
	void exitAfterGroup(DSLParser.AfterGroupContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#codesAfter}.
	 * @param ctx the parse tree
	 */
	void enterCodesAfter(DSLParser.CodesAfterContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#codesAfter}.
	 * @param ctx the parse tree
	 */
	void exitCodesAfter(DSLParser.CodesAfterContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#codeExpressionAfter}.
	 * @param ctx the parse tree
	 */
	void enterCodeExpressionAfter(DSLParser.CodeExpressionAfterContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#codeExpressionAfter}.
	 * @param ctx the parse tree
	 */
	void exitCodeExpressionAfter(DSLParser.CodeExpressionAfterContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLParser#commandAfter}.
	 * @param ctx the parse tree
	 */
	void enterCommandAfter(DSLParser.CommandAfterContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLParser#commandAfter}.
	 * @param ctx the parse tree
	 */
	void exitCommandAfter(DSLParser.CommandAfterContext ctx);
}
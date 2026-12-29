package dsl.gen;// Generated from /home/defa0lt/sem4pi-2024-2025-sem4pi_2024_2025_g67/shodrone.DSL/src/main/antlr/DSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link DSLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface DSLVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link DSLParser#start}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStart(DSLParser.StartContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#versionDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionDecl(DSLParser.VersionDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#versionDrone}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionDrone(DSLParser.VersionDroneContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#droneType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneType(DSLParser.DroneTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#pos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPos(DSLParser.PosContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#expr_pos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr_pos(DSLParser.Expr_posContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#velocitys}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVelocitys(DSLParser.VelocitysContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#valueVelocity}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueVelocity(DSLParser.ValueVelocityContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#distanceVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDistanceVariable(DSLParser.DistanceVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#distanceNameVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDistanceNameVariable(DSLParser.DistanceNameVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#figureDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureDeclaration(DSLParser.FigureDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#figureName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureName(DSLParser.FigureNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#figureExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureExpression(DSLParser.FigureExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#figureExpressionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureExpressionDeclaration(DSLParser.FigureExpressionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#exprFigureDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprFigureDeclaration(DSLParser.ExprFigureDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#beforeGroup}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforeGroup(DSLParser.BeforeGroupContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#codesBefore}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCodesBefore(DSLParser.CodesBeforeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#codeExpressionBefore}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCodeExpressionBefore(DSLParser.CodeExpressionBeforeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#commandBefore}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommandBefore(DSLParser.CommandBeforeContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#beforePause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeforePause(DSLParser.BeforePauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#commandBeforePauseColors}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommandBeforePauseColors(DSLParser.CommandBeforePauseColorsContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#valuePi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValuePi(DSLParser.ValuePiContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#pause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPause(DSLParser.PauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#afterPause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterPause(DSLParser.AfterPauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#commandAfterPauseColors}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommandAfterPauseColors(DSLParser.CommandAfterPauseColorsContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#afterGroup}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAfterGroup(DSLParser.AfterGroupContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#codesAfter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCodesAfter(DSLParser.CodesAfterContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#codeExpressionAfter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCodeExpressionAfter(DSLParser.CodeExpressionAfterContext ctx);
	/**
	 * Visit a parse tree produced by {@link DSLParser#commandAfter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommandAfter(DSLParser.CommandAfterContext ctx);
}
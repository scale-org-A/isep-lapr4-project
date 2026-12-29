package show_generation.gen;// Generated from C:/Users/Asus/IdeaProjects/lapr4/shodrone.DSL/src/main/antlr4/dsl_grammar.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link dsl_show_grammarParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface dsl_show_grammarVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#start}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStart(dsl_show_grammarParser.StartContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#versionDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionDecl(dsl_show_grammarParser.VersionDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(dsl_show_grammarParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#variableDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDecl(dsl_show_grammarParser.VariableDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(dsl_show_grammarParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#objectCreation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectCreation(dsl_show_grammarParser.ObjectCreationContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#exprList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprList(dsl_show_grammarParser.ExprListContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(dsl_show_grammarParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#blockBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockBody(dsl_show_grammarParser.BlockBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#groupBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupBlock(dsl_show_grammarParser.GroupBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#methodCallStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCallStmt(dsl_show_grammarParser.MethodCallStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCall(dsl_show_grammarParser.MethodCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#pauseStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPauseStmt(dsl_show_grammarParser.PauseStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MulExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulExpr(dsl_show_grammarParser.MulExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PiExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPiExpr(dsl_show_grammarParser.PiExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DivExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivExpr(dsl_show_grammarParser.DivExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FloatExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatExpr(dsl_show_grammarParser.FloatExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdExpr(dsl_show_grammarParser.IdExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ColorExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColorExpr(dsl_show_grammarParser.ColorExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParensExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParensExpr(dsl_show_grammarParser.ParensExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IntExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntExpr(dsl_show_grammarParser.IntExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TupleExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupleExpr(dsl_show_grammarParser.TupleExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NegateExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegateExpr(dsl_show_grammarParser.NegateExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#tuple}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTuple(dsl_show_grammarParser.TupleContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#mathExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMathExpr(dsl_show_grammarParser.MathExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link dsl_show_grammarParser#color}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColor(dsl_show_grammarParser.ColorContext ctx);
}
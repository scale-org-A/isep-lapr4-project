package show_generation.gen;// Generated from C:/Users/Asus/IdeaProjects/lapr4/shodrone.DSL/src/main/antlr4/dsl_grammar.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link dsl_show_grammarParser}.
 */
public interface dsl_show_grammarListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#start}.
	 * @param ctx the parse tree
	 */
	void enterStart(dsl_show_grammarParser.StartContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#start}.
	 * @param ctx the parse tree
	 */
	void exitStart(dsl_show_grammarParser.StartContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#versionDecl}.
	 * @param ctx the parse tree
	 */
	void enterVersionDecl(dsl_show_grammarParser.VersionDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#versionDecl}.
	 * @param ctx the parse tree
	 */
	void exitVersionDecl(dsl_show_grammarParser.VersionDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(dsl_show_grammarParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(dsl_show_grammarParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#variableDecl}.
	 * @param ctx the parse tree
	 */
	void enterVariableDecl(dsl_show_grammarParser.VariableDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#variableDecl}.
	 * @param ctx the parse tree
	 */
	void exitVariableDecl(dsl_show_grammarParser.VariableDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(dsl_show_grammarParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(dsl_show_grammarParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#objectCreation}.
	 * @param ctx the parse tree
	 */
	void enterObjectCreation(dsl_show_grammarParser.ObjectCreationContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#objectCreation}.
	 * @param ctx the parse tree
	 */
	void exitObjectCreation(dsl_show_grammarParser.ObjectCreationContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#exprList}.
	 * @param ctx the parse tree
	 */
	void enterExprList(dsl_show_grammarParser.ExprListContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#exprList}.
	 * @param ctx the parse tree
	 */
	void exitExprList(dsl_show_grammarParser.ExprListContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(dsl_show_grammarParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(dsl_show_grammarParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#blockBody}.
	 * @param ctx the parse tree
	 */
	void enterBlockBody(dsl_show_grammarParser.BlockBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#blockBody}.
	 * @param ctx the parse tree
	 */
	void exitBlockBody(dsl_show_grammarParser.BlockBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void enterGroupBlock(dsl_show_grammarParser.GroupBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void exitGroupBlock(dsl_show_grammarParser.GroupBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#methodCallStmt}.
	 * @param ctx the parse tree
	 */
	void enterMethodCallStmt(dsl_show_grammarParser.MethodCallStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#methodCallStmt}.
	 * @param ctx the parse tree
	 */
	void exitMethodCallStmt(dsl_show_grammarParser.MethodCallStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void enterMethodCall(dsl_show_grammarParser.MethodCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void exitMethodCall(dsl_show_grammarParser.MethodCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#pauseStmt}.
	 * @param ctx the parse tree
	 */
	void enterPauseStmt(dsl_show_grammarParser.PauseStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#pauseStmt}.
	 * @param ctx the parse tree
	 */
	void exitPauseStmt(dsl_show_grammarParser.PauseStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MulExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterMulExpr(dsl_show_grammarParser.MulExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MulExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitMulExpr(dsl_show_grammarParser.MulExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PiExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterPiExpr(dsl_show_grammarParser.PiExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PiExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitPiExpr(dsl_show_grammarParser.PiExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DivExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterDivExpr(dsl_show_grammarParser.DivExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DivExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitDivExpr(dsl_show_grammarParser.DivExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FloatExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterFloatExpr(dsl_show_grammarParser.FloatExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FloatExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitFloatExpr(dsl_show_grammarParser.FloatExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterIdExpr(dsl_show_grammarParser.IdExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitIdExpr(dsl_show_grammarParser.IdExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ColorExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterColorExpr(dsl_show_grammarParser.ColorExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ColorExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitColorExpr(dsl_show_grammarParser.ColorExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParensExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterParensExpr(dsl_show_grammarParser.ParensExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParensExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitParensExpr(dsl_show_grammarParser.ParensExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IntExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterIntExpr(dsl_show_grammarParser.IntExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IntExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitIntExpr(dsl_show_grammarParser.IntExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TupleExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterTupleExpr(dsl_show_grammarParser.TupleExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TupleExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitTupleExpr(dsl_show_grammarParser.TupleExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NegateExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNegateExpr(dsl_show_grammarParser.NegateExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NegateExpr}
	 * labeled alternative in {@link dsl_show_grammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNegateExpr(dsl_show_grammarParser.NegateExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#tuple}.
	 * @param ctx the parse tree
	 */
	void enterTuple(dsl_show_grammarParser.TupleContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#tuple}.
	 * @param ctx the parse tree
	 */
	void exitTuple(dsl_show_grammarParser.TupleContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#mathExpr}.
	 * @param ctx the parse tree
	 */
	void enterMathExpr(dsl_show_grammarParser.MathExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#mathExpr}.
	 * @param ctx the parse tree
	 */
	void exitMathExpr(dsl_show_grammarParser.MathExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link dsl_show_grammarParser#color}.
	 * @param ctx the parse tree
	 */
	void enterColor(dsl_show_grammarParser.ColorContext ctx);
	/**
	 * Exit a parse tree produced by {@link dsl_show_grammarParser#color}.
	 * @param ctx the parse tree
	 */
	void exitColor(dsl_show_grammarParser.ColorContext ctx);
}
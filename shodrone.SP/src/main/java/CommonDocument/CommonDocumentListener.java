// Generated from /home/gxbirux/Documents/dev/lapr4/shodrone.SP/src/main/antlr/CommonDocument.g4 by ANTLR 4.13.2
package CommonDocument;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CommonDocumentParser}.
 */
public interface CommonDocumentListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#template}.
	 * @param ctx the parse tree
	 */
	void enterTemplate(CommonDocumentParser.TemplateContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#template}.
	 * @param ctx the parse tree
	 */
	void exitTemplate(CommonDocumentParser.TemplateContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#intro}.
	 * @param ctx the parse tree
	 */
	void enterIntro(CommonDocumentParser.IntroContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#intro}.
	 * @param ctx the parse tree
	 */
	void exitIntro(CommonDocumentParser.IntroContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#ref}.
	 * @param ctx the parse tree
	 */
	void enterRef(CommonDocumentParser.RefContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#ref}.
	 * @param ctx the parse tree
	 */
	void exitRef(CommonDocumentParser.RefContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#body}.
	 * @param ctx the parse tree
	 */
	void enterBody(CommonDocumentParser.BodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#body}.
	 * @param ctx the parse tree
	 */
	void exitBody(CommonDocumentParser.BodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#farewell}.
	 * @param ctx the parse tree
	 */
	void enterFarewell(CommonDocumentParser.FarewellContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#farewell}.
	 * @param ctx the parse tree
	 */
	void exitFarewell(CommonDocumentParser.FarewellContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#show_details}.
	 * @param ctx the parse tree
	 */
	void enterShow_details(CommonDocumentParser.Show_detailsContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#show_details}.
	 * @param ctx the parse tree
	 */
	void exitShow_details(CommonDocumentParser.Show_detailsContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#drones}.
	 * @param ctx the parse tree
	 */
	void enterDrones(CommonDocumentParser.DronesContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#drones}.
	 * @param ctx the parse tree
	 */
	void exitDrones(CommonDocumentParser.DronesContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#drone}.
	 * @param ctx the parse tree
	 */
	void enterDrone(CommonDocumentParser.DroneContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#drone}.
	 * @param ctx the parse tree
	 */
	void exitDrone(CommonDocumentParser.DroneContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#figures}.
	 * @param ctx the parse tree
	 */
	void enterFigures(CommonDocumentParser.FiguresContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#figures}.
	 * @param ctx the parse tree
	 */
	void exitFigures(CommonDocumentParser.FiguresContext ctx);
	/**
	 * Enter a parse tree produced by {@link CommonDocumentParser#figure}.
	 * @param ctx the parse tree
	 */
	void enterFigure(CommonDocumentParser.FigureContext ctx);
	/**
	 * Exit a parse tree produced by {@link CommonDocumentParser#figure}.
	 * @param ctx the parse tree
	 */
	void exitFigure(CommonDocumentParser.FigureContext ctx);
}
// Generated from /home/gxbirux/dev/sem4pi-2024-2025-sem4pi_2024_2025_g67testestet/shodrone.SP/src/main/antlr/VIPDocument.g4 by ANTLR 4.13.2
package VIPDocument;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link VIPDocumentParser}.
 */
public interface VIPDocumentListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#template}.
	 * @param ctx the parse tree
	 */
	void enterTemplate(VIPDocumentParser.TemplateContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#template}.
	 * @param ctx the parse tree
	 */
	void exitTemplate(VIPDocumentParser.TemplateContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#intro}.
	 * @param ctx the parse tree
	 */
	void enterIntro(VIPDocumentParser.IntroContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#intro}.
	 * @param ctx the parse tree
	 */
	void exitIntro(VIPDocumentParser.IntroContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#ref}.
	 * @param ctx the parse tree
	 */
	void enterRef(VIPDocumentParser.RefContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#ref}.
	 * @param ctx the parse tree
	 */
	void exitRef(VIPDocumentParser.RefContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#body}.
	 * @param ctx the parse tree
	 */
	void enterBody(VIPDocumentParser.BodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#body}.
	 * @param ctx the parse tree
	 */
	void exitBody(VIPDocumentParser.BodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#farewell}.
	 * @param ctx the parse tree
	 */
	void enterFarewell(VIPDocumentParser.FarewellContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#farewell}.
	 * @param ctx the parse tree
	 */
	void exitFarewell(VIPDocumentParser.FarewellContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#show_details}.
	 * @param ctx the parse tree
	 */
	void enterShow_details(VIPDocumentParser.Show_detailsContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#show_details}.
	 * @param ctx the parse tree
	 */
	void exitShow_details(VIPDocumentParser.Show_detailsContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#drones}.
	 * @param ctx the parse tree
	 */
	void enterDrones(VIPDocumentParser.DronesContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#drones}.
	 * @param ctx the parse tree
	 */
	void exitDrones(VIPDocumentParser.DronesContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#drone}.
	 * @param ctx the parse tree
	 */
	void enterDrone(VIPDocumentParser.DroneContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#drone}.
	 * @param ctx the parse tree
	 */
	void exitDrone(VIPDocumentParser.DroneContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#figures}.
	 * @param ctx the parse tree
	 */
	void enterFigures(VIPDocumentParser.FiguresContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#figures}.
	 * @param ctx the parse tree
	 */
	void exitFigures(VIPDocumentParser.FiguresContext ctx);
	/**
	 * Enter a parse tree produced by {@link VIPDocumentParser#figure}.
	 * @param ctx the parse tree
	 */
	void enterFigure(VIPDocumentParser.FigureContext ctx);
	/**
	 * Exit a parse tree produced by {@link VIPDocumentParser#figure}.
	 * @param ctx the parse tree
	 */
	void exitFigure(VIPDocumentParser.FigureContext ctx);
}
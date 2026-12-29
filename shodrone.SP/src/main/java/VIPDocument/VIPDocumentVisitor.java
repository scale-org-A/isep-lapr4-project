// Generated from /home/gxbirux/dev/sem4pi-2024-2025-sem4pi_2024_2025_g67testestet/shodrone.SP/src/main/antlr/VIPDocument.g4 by ANTLR 4.13.2
package VIPDocument;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link VIPDocumentParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface VIPDocumentVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(VIPDocumentParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#intro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntro(VIPDocumentParser.IntroContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#ref}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRef(VIPDocumentParser.RefContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(VIPDocumentParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#farewell}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFarewell(VIPDocumentParser.FarewellContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#show_details}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShow_details(VIPDocumentParser.Show_detailsContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#drones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrones(VIPDocumentParser.DronesContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#drone}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrone(VIPDocumentParser.DroneContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#figures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigures(VIPDocumentParser.FiguresContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPDocumentParser#figure}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigure(VIPDocumentParser.FigureContext ctx);
}
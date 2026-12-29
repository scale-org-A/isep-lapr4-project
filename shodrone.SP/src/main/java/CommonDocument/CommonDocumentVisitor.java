// Generated from /home/gxbirux/Documents/dev/lapr4/shodrone.SP/src/main/antlr/CommonDocument.g4 by ANTLR 4.13.2
package CommonDocument;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CommonDocumentParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CommonDocumentVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(CommonDocumentParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#intro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntro(CommonDocumentParser.IntroContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#ref}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRef(CommonDocumentParser.RefContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(CommonDocumentParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#farewell}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFarewell(CommonDocumentParser.FarewellContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#show_details}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShow_details(CommonDocumentParser.Show_detailsContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#drones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrones(CommonDocumentParser.DronesContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#drone}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrone(CommonDocumentParser.DroneContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#figures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigures(CommonDocumentParser.FiguresContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonDocumentParser#figure}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigure(CommonDocumentParser.FigureContext ctx);
}
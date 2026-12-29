// Generated from /home/gxbirux/Documents/dev/lapr4/shodrone.SP/src/main/antlr/PortugueseDocument.g4 by ANTLR 4.13.2
package PortugueseDocument;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PortugueseDocumentParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PortugueseDocumentVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(PortugueseDocumentParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#intro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntro(PortugueseDocumentParser.IntroContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#ref}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRef(PortugueseDocumentParser.RefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(PortugueseDocumentParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#farewell}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFarewell(PortugueseDocumentParser.FarewellContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#show_details}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShow_details(PortugueseDocumentParser.Show_detailsContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#drones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrones(PortugueseDocumentParser.DronesContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#drone}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrone(PortugueseDocumentParser.DroneContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#figures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigures(PortugueseDocumentParser.FiguresContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseDocumentParser#figure}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigure(PortugueseDocumentParser.FigureContext ctx);
}
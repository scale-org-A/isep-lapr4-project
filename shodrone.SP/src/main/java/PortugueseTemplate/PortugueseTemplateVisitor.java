// Generated from /home/gxbirux/Documents/dev/lapr4/shodrone.SP/src/main/antlr/PortugueseTemplate.g4 by ANTLR 4.13.2
package PortugueseTemplate;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PortugueseTemplateParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PortugueseTemplateVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(PortugueseTemplateParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#intro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntro(PortugueseTemplateParser.IntroContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(PortugueseTemplateParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#farewell}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFarewell(PortugueseTemplateParser.FarewellContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#show_details}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShow_details(PortugueseTemplateParser.Show_detailsContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#drones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrones(PortugueseTemplateParser.DronesContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#figures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigures(PortugueseTemplateParser.FiguresContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#company}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompany(PortugueseTemplateParser.CompanyContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#address}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress(PortugueseTemplateParser.AddressContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#vat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVat(PortugueseTemplateParser.VatContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#ref}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRef(PortugueseTemplateParser.RefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#proposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposal(PortugueseTemplateParser.ProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#date}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDate(PortugueseTemplateParser.DateContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#url}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUrl(PortugueseTemplateParser.UrlContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#price}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrice(PortugueseTemplateParser.PriceContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#crm_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrm_name(PortugueseTemplateParser.Crm_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#duration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDuration(PortugueseTemplateParser.DurationContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#drone_model}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrone_model(PortugueseTemplateParser.Drone_modelContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#units}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnits(PortugueseTemplateParser.UnitsContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#position}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPosition(PortugueseTemplateParser.PositionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#description}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescription(PortugueseTemplateParser.DescriptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#time}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTime(PortugueseTemplateParser.TimeContext ctx);
	/**
	 * Visit a parse tree produced by {@link PortugueseTemplateParser#address2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress2(PortugueseTemplateParser.Address2Context ctx);
}
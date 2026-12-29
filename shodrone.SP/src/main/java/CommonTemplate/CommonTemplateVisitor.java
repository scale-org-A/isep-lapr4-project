// Generated from /home/gxbirux/Documents/dev/lapr4/shodrone.SP/src/main/antlr/CommonTemplate.g4 by ANTLR 4.13.2
package CommonTemplate;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CommonTemplateParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CommonTemplateVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(CommonTemplateParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#intro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntro(CommonTemplateParser.IntroContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(CommonTemplateParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#farewell}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFarewell(CommonTemplateParser.FarewellContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#show_details}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShow_details(CommonTemplateParser.Show_detailsContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#drones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrones(CommonTemplateParser.DronesContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#figures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigures(CommonTemplateParser.FiguresContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#company}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompany(CommonTemplateParser.CompanyContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#address}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress(CommonTemplateParser.AddressContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#vat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVat(CommonTemplateParser.VatContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#ref}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRef(CommonTemplateParser.RefContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#proposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposal(CommonTemplateParser.ProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#date}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDate(CommonTemplateParser.DateContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#url}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUrl(CommonTemplateParser.UrlContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#price}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrice(CommonTemplateParser.PriceContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#crm_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrm_name(CommonTemplateParser.Crm_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#duration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDuration(CommonTemplateParser.DurationContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#drone_model}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrone_model(CommonTemplateParser.Drone_modelContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#units}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnits(CommonTemplateParser.UnitsContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#position}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPosition(CommonTemplateParser.PositionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#description}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescription(CommonTemplateParser.DescriptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#time}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTime(CommonTemplateParser.TimeContext ctx);
	/**
	 * Visit a parse tree produced by {@link CommonTemplateParser#address2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress2(CommonTemplateParser.Address2Context ctx);
}
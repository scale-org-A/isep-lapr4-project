// Generated from /home/gxbirux/dev/sem4pi-2024-2025-sem4pi_2024_2025_g67testestet/shodrone.SP/src/main/antlr/VIPTemplate.g4 by ANTLR 4.13.2
package VIPTemplate;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link VIPTemplateParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface VIPTemplateVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(VIPTemplateParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#intro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntro(VIPTemplateParser.IntroContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(VIPTemplateParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#farewell}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFarewell(VIPTemplateParser.FarewellContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#show_details}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShow_details(VIPTemplateParser.Show_detailsContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#drones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrones(VIPTemplateParser.DronesContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#figures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigures(VIPTemplateParser.FiguresContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#company}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompany(VIPTemplateParser.CompanyContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#address}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress(VIPTemplateParser.AddressContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#vat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVat(VIPTemplateParser.VatContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#ref}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRef(VIPTemplateParser.RefContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#proposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposal(VIPTemplateParser.ProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#date}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDate(VIPTemplateParser.DateContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#url}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUrl(VIPTemplateParser.UrlContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#price}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrice(VIPTemplateParser.PriceContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#crm_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCrm_name(VIPTemplateParser.Crm_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#duration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDuration(VIPTemplateParser.DurationContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#drone_model}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrone_model(VIPTemplateParser.Drone_modelContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#units}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnits(VIPTemplateParser.UnitsContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#position}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPosition(VIPTemplateParser.PositionContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#description}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescription(VIPTemplateParser.DescriptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#time}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTime(VIPTemplateParser.TimeContext ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#address2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress2(VIPTemplateParser.Address2Context ctx);
	/**
	 * Visit a parse tree produced by {@link VIPTemplateParser#customer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCustomer(VIPTemplateParser.CustomerContext ctx);
}
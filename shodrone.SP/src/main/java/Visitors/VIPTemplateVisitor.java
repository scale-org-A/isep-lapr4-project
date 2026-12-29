package Visitors;

import VIPTemplate.VIPTemplateBaseVisitor;
import VIPTemplate.VIPTemplateParser;
import org.antlr.v4.runtime.TokenStreamRewriter;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.showproposal.domain.FigureSP;
import shodrone.base.showproposal.domain.ShowProposal;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class VIPTemplateVisitor extends VIPTemplateBaseVisitor<Void> {

    private final ShowProposal proposal;
    private final TokenStreamRewriter rewriter;
    private final String address = "Avenida dos Aliados, Porto, Porto, 4405-905, Portugal ";
    private final String company = "Companhia lda";
    private final String VAT = "PT123456789";


    public VIPTemplateVisitor(TokenStreamRewriter rewriter, ShowProposal proposal) {
        this.rewriter = rewriter;
        this.proposal = proposal;
    }

    public static String formatDate(Date date) {
        final var dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return dateFormat.format(date);
    }

    public static String formatTime(Date date) {
        final var timeFormat = new SimpleDateFormat("HH:mm");
        return timeFormat.format(date);
    }


    @Override
    public Void visitCompany(VIPTemplateParser.CompanyContext ctx) {
        var replacement = "STARTNAME "+ company+ " ENDNAME ";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitCustomer(VIPTemplateParser.CustomerContext ctx) {
        var replacement= "STARTNAME " + proposal.getShowRequest().getCustomer().getCustomerName().toString() + " ENDNAME";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitAddress(VIPTemplateParser.AddressContext ctx) {
        var replacement = "STARTADDRESS " + address + "ENDADDRESS";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitVat(VIPTemplateParser.VatContext ctx) {
        var replacement = "STARTVAT " + VAT + " ENDVAT" ;
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitProposal(VIPTemplateParser.ProposalContext ctx) {
        var replacement = "STARTREF " + proposal.getId().toString() + " ENDREF";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitDate(VIPTemplateParser.DateContext ctx) {
        var replacement = "STARTDATE " + formatDate(proposal.getShowRequest().getDate().getDate()) + " ENDDATE";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitUrl(VIPTemplateParser.UrlContext ctx) {
        var replacement = "STARTURL " + proposal.getVideoPath() + " ENDURL";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }


    @Override
    public Void visitTime(VIPTemplateParser.TimeContext ctx) {
        var replacement = "STARTTIME " + formatTime(proposal.getShowRequest().getDate().getDate()) +" ENDTIME";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitPrice(VIPTemplateParser.PriceContext ctx) {
        var replacement = "STARTPRICE " + proposal.getInsurance().getInsuranceAmount() + " ENDPRICE";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitCrm_name(VIPTemplateParser.Crm_nameContext ctx) {
        var replacement = "STARTNAME " + proposal.getCreator().name().toString() +" ENDNAME";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitDuration(VIPTemplateParser.DurationContext ctx) {
        String replacement = "STARTNUMBER " + (int)proposal.getShowRequest().getDuration().asMinutes() + " ENDNUMBER";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }

    @Override
    public Void visitAddress2(VIPTemplateParser.Address2Context ctx) {
        String replacement = "STARTADDRESS " + proposal.getShowRequest().getPlace().getPlace().toString() + " ENDADDRESS";
        rewriter.replace(ctx.start, ctx.stop, replacement);
        return null;
    }


    @Override
    public Void visitDrones(VIPTemplateParser.DronesContext ctx) {

        StringBuilder dronesText = new StringBuilder("#List of used drones\n");

        for (Map.Entry<DroneModel, Integer> entry : proposal.getDroneModels().getDroneModels().entrySet()) {
            String droneModel = entry.getKey().toString();
            Integer quantity = entry.getValue();

            String model = "STARTMODEL " + droneModel + " ENDMODEL";
            String quantityStr = "STARTNUMBER " + quantity + " ENDNUMBER";

            dronesText.append(model).append(" – ").append(quantityStr).append(" units.\n");
        }
        if (dronesText.length() > 0) {
            dronesText.setLength(dronesText.length() - 1);
        }

        rewriter.replace(ctx.start, ctx.stop, dronesText.toString());

        return null;
    }

    @Override
    public Void visitFigures(VIPTemplateParser.FiguresContext ctx) {

        StringBuilder figuresText = new StringBuilder("#List of figures");

        int position = 1;
        for (FigureSP figureSP : proposal.figureSequence()) {
            var figure = figureSP.getFigure();
            var figureCode = "STARTFIGCODE " + position + " ENDFIGCODE";
            var description = "STARTNAME " + figure.getDescription().getDescription() + " ENDNAME";

            figuresText.append("\n").append(figureCode).append(" - ").append(description);
            position++;
        }

        rewriter.replace(ctx.start, ctx.stop, figuresText);
        return null;
    }
}

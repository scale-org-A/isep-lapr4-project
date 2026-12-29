package Visitors;

import PortugueseDocument.PortugueseDocumentBaseVisitor;
import PortugueseDocument.PortugueseDocumentParser;

import java.util.ArrayList;
import java.util.List;

public class PortugueseDocumentVisitor extends PortugueseDocumentBaseVisitor<String> {

    private final List<String> warnings = new ArrayList<>();
    public List<String> getWarnings() {
        return warnings;
    }

    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    @Override
    public String visitTemplate(PortugueseDocumentParser.TemplateContext ctx) {
        return visit(ctx.intro()) + "\n\n" +
                visit(ctx.ref()) + "\n\n" +
                visit(ctx.body()) + "\n\n" +
                visit(ctx.farewell()) + "\n\n" +
                "[page break]\n\n" +
                visit(ctx.show_details()) + "\n\n" +
                visit(ctx.drones()) + "\n\n" +
                visit(ctx.figures());
    }

    @Override
    public String visitIntro(PortugueseDocumentParser.IntroContext ctx) {
        String raw = ctx.getText();
        if (!raw.contains("STARTNAME")) {
            warnings.add(RED + "❌ Missing name in intro section." + RESET);
            return RED + "[Error: Missing name in intro]" + RESET;
        }

        final var sb = new StringBuilder();
        for (var child : ctx.children) {
            sb.append(cleanToken(child.getText()));
        }

        return sb.toString().replaceAll("\n ", "\n").trim();
    }

    @Override
    public String visitRef(PortugueseDocumentParser.RefContext ctx) {
        String raw = ctx.getText();
        if (!raw.contains("STARTREF")) {
            warnings.add(RED + "❌ Missing reference code in ref section." + RESET);
            return RED + "[Error: Missing reference code]" + RESET;
        }

        final var sb = new StringBuilder();
        for (var child : ctx.children) {
            sb.append(cleanToken(child.getText()));
        }

        return sb.toString().replaceAll("\n ", "\n").trim();
    }

    @Override
    public String visitBody(PortugueseDocumentParser.BodyContext ctx) {
        String raw = ctx.getText();
        if (!raw.contains("STARTURL")) {
            warnings.add(RED + "❌ Missing URL in body section." + RESET);
            return RED + "[Error: Missing URL]" + RESET;
        }

        final var sb = new StringBuilder();
        for (var child : ctx.children) {
            sb.append(cleanToken(child.getText()));
        }

        return sb.toString().replaceAll("\n ", "\n").trim();
    }

    @Override
    public String visitFarewell(PortugueseDocumentParser.FarewellContext ctx) {
        String raw = ctx.getText();
        if (!raw.contains("STARTNAME")) {
            warnings.add(RED + "❌ Missing name in farewell section." + RESET);
            return RED + "[Error: Missing name in farewell]" + RESET;
        }

        final var sb = new StringBuilder();
        for (var child : ctx.children) {
            sb.append(cleanToken(child.getText()));
        }

        return sb.toString().replaceAll("\n ", "\n").trim();
    }

    @Override
    public String visitShow_details(PortugueseDocumentParser.Show_detailsContext ctx) {
        String raw = ctx.getText();
        if (!raw.contains("STARTADDRESS")) {
            warnings.add(RED + "❌ Missing address in show details section." + RESET);
            return RED + "[Error: Missing address]" + RESET;
        }

        final var sb = new StringBuilder();
        for (var child : ctx.children) {
            sb.append(cleanToken(child.getText()));
        }

        return sb.toString().replaceAll("\n ", "\n").trim();
    }

    @Override
    public String visitDrones(PortugueseDocumentParser.DronesContext ctx) {
        String raw = ctx.getText();
        if (!raw.contains("STARTMODEL")) {
            warnings.add(RED + "❌ Missing drone model in drones section." + RESET);
            return RED + "[Error: Missing drone models]" + RESET;
        }

        final var sb = new StringBuilder();
        for (var child : ctx.children) {
            sb.append(cleanToken(child.getText()));
        }

        return sb.toString().replaceAll("\n ", "\n").trim();
    }

    @Override
    public String visitFigures(PortugueseDocumentParser.FiguresContext ctx) {
        String raw = ctx.getText();
        if (!raw.matches(".*STARTFIGCODE\\s*\\d+\\s*ENDFIGCODE.*")) {
            warnings.add(RED + "❌ Missing figure code in figures section." + RESET);
            return RED + "[Error: Missing figure code]" + RESET;
        }

        final var sb = new StringBuilder();
        for (var child : ctx.children) {
            sb.append(cleanToken(child.getText()));
        }

        return sb.toString().replaceAll("\n ", "\n").trim();
    }

    private String cleanToken(String token) {
        return token.replaceAll("START\\w+\\s*", " ")
                .replaceAll("\\s*END\\w+", " ")
                .replaceAll(" +", " ");
    }
}

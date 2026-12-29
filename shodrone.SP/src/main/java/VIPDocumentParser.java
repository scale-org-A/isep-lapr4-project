import PortugueseDocument.PortugueseDocumentLexer;
import PortugueseTemplate.PortugueseTemplateLexer;
import PortugueseTemplate.PortugueseTemplateParser;
import VIPDocument.VIPDocumentLexer;
import VIPTemplate.VIPTemplateLexer;
import VIPTemplate.VIPTemplateParser;
import Visitors.PortugueseDocumentVisitor;
import Visitors.PortugueseTemplateVisitor;
import Visitors.VIPDocumentVisitor;
import Visitors.VIPTemplateVisitor;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.TokenStreamRewriter;
import org.antlr.v4.runtime.tree.ParseTree;
import shodrone.base.proposaltemplate.application.parser.ProposalDocumentParser;
import shodrone.base.showproposal.domain.ShowProposal;

public class VIPDocumentParser implements ProposalDocumentParser {
    @Override
    public String generateProposalDocument(ShowProposal proposal, String template) {
        CharStream input = CharStreams.fromString(template);
        VIPTemplateLexer lexer = new VIPTemplateLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        VIPTemplateParser parser = new VIPTemplateParser(tokens);
        TokenStreamRewriter rewriter = new TokenStreamRewriter(tokens);
        ParseTree tree = parser.template();
        VIPTemplateVisitor visitor = new VIPTemplateVisitor (rewriter, proposal);
        visitor.visit(tree);
        return rewriter.getText();

    }

    @Override
    public String validateDocument(String document) {
        CharStream input = CharStreams.fromString(document);
        VIPDocumentLexer lexer = new VIPDocumentLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        VIPDocument.VIPDocumentParser parser = new VIPDocument.VIPDocumentParser(tokens);
        ParseTree tree = parser.template();
        VIPDocumentVisitor visitor = new VIPDocumentVisitor();
        return visitor.visit(tree);
    }

    @Override
    public String getSupportedTemplateType() {
        return "VIP";
    }
}

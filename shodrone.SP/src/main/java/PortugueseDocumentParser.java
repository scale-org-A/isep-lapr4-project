
import PortugueseDocument.PortugueseDocumentLexer;
import PortugueseTemplate.PortugueseTemplateLexer;
import PortugueseTemplate.PortugueseTemplateParser;
import Visitors.PortugueseDocumentVisitor;
import Visitors.PortugueseTemplateVisitor;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.TokenStreamRewriter;
import org.antlr.v4.runtime.tree.ParseTree;
import shodrone.base.proposaltemplate.application.parser.ProposalDocumentParser;
import shodrone.base.showproposal.domain.ShowProposal;


public class PortugueseDocumentParser implements ProposalDocumentParser {


    @Override
    public String generateProposalDocument(ShowProposal proposal, String template) {
        CharStream input = CharStreams.fromString(template);
        PortugueseTemplateLexer lexer = new PortugueseTemplateLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        PortugueseTemplateParser parser = new PortugueseTemplateParser(tokens);
        TokenStreamRewriter rewriter = new TokenStreamRewriter(tokens);
        ParseTree tree = parser.template();
        PortugueseTemplateVisitor visitor = new PortugueseTemplateVisitor (rewriter, proposal);
        visitor.visit(tree);
        return rewriter.getText();

    }

    @Override
    public String validateDocument(String document) {
        CharStream input = CharStreams.fromString(document);
        PortugueseDocumentLexer lexer = new PortugueseDocumentLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        PortugueseDocument.PortugueseDocumentParser parser = new PortugueseDocument.PortugueseDocumentParser(tokens);
        ParseTree tree = parser.template();
        PortugueseDocumentVisitor visitor = new PortugueseDocumentVisitor();
        return visitor.visit(tree);
    }

    @Override
    public String getSupportedTemplateType() {
        return "PORTUGUESE";
    }
}

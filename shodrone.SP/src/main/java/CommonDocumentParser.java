import CommonDocument.CommonDocumentLexer;
import CommonTemplate.CommonTemplateLexer;
import CommonTemplate.CommonTemplateParser;
import Visitors.CommonDocumentVisitor;
import Visitors.CommonTemplateVisitor;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.TokenStreamRewriter;
import org.antlr.v4.runtime.tree.ParseTree;
import shodrone.base.proposaltemplate.application.parser.ProposalDocumentParser;
import shodrone.base.showproposal.domain.ShowProposal;

public class CommonDocumentParser implements ProposalDocumentParser {
    @Override
    public String getSupportedTemplateType() {
        return "COMMON";
    }

    @Override
    public String generateProposalDocument(ShowProposal proposal, String template) {
        CharStream input = CharStreams.fromString(template);
        CommonTemplateLexer lexer = new CommonTemplateLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        CommonTemplateParser parser = new CommonTemplateParser(tokens);
        TokenStreamRewriter rewriter = new TokenStreamRewriter(tokens);
        ParseTree tree = parser.template();
        CommonTemplateVisitor visitor = new CommonTemplateVisitor(rewriter, proposal);
        visitor.visit(tree);
        return rewriter.getText();

    }

    @Override
    public String validateDocument(String document) {
        CharStream input = CharStreams.fromString(document);
        CommonDocumentLexer lexer = new CommonDocumentLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        CommonDocument.CommonDocumentParser parser = new CommonDocument.CommonDocumentParser(tokens);
        ParseTree tree = parser.template();
        CommonDocumentVisitor visitor = new CommonDocumentVisitor();
        return visitor.visit(tree);
    }
}

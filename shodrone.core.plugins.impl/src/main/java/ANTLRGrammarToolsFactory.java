import dsl.DSLValidatorParser;
import shodrone.base.dsl.application.parser.DSLValidator;
import shodrone.base.infrastructure.persistence.grammar.GrammarToolFactory;
import shodrone.base.proposaltemplate.application.parser.ProposalDocumentParser;
import shodrone.base.show_generation.generator.ShowGenerator;
import show_generation.ShowGenerationService;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ANTLRGrammarToolsFactory implements GrammarToolFactory {

    private final Map<String, ProposalDocumentParser> parsers;

    private final DSLValidatorParser dslParser;
    private final ShowGenerationService showGenerator;

    public ANTLRGrammarToolsFactory() {
        this.parsers = new HashMap<>();
        dslParser = new DSLValidatorParser();
        showGenerator = new ShowGenerationService();
        initializeParsers();
    }

    private void initializeParsers() {
        final var englishParser = new CommonDocumentParser();
        final var portugueseParser = new PortugueseDocumentParser();
        final var vipParser = new VIPDocumentParser();

        parsers.put(englishParser.getSupportedTemplateType(), englishParser);
        parsers.put(portugueseParser.getSupportedTemplateType(), portugueseParser);
        parsers.put(vipParser.getSupportedTemplateType(), vipParser);



    }

    @Override
    public ProposalDocumentParser proposalTemplateParserService(String templateType) {
        ProposalDocumentParser parser = parsers.get(templateType);
        if (parser == null) {
            throw new IllegalArgumentException("Unsupported template type: " + templateType);
        }

        return parser;
    }

    @Override
    public Set<String> getSupportedTemplateTypes() {
        return new HashSet<>(parsers.keySet());
    }


    @Override
    public DSLValidator getDSLValidator() {return dslParser;}

    @Override
    public ShowGenerator getShowGenerator() {
        return showGenerator;
    }


}

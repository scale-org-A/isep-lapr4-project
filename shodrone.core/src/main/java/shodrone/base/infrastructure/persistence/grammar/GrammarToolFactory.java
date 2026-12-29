package shodrone.base.infrastructure.persistence.grammar;

import shodrone.base.dsl.application.parser.DSLValidator;
import shodrone.base.proposaltemplate.application.parser.ProposalDocumentParser;
import shodrone.base.show_generation.generator.ShowGenerator;

import java.util.Set;

/**
 * GrammarToolFactory
 */
public interface GrammarToolFactory {

    ProposalDocumentParser proposalTemplateParserService(String templateType);

    Set<String> getSupportedTemplateTypes();

    DSLValidator getDSLValidator();

    ShowGenerator getShowGenerator();
}
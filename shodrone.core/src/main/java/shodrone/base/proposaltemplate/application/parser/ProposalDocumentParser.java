package shodrone.base.proposaltemplate.application.parser;

import shodrone.base.showproposal.domain.ShowProposal;

public interface ProposalDocumentParser {

    String generateProposalDocument(ShowProposal proposal, String template);

    String validateDocument(String document);

    String getSupportedTemplateType();

}

package shodrone.base.proposaltemplate.application.controller;

import shodrone.base.proposaltemplate.application.service.GenerateAndValidateDocumentService;
import shodrone.base.showproposal.domain.ShowProposal;

public class GenerateAndValidateDocumentController {

    private final GenerateAndValidateDocumentService service;

    public GenerateAndValidateDocumentController() {
        this.service = new GenerateAndValidateDocumentService();
    }

    public Iterable<ShowProposal> findAllShowProposalsDraft() {
        return this.service.findAllShowProposalDraft();
    }

    public void generateAndValidateDocument(ShowProposal proposal) {
         service.generateAndValidateDocument(proposal);
    }
}

package shodrone.base.proposaltemplate.application.service;

import eapli.framework.domain.repositories.TransactionalContext;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.infrastructure.persistence.grammar.GrammarContext;
import shodrone.base.showproposal.domain.ProposalDocument;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showproposal.repositories.ShowProposalRepository;

public class GenerateAndValidateDocumentService {

    private final TransactionalContext txCtx;
    private final ShowProposalRepository showProposalRepository;


    public GenerateAndValidateDocumentService() {
        this.txCtx = PersistenceContext.repositories().newTransactionalContext();
        this.showProposalRepository = PersistenceContext.repositories().showProposals(txCtx);
    }
    
    public Iterable<ShowProposal> findAllShowProposalDraft() {
        var status= ShowProposalStatus.DRAFT;
       return this.showProposalRepository.findByStatus(status);
    }

    public void generateAndValidateDocument(ShowProposal proposal) {

        txCtx.beginTransaction();
        try {
            var plugin = proposal.getTemplate().getPlugin();
            var template = proposal.getTemplate().getContent().getContent();
            var templateReplaced = GrammarContext.grammarTools().proposalTemplateParserService(plugin).generateProposalDocument(proposal, template);
            var document = GrammarContext.grammarTools().proposalTemplateParserService(plugin).validateDocument(templateReplaced);
            var proposalDocument = new ProposalDocument(document);
            proposal.saveDocument(proposalDocument);
            this.showProposalRepository.save(proposal);
            txCtx.commit();
        } catch (Exception e) {
            txCtx.rollback();
            throw new RuntimeException("Error generating and saving proposal document: " + e.getMessage(), e);
        }
    }

}

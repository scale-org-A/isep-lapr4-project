package shodrone.base.showproposal.application.controller;

import eapli.framework.domain.repositories.TransactionalContext;
import shodrone.base.infrastructure.EmailService;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showproposal.domain.TestStatus;
import shodrone.base.showproposal.repositories.ShowProposalRepository;

import java.time.LocalDate;

public class SendProposalToCustomerController {

    private ShowProposalRepository repo;
    private final TransactionalContext txCtx;
    private final EmailService emailService;


    public SendProposalToCustomerController() {
        this.txCtx = PersistenceContext.repositories().newTransactionalContext();
        this.repo = PersistenceContext.repositories().showProposals(txCtx);
        this.emailService = new EmailService();
    }
    public Iterable<ShowProposal> findAllShowProposals() {
        return this.repo.findByStatus(ShowProposalStatus.DRAFT);
    }

    public void updateProposalDocument(ShowProposal proposal) {
        txCtx.beginTransaction();
        proposal.getDocument().changeStatus();
        proposal.getDocument().updateSentDate(LocalDate.now());
        this.repo.save(proposal);
        txCtx.commit();
    }

    public boolean checkIfTested(ShowProposal proposal) {
        return proposal.getTestStatus() == TestStatus.TESTED_SUCCESSFUL;
    }

    public boolean sendEmail(String email, String content) {
        return this.emailService.sendEmail(email, "Show Proposal Document", content);
    }

}

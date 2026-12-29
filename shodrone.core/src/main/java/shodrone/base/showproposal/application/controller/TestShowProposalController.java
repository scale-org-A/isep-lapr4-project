package shodrone.base.showproposal.application.controller;

import shodrone.base.showproposal.application.services.TestShowProposalService;
import shodrone.base.showproposal.domain.ShowProposal;

import java.io.File;
import java.util.List;

public class TestShowProposalController {

    private TestShowProposalService service;

    public TestShowProposalController() {
        this.service = new TestShowProposalService();
    }

    public List<ShowProposal> getShowProposalsNotTested() {
        return this.service.getShowProposalsNotTested();
    }

    public boolean testShowProposal(File file) {
        return this.service.testShowProposal(file);

    }

    public void acceptTest(ShowProposal proposal) {
        this.service.acceptTest(proposal);
    }

    public void rejectTest(ShowProposal proposal) {
        this.service.rejectTest(proposal);
    }
}

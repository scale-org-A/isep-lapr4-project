package presentation.showproposal;

import eapli.framework.presentation.console.AbstractUI;
import presentation.utils.Utils;
import shodrone.base.showproposal.application.controller.CRMAcceptProposalController;
import shodrone.base.showproposal.domain.ShowProposalId;

public class CRMAcceptShowProposalUI extends AbstractUI {
    CRMAcceptProposalController crmAcceptProposalController = new CRMAcceptProposalController();

    @Override
    protected boolean doShow() {
        String proposalId = Utils.readLineFromConsole("Enter proposal id: ");
        ShowProposalId showProposalId = new ShowProposalId(proposalId);
        boolean success = crmAcceptProposalController.crmAcceptProposal(showProposalId);
        if (success) {
            System.out.println("Proposal accepted successfully.");
        } else {
            System.out.println("Failed to accept proposal. Please check the proposal ID and try again.");
        }
        return true;
    }

    @Override
    public String headline() {
        return "";
    }
}

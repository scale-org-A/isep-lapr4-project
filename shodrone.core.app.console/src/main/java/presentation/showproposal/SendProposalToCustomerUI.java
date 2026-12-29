package presentation.showproposal;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.showproposal.application.controller.SendProposalToCustomerController;
import shodrone.base.showproposal.domain.ShowProposal;

import java.util.List;
import java.util.Scanner;

public class SendProposalToCustomerUI extends AbstractUI {


    private final SendProposalToCustomerController controller = new SendProposalToCustomerController();

    @Override
    protected boolean doShow() {
        List<ShowProposal> availableProposals;
        try {
            availableProposals = (List<ShowProposal>) controller.findAllShowProposals();
        } catch (Exception e) {
            System.out.println("Error retrieving proposals: " + e.getMessage());
            return false;
        }
        if (availableProposals.isEmpty()) {
            System.out.println("There are no available proposals in DRAFT status.");
            return false;
        }

        final SelectWidget<ShowProposal> proposalSelector = new SelectWidget<>("Select a proposal:", availableProposals);
        proposalSelector.show();
        final ShowProposal selectedProposal = proposalSelector.selectedElement();
        if (selectedProposal == null) {
            System.out.println("No proposal selected. Operation canceled.");
            return false;
        }
        if (selectedProposal.getDocument() == null) {
            System.out.println("No document has been generated for this proposal.");
                System.out.println("Operation canceled.");
                return false;
            }
        var success = controller.checkIfTested(selectedProposal);
        if (success) {

            System.out.println("Document to be sent:\n " + selectedProposal.getDocument().toString());
            System.out.println("Are you sure you want to send this document (y/n)?");
            Scanner scanner = new Scanner(System.in);
            String confirm = scanner.nextLine().trim().toLowerCase();
            if (!confirm.equals("y")) {
                System.out.println("Operation canceled.");
                return false;
            }
            var representatives = selectedProposal.getShowRequest().getCustomer().getRepresentatives();

            for (var rep: representatives) {
                controller.sendEmail(rep.getRepEmail().getRepEmail(), selectedProposal.getDocument().getDocument());
            }

            System.out.println("Document successfully sent to " + selectedProposal.getShowRequest().getCustomer().getCustomerName().toString());
            controller.updateProposalDocument(selectedProposal);
            return true;
        } else {
            System.out.println("Show Proposal has not been tested successfully yet!");
            return false;
        }
    }

    @Override
    public String headline() {
        return "Send Proposal to customer";
    }
}

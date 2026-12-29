package presentation.proposaltemplate;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.proposaltemplate.application.controller.GenerateAndValidateDocumentController;
import shodrone.base.showproposal.domain.ShowProposal;

import java.util.List;
import java.util.Scanner;

public class GenerateAndValidateDocumentUI extends AbstractUI {

    private final GenerateAndValidateDocumentController controller;

    public GenerateAndValidateDocumentUI() {
        this.controller = new GenerateAndValidateDocumentController();
    }
    @Override
    protected boolean doShow() {

        Scanner scanner = new Scanner(System.in);

        List<ShowProposal> availableProposals;
        try {
            availableProposals = (List<ShowProposal>) controller.findAllShowProposalsDraft();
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

        controller.generateAndValidateDocument(selectedProposal);
        System.out.println("Proposal Document successfully generated for show proposal:" +
                selectedProposal.getId().toString() +
                " Would like to see the generated proposal document (y/n)?");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("y")) {
            System.out.println(selectedProposal.getDocument().getDocument());
            return false;
        }

        return true;
    }

    @Override
    public String headline() {
        return "Generate and Validate Document";
    }
}


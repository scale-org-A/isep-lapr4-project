package presentation.showproposal;

import eapli.framework.actions.Action;

public class SendProposalToCustomerAction implements Action {
    @Override
    public boolean execute() {
        return new SendProposalToCustomerUI().show();
    }
}

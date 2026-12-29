package presentation.showproposal;

import eapli.framework.actions.Action;

public class AddVideoToProposalAction implements Action {
    @Override
    public boolean execute() {
        return new AddVideoToProposalUI().show();
    }
}

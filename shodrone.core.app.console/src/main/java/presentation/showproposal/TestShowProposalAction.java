package presentation.showproposal;

import eapli.framework.actions.Action;

public class TestShowProposalAction implements Action
{
    @Override
    public boolean execute() {
        return new TestShowProposalUI().show();
    }
}

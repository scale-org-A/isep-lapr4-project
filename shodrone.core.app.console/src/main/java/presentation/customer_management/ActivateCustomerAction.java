package presentation.customer_management;

import eapli.framework.actions.Action;

public class ActivateCustomerAction implements Action {
    @Override
    public boolean execute() {
        return new ActivateCustomerUI().show();
    }
} 
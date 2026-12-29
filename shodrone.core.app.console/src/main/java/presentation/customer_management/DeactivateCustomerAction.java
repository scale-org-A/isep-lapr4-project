package presentation.customer_management;

import eapli.framework.actions.Action;

public class DeactivateCustomerAction implements Action {
    @Override
    public boolean execute() {
        return new DeactivateCustomerUI().show();
    }
} 
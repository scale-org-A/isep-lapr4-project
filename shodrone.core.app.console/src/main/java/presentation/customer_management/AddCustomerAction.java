package presentation.customer_management;

import eapli.framework.actions.Action;

public class AddCustomerAction implements Action {
    @Override
    public boolean execute() {
        return new AddCustomerUI().show();
    }
}

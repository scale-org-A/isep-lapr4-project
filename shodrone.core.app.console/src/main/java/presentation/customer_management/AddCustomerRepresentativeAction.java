package presentation.customer_management;

import eapli.framework.actions.Action;

public class AddCustomerRepresentativeAction implements Action {
    @Override
    public boolean execute() {
        return new AddCustomerRepresentativeUI().doShow();
    }
}

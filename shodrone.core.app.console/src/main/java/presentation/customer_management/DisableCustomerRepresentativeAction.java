package presentation.customer_management;

import eapli.framework.actions.Action;

public class DisableCustomerRepresentativeAction implements Action {
    @Override
    public boolean execute() {
        return new DisableCustomerRepresentativeUI().show();
    }
}
    
package presentation.customer_management;

import eapli.framework.actions.Action;

public class EditCustomerRepresentativeAction implements Action {
    @Override
    public boolean execute() {
        return new EditCustomerRepresentativeUI().show();
    }
} 
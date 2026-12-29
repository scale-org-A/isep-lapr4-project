package presentation.customer_management;

import eapli.framework.actions.Action;

public class ListCustomersAction implements Action {
    @Override
    public boolean execute() {
        return new ListCustomersUI().show();
    }
} 
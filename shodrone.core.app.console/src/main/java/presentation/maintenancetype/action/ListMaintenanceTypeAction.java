package presentation.maintenancetype.action;

import eapli.framework.actions.Action;
import presentation.maintenancetype.ui.ListMaintenanceTypeUI;

public class ListMaintenanceTypeAction implements Action {
    @Override
    public boolean execute() {
        return new ListMaintenanceTypeUI().show();
    }
}

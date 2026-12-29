package presentation.maintenancetype.action;

import eapli.framework.actions.Action;
import presentation.maintenancetype.ui.AddMaintenanceTypeUI;

public class AddMaintenanceTypeAction implements Action {
    @Override
    public boolean execute() {
        return new AddMaintenanceTypeUI().show();
    }
}

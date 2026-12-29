package presentation.maintenancetype.action;

import eapli.framework.actions.Action;
import presentation.maintenancetype.ui.EditMaintenanceTypeUI;

public class EditMaintenanceTypeAction implements Action {
    @Override
    public boolean execute() {
        return new EditMaintenanceTypeUI().show();
    }
}

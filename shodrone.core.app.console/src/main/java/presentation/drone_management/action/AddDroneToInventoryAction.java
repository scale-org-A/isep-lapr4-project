package presentation.drone_management.action;

import eapli.framework.actions.Action;
import presentation.drone_management.ui.AddDroneToInventoryUI;

public class AddDroneToInventoryAction implements Action {
    @Override
    public boolean execute() {
        return new AddDroneToInventoryUI().show();
    }
}

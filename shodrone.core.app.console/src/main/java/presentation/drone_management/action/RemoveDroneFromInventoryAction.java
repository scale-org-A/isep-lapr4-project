package presentation.drone_management.action;

import eapli.framework.actions.Action;
import presentation.drone_management.ui.RemoveDroneFromInventoryUI;

public class RemoveDroneFromInventoryAction implements Action {
    @Override
    public boolean execute() {
        return new RemoveDroneFromInventoryUI().show();
    }
}

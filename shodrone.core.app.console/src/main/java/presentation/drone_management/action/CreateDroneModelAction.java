package presentation.drone_management.action;

import eapli.framework.actions.Action;
import presentation.drone_management.ui.CreateDroneModelUI;

public class CreateDroneModelAction implements Action {
    @Override
    public boolean execute() {
        return new CreateDroneModelUI().show();
    }
}

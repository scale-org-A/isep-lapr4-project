package presentation.drone_management.action;

import eapli.framework.actions.Action;
import presentation.drone_management.ui.ListDronesFromInventoryUI;

public class ListDronesFromInventoryAction implements Action {
    @Override
    public boolean execute(){
        return new ListDronesFromInventoryUI().show();
    }
}

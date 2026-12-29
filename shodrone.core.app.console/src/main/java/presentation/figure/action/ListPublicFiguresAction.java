package presentation.figure.action;

import eapli.framework.actions.Action;
import presentation.figure.ui.ListPublicFiguresUI;

public class ListPublicFiguresAction implements Action {

    @Override
    public boolean execute() {
        return new ListPublicFiguresUI().show();
    }
}

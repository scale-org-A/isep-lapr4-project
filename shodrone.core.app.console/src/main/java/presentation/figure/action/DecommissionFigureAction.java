package presentation.figure.action;

import eapli.framework.actions.Action;
import presentation.figure.ui.DecommissionFigureUI;
import presentation.figure.ui.ListPublicFiguresUI;

public class DecommissionFigureAction implements Action {

    @Override
    public boolean execute() {
        return new DecommissionFigureUI().show();
    }
}

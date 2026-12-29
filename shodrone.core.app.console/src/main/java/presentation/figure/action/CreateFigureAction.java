package presentation.figure.action;

import eapli.framework.actions.Action;
import presentation.figure.ui.CreateFigureUI;
import presentation.figure.ui.SearchFigureUI;

public class CreateFigureAction  implements Action {

    @Override
    public boolean execute() {return new CreateFigureUI().show();
    }
}

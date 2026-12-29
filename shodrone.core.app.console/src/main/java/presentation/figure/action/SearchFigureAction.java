package presentation.figure.action;

import eapli.framework.actions.Action;
import presentation.figure.ui.SearchFigureUI;

public class SearchFigureAction implements Action {

    @Override
    public boolean execute() {return new SearchFigureUI().show();
    }
}


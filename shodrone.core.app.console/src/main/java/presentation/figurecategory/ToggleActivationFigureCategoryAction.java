package presentation.figurecategory;

import eapli.framework.actions.Action;

public class ToggleActivationFigureCategoryAction implements Action {
    @Override
    public boolean execute() {
        return new ToggleActivationFigureCategoryUI().show();
    }
}

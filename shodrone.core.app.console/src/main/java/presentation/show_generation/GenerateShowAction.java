package presentation.show_generation;

import eapli.framework.actions.Action;

public class GenerateShowAction implements Action {

    @Override
    public boolean execute() {
        return new GenerateShowUI().doShow();
    }
}

package presentation.proposaltemplate;

import eapli.framework.actions.Action;

public class GenerateAndValidateDocumentAction implements Action {

        @Override
        public boolean execute() {return new GenerateAndValidateDocumentUI().doShow();
        }
}

package presentation.programminglanguage;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import eapli.framework.presentation.console.SelectWidget;
import presentation.utils.Utils;
import shodrone.base.programminglanguage.application.ValidateProgrammingLanguageController;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;

import java.io.IOException;
import java.util.List;

public class ValidateProgrammingLanguageUI extends AbstractUI {
    private final ValidateProgrammingLanguageController controller = new ValidateProgrammingLanguageController();
    @Override
    protected boolean doShow() {
        SelectWidget<ProgrammingLanguage> selectWidget = new SelectWidget<>(
                "Select a programming language for the validation",
                this.controller.getAllProgrammingLanguages());
        selectWidget.show();
        final ProgrammingLanguage selectedLanguage = selectWidget.selectedElement();
        if (selectedLanguage == null) {
            System.out.println("No programming language selected.");
            return true;
        }
        String path = Utils.readLineFromConsole("Please insert the path to the file to validate: ");
        try {
            List<String> errors = controller.validateDroneLanguage(selectedLanguage.getLanguageID(), path);
            if (errors == null) {
                System.out.println("An error occurred while validating the programming language.");
            }
            if (errors.isEmpty()) {
                System.out.println("The given file is valid.");
            } else {
                System.out.println("The given file is not valid.");
                ListWidget<String> listWidget = new ListWidget<>("Errors Found",errors);
                listWidget.show();
            }
        } catch (IOException e) {
            System.out.println("An error occurred while validating the programming language: " + e.getMessage());
            return false;
        }
        return true;
    }

    @Override
    public String headline() {
        return "Validate Programming Language File";
    }
}

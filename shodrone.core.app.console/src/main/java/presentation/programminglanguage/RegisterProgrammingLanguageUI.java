package presentation.programminglanguage;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.presentation.console.AbstractUI;
import presentation.utils.Utils;
import shodrone.base.programminglanguage.application.RegisterProgrammingLanguageController;
import shodrone.base.programminglanguage.domain.LanguageVersion;
import shodrone.base.utils.FQClassName;

public class RegisterProgrammingLanguageUI extends AbstractUI {
    private final RegisterProgrammingLanguageController controller = new RegisterProgrammingLanguageController();
    @Override
    protected boolean doShow() {
        String name = Utils.readLineFromConsole("Input the programming language name");
        Designation languageName = Designation.valueOf(name);
        int version = Utils.readIntegerFromConsole("Input the programming language version");
        LanguageVersion languageVersion = new LanguageVersion(version);
        String handler = Utils.readLineFromConsole("Input the programming language Fully Qualified Class Name (FQCN)");
        FQClassName fqClassName = FQClassName.valueOf(handler);
        controller.registerProgrammingLanguage(languageName, languageVersion, fqClassName);
        return true;
    }

    @Override
    public String headline() {
        return "Register Programming Language";
    }
}

package bootstrappers.demo;

import eapli.framework.actions.Action;
import eapli.framework.general.domain.model.Designation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.programminglanguage.application.ProgrammingLanguagePlugin;
import shodrone.base.programminglanguage.domain.LanguageVersion;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;
import shodrone.base.utils.FQClassName;


public class ProgrammingLanguageBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(ProgrammingLanguageBootstrapper.class);

    @Override
    public boolean execute() {
        createProgrammingLanguage("DroneLanguage", 1, "validation.ValidatorDroneProgram");
        createProgrammingLanguage("DroneLanguage2", 2, "validation.ValidatorDroneProgram");
        
        LOGGER.info("Bootstrapped programming languages");
        return true;
    }

    private void createProgrammingLanguage(String name, int version, String className) {
        try {
            Designation languageName=Designation.valueOf(name);
            LanguageVersion languageVersion=new LanguageVersion(version);
            FQClassName handler = FQClassName.valueOf(className);
            ProgrammingLanguage programmingLanguage=new ProgrammingLanguage(languageName, languageVersion, handler);
            ProgrammingLanguagePlugin a = programmingLanguage.buildValidator();
            System.out.println(a.getProgrammingLanguageDetails());
            ProgrammingLanguageRepository repo=PersistenceContext.repositories().programmingLanguages();
            System.out.println(repo.save(programmingLanguage));
            
            LOGGER.info("Bootstrapped programming language: {} version {}", name, version);
        } catch (Exception e) {
            LOGGER.error("Error bootstrapping programming language {}: {}", name, e.getMessage());
        }
    }
}

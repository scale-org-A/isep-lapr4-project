package bootstrappers.demo;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import eapli.framework.actions.Action;
import shodrone.base.dronemodel.application.CreateDroneModelController;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTO;

public class DroneModelBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(DroneModelBootstrapper.class);

    @Override
    public boolean execute() {
        
        // First model
        String name1 = "PX4-MkII";
        List<Double> maxSpeeds1 = List.of(12.0, 14.0, 16.0);
        List<Double> minSpeeds1 = List.of(3.0, 4.0, 5.0);
        List<Double> drifts1    = List.of(0.1, 0.3, 0.5);
        List<Boolean> safe1     = List.of(true, true, false);
        Quantity qty1           = new Quantity(10);
        registerDroneModel(name1, maxSpeeds1, minSpeeds1, drifts1, safe1, qty1);

        // Second model
        String name2 = "Eagle-200";
        List<Double> maxSpeeds2 = List.of(20.0, 22.5, 25.0);
        List<Double> minSpeeds2 = List.of(5.0, 6.0, 7.0);
        List<Double> drifts2    = List.of(0.2, 0.4, 0.6);
        List<Boolean> safe2     = List.of(true, false, false);
        Quantity qty2           = new Quantity(8);
        registerDroneModel(name2, maxSpeeds2, minSpeeds2, drifts2, safe2, qty2);

        // Third model
        String name3 = "Falcon-X";
        List<Double> maxSpeeds3 = List.of(18.0, 19.0, 20.0);
        List<Double> minSpeeds3 = List.of(4.0, 4.5, 5.0);
        List<Double> drifts3    = List.of(0.15, 0.25, 0.35);
        List<Boolean> safe3     = List.of(true, true, true);
        Quantity qty3           = new Quantity(15);
        registerDroneModel(name3, maxSpeeds3, minSpeeds3, drifts3, safe3, qty3);


        return true;
    }


    private void registerDroneModel(String name, List<Double> maxSpeeds, List<Double> minSpeeds, List<Double> drifts, List<Boolean> safeToFlys, Quantity quantity) {
        CreateDroneModelController ctrl = new CreateDroneModelController();
        
        List<ProgrammingLanguageDTO> programmingLanguages = ctrl.listProgrammingLanguages();
        if (!programmingLanguages.isEmpty()) {
            ProgrammingLanguageDTO selectedLanguage = programmingLanguages.getFirst();
            LOGGER.info("Using programming language: {}", selectedLanguage.languageID());
            ctrl.createDroneModel(name, ctrl.createWindBehaviourList(maxSpeeds, minSpeeds, drifts, safeToFlys), selectedLanguage,quantity);
            
            LOGGER.info("Bootstrapped drone model {}", name);
        } else {
            LOGGER.error("Cannot create drone model: No programming languages available. Ensure ProgrammingLanguageBootstrapper runs first.");
        }
    }
}

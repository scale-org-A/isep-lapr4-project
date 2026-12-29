package shodrone.base.showproposal.domain;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import eapli.framework.general.domain.model.Designation;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneModelName;
import shodrone.base.dronemodel.domain.DroneWindBehaviour;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.programminglanguage.domain.LanguageVersion;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.utils.FQClassName;

public class DroneModelsTest {
    DroneModels droneModels;
    DroneModel initialDroneModel;

    @BeforeEach
    public void setUp() {
        DroneModelName modelName = new DroneModelName("High Performance Drone");
        DroneWindBehaviour droneWindBehaviour = new DroneWindBehaviour(0.5, 0.5, 0.5, true);
        List<DroneWindBehaviour> droneWindBehaviours = List.of(droneWindBehaviour);
        Designation languageName = Designation.valueOf("Python");
        LanguageVersion languageVersion = new LanguageVersion(3);
        FQClassName fqClassName = FQClassName.valueOf("shodrone.base.programminglanguage.domain.PythonLanguage");
        ProgrammingLanguage language = new ProgrammingLanguage(languageName, languageVersion, fqClassName);
        Quantity quantity = new Quantity(10);
        initialDroneModel = new DroneModel(modelName, droneWindBehaviours, language, quantity,1);
        droneModels = new DroneModels(Map.of(initialDroneModel,quantity));
    }

    @Test
    public void ensureDroneModelsIsValid() {
        Assertions.assertTrue(droneModels.getDroneModels().containsKey(initialDroneModel));
        Assertions.assertEquals(10, droneModels.getTotalQuantity());
    }

    @Test
    public void ensureDroneModelCanBeAddedToDroneModels() {
        DroneModel newDroneModel = new DroneModel(new DroneModelName("Standard Drone"),
                List.of(new DroneWindBehaviour(0.3, 0.3, 0.3, false)),
                new ProgrammingLanguage(Designation.valueOf("Java"), new LanguageVersion(11),
                        FQClassName.valueOf("shodrone.base.programminglanguage.domain.JavaLanguage")),
                new Quantity(5), 1);

        droneModels.addDroneModel(newDroneModel, new Quantity(5));
        Assertions.assertTrue(droneModels.getDroneModels().containsKey(initialDroneModel));
        Assertions.assertTrue(droneModels.getDroneModels().containsKey(newDroneModel));
        Assertions.assertEquals(15, droneModels.getTotalQuantity());
    }

    @Test
    public void ensureCanNotHaveMoreDronesThanInventoryAdded() {
        DroneModelName modelName = new DroneModelName("High Performance Drone2");
        DroneWindBehaviour droneWindBehaviour = new DroneWindBehaviour(0.5, 0.5, 0.5, true);
        List<DroneWindBehaviour> droneWindBehaviours = List.of(droneWindBehaviour);
        Designation languageName = Designation.valueOf("Python");
        LanguageVersion languageVersion = new LanguageVersion(3);
        FQClassName fqClassName = FQClassName.valueOf("shodrone.base.programminglanguage.domain.PythonLanguage");
        ProgrammingLanguage language = new ProgrammingLanguage(languageName, languageVersion, fqClassName);
        Quantity quantity = new Quantity(1);
        DroneModel droneModel = new DroneModel(modelName, droneWindBehaviours, language, quantity, 1);
        // Assert
        Assertions.assertThrows(IllegalArgumentException.class,() -> droneModels.addDroneModels(Map.of(droneModel,new Quantity(10))));
    }
}

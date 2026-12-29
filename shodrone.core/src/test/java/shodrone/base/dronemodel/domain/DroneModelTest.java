package shodrone.base.dronemodel.domain;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import eapli.framework.general.domain.model.Designation;
import shodrone.base.programminglanguage.domain.LanguageVersion;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.utils.FQClassName;

class DroneModelTest {

    @Test
    void ensureDroneModelHasAllFields() {
        System.out.println("ensure drone model has all required fields");

        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion=new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        assertEquals(modelName, droneModel.getDroneModelName());
        assertEquals(windBehaviours, droneModel.getDroneWindBehaviours());
        assertEquals(language, droneModel.getLanguage());
        assertEquals(quantity, new Quantity(droneModel.getAmountInInventory()));
    }

    @Test
    void ensureMustHaveName() {
        System.out.println("ensure drone model must have a name");

        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion=new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        assertThrows(IllegalArgumentException.class, () -> new DroneModel(null, windBehaviours, language, quantity, 1));
    }

    @Test
    void ensureMustHaveWindBehaviours() {
        System.out.println("ensure drone model needs a list of wind behaviours");

        DroneModelName modelName = new DroneModelName("X500 Pro");
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion=new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        assertThrows(IllegalArgumentException.class, () -> new DroneModel(modelName, null, language, quantity, 1));
    }

    @Test
    void ensureMustHaveExistingProgrammingLanguage() {
        System.out.println("ensure drone model must have a programming language");

        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Quantity quantity = new Quantity(10);

        assertThrows(NullPointerException.class, () -> new DroneModel(modelName, windBehaviours, null, quantity, 1));
    }
}
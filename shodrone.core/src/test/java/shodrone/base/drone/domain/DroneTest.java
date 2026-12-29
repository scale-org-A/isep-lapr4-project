package shodrone.base.drone.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import eapli.framework.general.domain.model.Designation;
import shodrone.base.dronemaintenance.domain.DroneMaintenanceRecord;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneModelName;
import shodrone.base.dronemodel.domain.DroneWindBehaviour;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.programminglanguage.domain.LanguageVersion;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.utils.FQClassName;

class DroneTest {

    @Test
    void ensureDroneCanBeCreatedWithValidParameters() {
        System.out.println("drone can be created with valid parameters");

        //drone model
        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion=new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        //actual drone
        DroneSerialNumber serialNumber = new DroneSerialNumber("ABC-123-XYZ");
        AcquisitionDate acquisitionDate = new AcquisitionDate(LocalDate.now());
        List<DroneMaintenanceRecord> maintenanceRecords = new ArrayList<>();

        Drone drone = new Drone(serialNumber, acquisitionDate, maintenanceRecords, droneModel);

        assertEquals(serialNumber, drone.getDroneSerialNumber());
        assertEquals(acquisitionDate, drone.getAcquisitionDate());
        assertEquals(maintenanceRecords, drone.getDroneMaintenanceRecords());
        assertEquals(droneModel, drone.getDroneModel());
        assertEquals(DroneStatus.AVAILABLE, drone.getDroneStatus());
    }
    
    @Test
    void ensureDroneCanBeDisabled() {
        System.out.println("drone can be disabled");

        //drone model
        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion=new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        //actual drone
        DroneSerialNumber serialNumber = new DroneSerialNumber("ABC-123-XYZ");
        AcquisitionDate acquisitionDate = new AcquisitionDate(LocalDate.now());
        List<DroneMaintenanceRecord> maintenanceRecords = new ArrayList<>();

        Drone drone = new Drone(serialNumber, acquisitionDate, maintenanceRecords, droneModel);

        DisableReason disableReason = new DisableReason("Damaged propellers");
        DisableDate disableDate = new DisableDate(LocalDate.now());

        boolean result = drone.removeDroneFromInventory(disableReason, disableDate);

        assertTrue(result);
        assertEquals(DroneStatus.UNAVAILABLE, drone.getDroneStatus());
        assertEquals(disableReason, drone.getDisableReason());
        assertEquals(disableDate, drone.getDisableDate());
    }
    
    @Test
    void ensureCannotDisableAlreadyDisabledDrone() {
        System.out.println("cannot disable already disabled drone");

        //drone model
        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion=new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        //actual drone
        DroneSerialNumber serialNumber = new DroneSerialNumber("ABC-123-XYZ");
        AcquisitionDate acquisitionDate = new AcquisitionDate(LocalDate.now());
        List<DroneMaintenanceRecord> maintenanceRecords = new ArrayList<>();

        Drone drone = new Drone(serialNumber, acquisitionDate, maintenanceRecords, droneModel);

        DisableReason disableReason = new DisableReason("Damaged propellers");
        DisableDate disableDate = new DisableDate(LocalDate.now());

        drone.removeDroneFromInventory(disableReason, disableDate);

        DisableReason newReason = new DisableReason("Battery failure");
        DisableDate newDate = new DisableDate(LocalDate.now());
        boolean result = drone.removeDroneFromInventory(newReason, newDate);

        assertFalse(result);
        assertEquals(disableReason, drone.getDisableReason());
        assertEquals(disableDate, drone.getDisableDate()); 
    }
    
    @Test
    void ensureMustHaveSerialNumber() {
        System.out.println("ensure drone must have a serial number");

        //drone model
        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion = new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        //fields for drone
        AcquisitionDate acquisitionDate = new AcquisitionDate(LocalDate.now());
        List<DroneMaintenanceRecord> maintenanceRecords = new ArrayList<>();

        assertThrows(IllegalArgumentException.class, () -> new Drone(null, acquisitionDate, maintenanceRecords, droneModel));
    }
    
    @Test
    void ensureMustHaveAcquisitionDate() {
        System.out.println("ensure drone must have an acquisition date");

        //drone model
        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion = new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        //fields for drone
        DroneSerialNumber serialNumber = new DroneSerialNumber("ABC-123-XYZ");
        List<DroneMaintenanceRecord> maintenanceRecords = new ArrayList<>();

        assertThrows(IllegalArgumentException.class, () -> new Drone(serialNumber, null, maintenanceRecords, droneModel));
    }
    
    @Test
    void ensureMustHaveMaintenanceRecords() {
        System.out.println("ensure drone must have maintenance records list (can be empty)");

        //drone model
        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion = new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        //fields for drone
        DroneSerialNumber serialNumber = new DroneSerialNumber("ABC-123-XYZ");
        AcquisitionDate acquisitionDate = new AcquisitionDate(LocalDate.now());

        assertThrows(IllegalArgumentException.class, () -> new Drone(serialNumber, acquisitionDate, null, droneModel));
    }
    
    @Test
    void ensureMustHaveDroneModel() {
        System.out.println("ensure drone must have a drone model");

        //fields for drone
        DroneSerialNumber serialNumber = new DroneSerialNumber("ABC-123-XYZ");
        AcquisitionDate acquisitionDate = new AcquisitionDate(LocalDate.now());
        List<DroneMaintenanceRecord> maintenanceRecords = new ArrayList<>();


        assertThrows(IllegalArgumentException.class, () -> new Drone(serialNumber, acquisitionDate, maintenanceRecords, null));
    }
    
    @Test
    void ensureCannotDisableWithNullReason() {
        System.out.println("ensure cannot disable drone with null reason");

        //drone model
        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion = new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        //fields for drone
        DroneSerialNumber serialNumber = new DroneSerialNumber("ABC-123-XYZ");
        AcquisitionDate acquisitionDate = new AcquisitionDate(LocalDate.now());
        List<DroneMaintenanceRecord> maintenanceRecords = new ArrayList<>();
        
        Drone drone = new Drone(serialNumber, acquisitionDate, maintenanceRecords, droneModel);

        DisableDate disableDate = new DisableDate(LocalDate.now());
        
        assertThrows(IllegalArgumentException.class, () -> drone.removeDroneFromInventory(null, disableDate));
    }
    
    @Test
    void ensureCannotDisableWithNullDate() {
        System.out.println("ensure cannot disable drone with null date");

        //drone model
        DroneModelName modelName = new DroneModelName("X500 Pro");
        List<DroneWindBehaviour> windBehaviours = new ArrayList<>();
        windBehaviours.add(new DroneWindBehaviour(10.0, 5.0, 2.0, true));
        Designation langName=Designation.valueOf("DroneLanguage");
        LanguageVersion langVersion = new LanguageVersion(1);
        FQClassName handlerClassName = FQClassName.valueOf("neverhandled");
        ProgrammingLanguage language = new ProgrammingLanguage(langName, langVersion, handlerClassName);
        Quantity quantity = new Quantity(10);

        DroneModel droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        //fields for drone
        DroneSerialNumber serialNumber = new DroneSerialNumber("ABC-123-XYZ");
        AcquisitionDate acquisitionDate = new AcquisitionDate(LocalDate.now());
        List<DroneMaintenanceRecord> maintenanceRecords = new ArrayList<>();
        
        Drone drone = new Drone(serialNumber, acquisitionDate, maintenanceRecords, droneModel);

        DisableReason disableReason = new DisableReason("Damaged propellers");
        
        assertThrows(IllegalArgumentException.class, () -> drone.removeDroneFromInventory(disableReason, null));
    }
}
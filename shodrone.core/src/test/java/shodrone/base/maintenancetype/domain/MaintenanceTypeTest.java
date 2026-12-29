package shodrone.base.maintenancetype.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaintenanceTypeTest {

    @Test
    void ensureDroneModelHasAllFields() {
        ensureMustHaveName();
        ensureMustHaveDescription();
        ensureMustHaveUsageTimeBoolean();
    }

    @Test
    void ensureMustHaveName() {
        System.out.println("ensure maintenance type must have a name");

        MaintenanceTypeDescription description = new MaintenanceTypeDescription("Complete annual inspection");
        ResetUsageTime resetUsageTime = new ResetUsageTime(true);
        
        assertThrows(IllegalArgumentException.class, 
                    () -> new MaintenanceType(null, description, resetUsageTime));
    }

    @Test
    void ensureMustHaveDescription() {
        System.out.println("ensure maintenance type must have a description");

        MaintenanceTypeName name = new MaintenanceTypeName("Annual Inspection");
        ResetUsageTime resetUsageTime = new ResetUsageTime(true);
        
        assertThrows(IllegalArgumentException.class, 
                    () -> new MaintenanceType(name, null, resetUsageTime));
    }

    @Test
    void ensureMustHaveUsageTimeBoolean() {
        System.out.println("ensure maintenance type must have the reset usage boolean");

        MaintenanceTypeName name = new MaintenanceTypeName("Annual Inspection");
        MaintenanceTypeDescription description = new MaintenanceTypeDescription("Complete annual inspection");
        
        assertThrows(IllegalArgumentException.class, 
                    () -> new MaintenanceType(name, description, null));
    }
    
    @Test
    void ensureCanEditDescription() {
        System.out.println("ensure maintenance type can edit description");

        MaintenanceTypeName name = new MaintenanceTypeName("Annual Inspection");
        MaintenanceTypeDescription description = new MaintenanceTypeDescription("Complete annual inspection");
        ResetUsageTime resetUsageTime = new ResetUsageTime(true);
        
        MaintenanceType maintenanceType = new MaintenanceType(name, description, resetUsageTime);
        
        String newDescription = "Updated annual inspection";
        maintenanceType.editMaintenanceTypeDescription(newDescription);
        
        assertEquals(newDescription, maintenanceType.getMaintenanceTypeDescription().getMaintenanceTypeDescription());
    }
    
    @Test
    void ensureCanEditResetUsageTime() {
        System.out.println("ensure maintenance type can edit the rest usage boolean");

        MaintenanceTypeName name = new MaintenanceTypeName("Annual Inspection");
        MaintenanceTypeDescription description = new MaintenanceTypeDescription("Complete annual inspection");
        ResetUsageTime resetUsageTime = new ResetUsageTime(true);
        
        MaintenanceType maintenanceType = new MaintenanceType(name, description, resetUsageTime);
        
        maintenanceType.editResetUsageTime(false);
        
        assertFalse(maintenanceType.getResetUsageTime().isResetUsageTime());
    }
}
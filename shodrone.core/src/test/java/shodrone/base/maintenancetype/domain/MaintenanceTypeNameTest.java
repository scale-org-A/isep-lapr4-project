package shodrone.base.maintenancetype.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaintenanceTypeNameTest {

    @Test
    void ensureNameIsCorrect() {
        System.out.println("maintenance type name is correct");

        String name = "Annual Inspection";
        MaintenanceTypeName maintenanceTypeName = new MaintenanceTypeName(name);
        assertEquals(name, maintenanceTypeName.getMaintenanceTypeName());
    }

    @Test
    void ensureNameIsNotEmpty() {
        System.out.println("maintenance type name is empty");

        assertThrows(IllegalArgumentException.class, () -> new MaintenanceTypeName(""));
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceTypeName(null));
    }

    @Test
    void ensureNameHasMaximumOf40Characters() {
        System.out.println("maintenance type name is not correct");

        String invalidName = "This name is just one character too long!";
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceTypeName(invalidName));
    }
}
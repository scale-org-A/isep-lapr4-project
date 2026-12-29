package shodrone.base.maintenancetype.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaintenanceTypeDescriptionTest {

    @Test
    void ensureDescriptionIsCorrect() {
        System.out.println("maintenance type description is correct");

        String description = "Regular maintenance";
        MaintenanceTypeDescription maintenanceTypeDescription = new MaintenanceTypeDescription(description);
        assertEquals(description, maintenanceTypeDescription.getMaintenanceTypeDescription());
    }

    @Test
    void ensureDescriptionIsNotEmpty() {
        System.out.println("maintenance type description is empty");

        assertThrows(IllegalArgumentException.class, () -> new MaintenanceTypeDescription(""));
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceTypeDescription(null));
    }

    @Test
    void ensureDescriptionHasMaximumOf100Characters() {
        System.out.println("maintenance type description is not correct");

        String invalidDescription = "This maintenance description exceeds the limit of one hundred characters exactly now!";
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceTypeDescription(invalidDescription));
    }
}
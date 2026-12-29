package shodrone.base.drone.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DroneSerialNumberTest {

    @Test
    void ensureSerialNumberIsCorrect() {
        System.out.println("drone serial number is correct");
        String validSerialNumber = "ABC-123-XYZ";
        DroneSerialNumber serialNumber = new DroneSerialNumber(validSerialNumber);

        assertEquals(validSerialNumber, serialNumber.getSerialNumber());
    }

    @Test
    void ensureSerialNumberHasMaximumOf50Characters() {
        System.out.println("drone serial number is not correct - exceeds max length");
        String invalidSerialNumber = "ABC-123-XYZ-ABCDEFGHIJKLMNOPQRSTUVWXYZ-0123456789-ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        assertThrows(IllegalArgumentException.class, () -> new DroneSerialNumber(invalidSerialNumber));
    }

    @Test
    void ensureSerialNumberIsNotEmpty() {
        System.out.println("drone serial number is empty");
        assertThrows(IllegalArgumentException.class, () -> new DroneSerialNumber(""));
        assertThrows(IllegalArgumentException.class, () -> new DroneSerialNumber(null));
    }

    @Test
    void ensureSerialNumberHasValidFormat() {
        System.out.println("drone serial number has invalid format");
        String invalidSerialNumber = "abc@123$xyz";

        assertThrows(IllegalArgumentException.class, () -> new DroneSerialNumber(invalidSerialNumber));
    }
}
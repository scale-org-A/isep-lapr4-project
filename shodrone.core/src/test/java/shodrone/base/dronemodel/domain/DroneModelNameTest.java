package shodrone.base.dronemodel.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DroneModelNameTest {

    @Test
    void ensureNameIsCorrect() {
        System.out.println("drone model name is correct");
        String validName = "DroneModel X100";
        DroneModelName droneModelName = new DroneModelName(validName);

        assertEquals(validName, droneModelName.getDroneModelName());
        assertEquals(validName, droneModelName.toString());
    }

    @Test
    void ensureNameHasMaximumOf40Characters() {
        System.out.println("drone model name is not correct");
        String invalidName = "DroneModel X100 Advanced Long Range Edition Super Duper Extended Battery Life Premium Version";

        assertThrows(IllegalArgumentException.class, () -> new DroneModelName(invalidName));
    }

    @Test
    void ensureNameIsNotEmpty() {
        System.out.println("drone model name is empty");
        assertThrows(IllegalArgumentException.class, () -> new DroneModelName(""));
        assertThrows(IllegalArgumentException.class, () -> new DroneModelName(null));
    }
}
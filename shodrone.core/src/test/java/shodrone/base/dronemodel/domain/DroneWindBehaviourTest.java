package shodrone.base.dronemodel.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DroneWindBehaviourTest {

    @Test
    void ensureWindBehavioursAreCorrect() {
        System.out.println("drone wind behaviours are correct");
        double maxSpeed = 10.0;
        double minSpeed = 5.0;
        double drift = 2.0;
        boolean safeToFly = true;

        DroneWindBehaviour windBehaviour = new DroneWindBehaviour(maxSpeed, minSpeed, drift, safeToFly);

        assertEquals(maxSpeed, windBehaviour.getMaxSpeed());
        assertEquals(minSpeed, windBehaviour.getMinSpeed());
        assertEquals(drift, windBehaviour.getDrift());
        assertEquals(safeToFly, windBehaviour.isSafeToFly());
    }

    @Test
    void ensureWindBehavioursArePositive() {
        System.out.println("drone wind behaviours are positive");

        double maxSpeed = 10.0;
        double minSpeed = 5.0;
        double invalidDrift = -1.0;
        boolean safeToFly = true;


        assertThrows(IllegalArgumentException.class, () -> new DroneWindBehaviour(maxSpeed, minSpeed, invalidDrift, safeToFly));
    }

    @Test
    void ensureWindBehavioursMinSpeedLessThanMaxSpeed() {
        System.out.println("drone wind behaviours: min speed < max speed");

        double maxSpeed = 10.0;
        double minSpeedInvalid = 15.0;
        double drift = 2.0;
        boolean safeToFly = true;

        assertThrows(IllegalArgumentException.class, 
                () -> new DroneWindBehaviour(maxSpeed, minSpeedInvalid, drift, safeToFly));
    }

    @Test
    void ensureWindBehavioursMinSpeedNotEqualToMaxSpeed() {
        System.out.println("drone wind behaviours: min speed != max speed");

        double maxSpeed = 10.0;
        double minSpeedEqual = 10.0;
        double drift = 2.0;
        boolean safeToFly = true;

        assertDoesNotThrow(() -> new DroneWindBehaviour(maxSpeed, minSpeedEqual, drift, safeToFly));
    }
}
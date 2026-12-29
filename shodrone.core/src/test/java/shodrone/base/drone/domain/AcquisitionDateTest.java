package shodrone.base.drone.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AcquisitionDateTest {

    @Test
    void ensureAcquisitionDateIsValid() {
        System.out.println("acquisition date is valid");
        LocalDate validDate = LocalDate.now();
        AcquisitionDate acquisitionDate = new AcquisitionDate(validDate);

        assertEquals(validDate, acquisitionDate.getAcquisitionDate());
    }

    @Test
    void ensureAcquisitionDateInPastIsValid() {
        System.out.println("acquisition date in past is valid");
        LocalDate pastDate = LocalDate.now().minusDays(10);
        AcquisitionDate acquisitionDate = new AcquisitionDate(pastDate);

        assertEquals(pastDate, acquisitionDate.getAcquisitionDate());
    }

    @Test
    void ensureAcquisitionDateInFutureIsInvalid() {
        System.out.println("acquisition date in future is invalid");
        LocalDate futureDate = LocalDate.now().plusDays(1);

        assertThrows(IllegalArgumentException.class, () -> new AcquisitionDate(futureDate));
    }

    @Test
    void ensureAcquisitionDateCannotBeNull() {
        System.out.println("acquisition date cannot be null");
        assertThrows(IllegalArgumentException.class, () -> new AcquisitionDate(null));
    }
}
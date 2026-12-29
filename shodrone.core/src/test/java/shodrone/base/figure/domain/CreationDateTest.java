package shodrone.base.figure.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class CreationDateTest
{
    @Test
    void ensureCreationDateIsAcceptedWhenToday() {
        LocalDate today = LocalDate.now();
        CreationDate cd = new CreationDate(today);
        assertEquals(today, cd.getCreationDate());
    }

    @Test
    void ensureCreationDateIsAcceptedWhenInThePast() {
        LocalDate pastDate = LocalDate.of(2000, 1, 1);
        CreationDate cd = new CreationDate(pastDate);
        assertEquals(pastDate, cd.getCreationDate());
    }

    @Test
    void ensureCreationDateCannotBeInTheFuture() {
        LocalDate futureDate = LocalDate.now().plusDays(1);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new CreationDate(futureDate);
        });
        assertEquals("creation date is invalid.", exception.getMessage());
    }

    @Test
    void ensureCreationDateCannotBeNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new CreationDate(null);
        });
        assertEquals("creation date cannot be null.", exception.getMessage());
    }


    @Test
    void ensureTwoCreationDatesWithSameDateAreEqual() {
        LocalDate date = LocalDate.of(2022, 2, 2);
        CreationDate cd1 = new CreationDate(date);
        CreationDate cd2 = new CreationDate(date);
        assertEquals(cd1, cd2);
        assertEquals(cd1.hashCode(), cd2.hashCode());
    }

    @Test
    void ensureCreationDatesWithDifferentDatesAreNotEqual() {
        CreationDate cd1 = new CreationDate(LocalDate.of(2021, 1, 1));
        CreationDate cd2 = new CreationDate(LocalDate.of(2022, 1, 1));
        assertNotEquals(cd1, cd2);
    }

    @Test
    void ensureCreationDateIsNotEqualToNullOrOtherType() {
        CreationDate cd = new CreationDate(LocalDate.of(2020, 12, 12));
        assertNotEquals(cd, null);
        assertNotEquals(cd, "not a CreationDate");
    }

    @Test
    void ensureToStringReturnsCorrectFormat() {
        LocalDate date = LocalDate.of(1999, 12, 31);
        CreationDate cd = new CreationDate(date);
        assertEquals("1999-12-31", cd.toString());
    }
}

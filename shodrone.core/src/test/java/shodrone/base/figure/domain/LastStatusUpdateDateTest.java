package shodrone.base.figure.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class LastStatusUpdateDateTest {
    @Test
    void ensureLastStatusUpdateDateCannotBeNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new LastStatusUpdateDate(null);
        });
        assertEquals("date cannot be null.", exception.getMessage());
    }

    @Test
    void ensureLastStatusUpdateDateCannotBeInTheFuture() {
        LocalDate futureDate = LocalDate.now().plusDays(1);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new LastStatusUpdateDate(futureDate);
        });
        assertEquals("date is invalid.", exception.getMessage());
    }

    @Test
    void ensureLastStatusUpdateDateIsCreatedForToday() {
        LocalDate today = LocalDate.now();
        LastStatusUpdateDate date = new LastStatusUpdateDate(today);
        assertEquals(today, date.getLastStatusUpdateDate());
    }

    @Test
    void ensureLastStatusUpdateDateEqualsWorks() {
        LocalDate dateValue = LocalDate.of(2023, 5, 1);
        LastStatusUpdateDate d1 = new LastStatusUpdateDate(dateValue);
        LastStatusUpdateDate d2 = new LastStatusUpdateDate(dateValue);
        assertEquals(d1, d2);
        assertEquals(d1.hashCode(), d2.hashCode());
    }

    @Test
    void ensureLastStatusUpdateDateNotEqualsIfDifferentDates() {
        LastStatusUpdateDate d1 = new LastStatusUpdateDate(LocalDate.of(2023, 5, 1));
        LastStatusUpdateDate d2 = new LastStatusUpdateDate(LocalDate.of(2023, 5, 2));
        assertNotEquals(d1, d2);
    }

    @Test
    void ensureToStringReturnsExpectedFormat() {
        LocalDate someDate = LocalDate.of(2024, 1, 1);
        LastStatusUpdateDate date = new LastStatusUpdateDate(someDate);
        assertEquals("2024-01-01", date.toString());
    }
}

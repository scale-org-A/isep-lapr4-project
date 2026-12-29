package shodrone.base.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class VersionTest {

    @Test
    void ensureFigureVersionCannotBeNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Version(-1));
    }


    @Test
    void ensureValidVersionIsAccepted() {
        assertDoesNotThrow(() -> new Version(1));
        assertDoesNotThrow(() -> new Version(5));
    }

    @Test
    void ensureVersionsWithSameValueAreEqual() {
        Version v1 = new Version(3);
        Version v2 = new Version(3);

        assert v1.equals(v2);
        assert v2.equals(v1);
        assert v1.hashCode() == v2.hashCode();
    }

    @Test
    void ensureVersionsWithDifferentValuesAreNotEqual() {
        Version v1 = new Version(1);
        Version v2 = new Version(2);

        assert !v1.equals(v2);
        assert v1.hashCode() != v2.hashCode();
    }


    @Test
    void ensureToStringReturnsCorrectFormat() {
        Version v = new Version(4);
        assert v.toString().equals("v4");
    }






}

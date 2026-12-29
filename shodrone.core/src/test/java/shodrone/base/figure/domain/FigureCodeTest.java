package shodrone.base.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class FigureCodeTest {

    @Test
    void ensureValidFigureCodeIsAccepted() {
        assertDoesNotThrow(() -> new FigureCode("F123"));
    }

    @Test
    void ensureFigureCodeCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> new FigureCode(null));
    }

    @Test
    void ensureFigureCodeCannotBeEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new FigureCode(""));
    }

    @Test
    void ensureFigureCodeStartsWithF() {
        assertThrows(IllegalArgumentException.class, () -> new FigureCode("123"));
    }

    @Test
    void ensureFigureCodeFollowsPatternFXXX() {
        assertThrows(IllegalArgumentException.class, () -> new FigureCode("F12"));  // only 2 digits
        assertThrows(IllegalArgumentException.class, () -> new FigureCode("F1234")); // too many digits
        assertThrows(IllegalArgumentException.class, () -> new FigureCode("FXYZ"));  // not digits
    }
}


package shodrone.base.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;

public class FigureCatalogueStatusTest {
    @Test
    void ensureActiveStatusToStringReturnsCorrectValue() {
        var status = FigureCatalogueStatus.ACTIVE;
        assertEquals("Active", status.toString());
    }

    @Test
    void ensureDecommissionedStatusToStringReturnsCorrectValue() {
        var status = FigureCatalogueStatus.DECOMMISSIONED;
        assertEquals("Decommissioned", status.toString());
    }

    @Test
    void ensureEnumContainsCorrectStatuses() {
        assertTrue(FigureCatalogueStatus.ACTIVE == FigureCatalogueStatus.valueOf("ACTIVE"));
        assertTrue(FigureCatalogueStatus.DECOMMISSIONED == FigureCatalogueStatus.valueOf("DECOMMISSIONED"));
    }

    @Test
    void ensureEnumThrowsExceptionForInvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> FigureCatalogueStatus.valueOf("INVALID_STATUS"));
    }
}

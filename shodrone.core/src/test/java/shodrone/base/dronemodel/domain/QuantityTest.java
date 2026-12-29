package shodrone.base.dronemodel.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class QuantityTest {
    @Test
    public void ensureQuantityIsValid() {
        Quantity quantity = new Quantity(10);
        Assertions.assertEquals(10, quantity.getQuantity());
    }
    @Test
    public void ensureQuantityCannotBeNegative() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Quantity(-5));
    }
}

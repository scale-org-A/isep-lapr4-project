package shodrone.base.showrequest.domain;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class NumberOfDronesTest {
    @Test
    public void ensureNumberOfDronesIsValid() {
        NumberOfDrones numberOfDrones = new NumberOfDrones(5);
        assertEquals(5, numberOfDrones.getNumberOfDrones());
    }

    @Test(expected = IllegalArgumentException.class)
    public void ensureNumberOfDronesCannotBeNegative() {
        new NumberOfDrones(-1);
    }
}

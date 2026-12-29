package shodrone.base.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class DescriptionTest {

@Test
public void ensureDescriptionCannotBeNull() {
    assertThrows(IllegalArgumentException.class, () -> new Description(null));
    assertDoesNotThrow(() -> new Description("description"));
}

@Test
public void ensureDescriptionCannotBeEmpty() {
    assertThrows(IllegalArgumentException.class, () -> new Description(""));
    assertDoesNotThrow(() -> new Description("description"));
}

@Test
public void ensureValidDescriptionIsAccepted() {
        assertDoesNotThrow(() -> new Description("desc"));
        assertDoesNotThrow(() -> new Description("valid description"));

    }

    @Test
    public void ensureDescriptionHasMinimumLength() {
        assertThrows(IllegalArgumentException.class, () -> new Description("a"));
        assertThrows(IllegalArgumentException.class, () -> new Description("ab"));
        assertDoesNotThrow(() -> new Description("abc"));
    }


    @Test
    public void ensureDescriptionsWithSameValueAreEqual() {
        Description d1 = new Description("example");
        Description d2 = new Description("example");

        assert d1.equals(d2);
        assert d2.equals(d1);
        assert d1.hashCode() == d2.hashCode();
    }

    @Test
    public void ensureDescriptionsWithDifferentValuesAreNotEqual() {
        Description d1 = new Description("one");
        Description d2 = new Description("two");

        assert !d1.equals(d2);
        assert d1.hashCode() != d2.hashCode();
    }

    @Test
    public void ensureToStringReturnsTheDescription() {
        String text = "A valid description";
        Description description = new Description(text);

        assert description.toString().equals(text);
    }





}
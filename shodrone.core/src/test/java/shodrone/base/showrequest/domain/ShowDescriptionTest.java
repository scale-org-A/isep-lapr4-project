package shodrone.base.showrequest.domain;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ShowDescriptionTest {
    @Test
    public void ensureShowDescriptionIsValid() {
        String description = "This is a test description.";
        ShowDescription showDescription = new ShowDescription(description,1);
        assertEquals(description, showDescription.getDescription().toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void ensureShowDescriptionThrowsExceptionForNull() {
        new ShowDescription(null,1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void ensureShowDescriptionThrowsExceptionForEmpty() {
        new ShowDescription("",1);
    }
}

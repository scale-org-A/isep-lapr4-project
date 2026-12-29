package shodrone.base.showrequest.domain;

import org.junit.Test;
import shodrone.base.utils.Address;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ShowPlaceTest {
    @Test
    public void ensureShowPlaceIsValid() {
        ShowPlace showPlace = new ShowPlace(new Address("Trial Road","Tribulation Town", "0th State","1234-123", "Portugal"),true,"Inside the park");
        assertEquals("Trial Road", showPlace.getPlace().getStreet());
        assertEquals("Tribulation Town", showPlace.getPlace().getCity());
        assertEquals("0th State", showPlace.getPlace().getState());
        assertEquals("1234-123", showPlace.getPlace().getPostalCode());
        assertEquals("Portugal", showPlace.getPlace().getCountry());
        assertTrue(showPlace.hasStage());
        assertEquals("Inside the park", showPlace.getExtraIndications());
    }

    @Test(expected = IllegalArgumentException.class)
    public void ensureShowPlaceWithNullAddressIsInvalid() {
        new ShowPlace(null, true, "Inside the park");
    }
}

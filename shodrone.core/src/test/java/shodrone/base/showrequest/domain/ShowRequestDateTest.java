package shodrone.base.showrequest.domain;

import org.junit.Assert;
import org.junit.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.Assert.assertEquals;
public class ShowRequestDateTest {
    @Test
    public void ensureShowDateIsValid() {
        Date dt = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE, 1);
        dt = c.getTime();
        ShowRequestDate showRequestDate = new ShowRequestDate(dt);
        assertEquals(dt, showRequestDate.getDate());
    }

    @Test(expected = IllegalArgumentException.class)
    public void ensureShowDateIsInvalid() {
        Date dt = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE,-1);
        dt = c.getTime();
        ShowRequestDate showRequestDate = new ShowRequestDate(dt);
        assertEquals(dt, showRequestDate.getDate());
    }
}

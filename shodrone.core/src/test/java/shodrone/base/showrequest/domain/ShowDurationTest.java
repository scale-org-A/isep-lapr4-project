package shodrone.base.showrequest.domain;


import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ShowDurationTest {
    @Test
    public void ensureShowDurationIsValid() {
        String duration = "1h";
        ShowDuration showDuration = new ShowDuration(duration);
        Assert.assertEquals(3600, showDuration.asSeconds(),0);
        Assert.assertEquals(60, showDuration.asMinutes(),0);
        Assert.assertEquals(1, showDuration.asHours(),0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void ensureShowDurationIsInvalid() {
        String duration = "1a";
        ShowDuration showDuration = new ShowDuration(duration);
    }
}

package shodrone.base.showrequest.domain;

import org.junit.Test;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerBuilder;
import shodrone.base.customer.domain.CustomerType;
import shodrone.base.utils.Address;

import java.util.Calendar;
import java.util.Date;

import static org.junit.Assert.assertEquals;

public class ShowRequestTest {
    @Test
    public void ensureShowRequestIsValid()  {
        CustomerBuilder builder = new CustomerBuilder();
        Customer customer = builder
                .withName("John Doe")
                .withVAT("PT123456008")
                .withAddress("Rua da Alegria", "Lisboa", "Lisboa","1234-123","Portugal")
                .withType(CustomerType.REGULAR)
                .build();
        Date dt = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE, 10);
        dt = c.getTime();
        Address address = new Address("Rua da Alegria", "Lisboa", "Lisboa","1234-123","Portugal");
        ShowRequest showRequest = new ShowRequest("Proper bunch of drones, all in the sky, flying high", 1000, dt, address, true, "No special indications", "1h", customer);
      //  assertEquals("ShowRequest{id=" + showRequest.identity().getRequestId() + " date=" + showRequest.getDate() + ", place=ShowPlace{Place='Rua da Alegria, Lisboa, Lisboa, 1234-123, Portugal'}, description=ShowDescription{description=Proper bunch of drones, all in the sky, flying high, numberOfDrones=1000}, duration=1.0 HOURS}",showRequest.toString());
    }
}

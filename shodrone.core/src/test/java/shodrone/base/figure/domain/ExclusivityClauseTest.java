package shodrone.base.figure.domain;

import org.checkerframework.checker.units.qual.C;
import org.junit.jupiter.api.Test;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerName;
import shodrone.base.customer.domain.CustomerType;
import shodrone.base.customer.domain.CustomerVAT;
import shodrone.base.utils.Address;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class ExclusivityClauseTest {
   Customer customer = new Customer(new CustomerName("customer"), new CustomerVAT("PT123456789"), new Address("ola", "city", "state", "4405-906", "portugal"), CustomerType.REGULAR);

    @Test
    void ensureExclusivityClauseIsCreatedSuccessfully() {
        var date = LocalDate.now();
      var clause = new ExclusivityClause(customer, date);
      assertEquals(date, clause.getExclusivityDate());
      assertEquals("customer", clause.getCustomer().getCustomerName().toString());
    }

    @Test
    void ensureExclusivityClauseThrowsExceptionWhenCustomerIsNull() {
        var date = LocalDate.now();
        var exception = assertThrows(IllegalArgumentException.class, () ->
                new ExclusivityClause(null, date)
        );
        assertEquals("Customer cannot be null", exception.getMessage());
    }

    @Test
    void ensureExclusivityClauseThrowsExceptionWhenDateIsNull() {
        var exception = assertThrows(IllegalArgumentException.class, () ->
         new ExclusivityClause(customer, null)
        );
       assertEquals("Exclusivity date cannot be null", exception.getMessage());
    }


}
package shodrone.base.customer.domain;

import org.junit.jupiter.api.Test;
import shodrone.base.customer_representative.domain.*;
import shodrone.base.utils.Address;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void ensureCustomerCanBeCreated() {
        // Create the value objects for customer creation
        CustomerName name = new CustomerName("Test Company");
        CustomerVAT vat = new CustomerVAT("PT123456789");
        Address address = new Address("Test Street", "Test City", "Test State", "1234-567", "Portugal");
        CustomerType type = CustomerType.REGULAR;

        // Create the customer
        Customer customer = new Customer(name, vat, address, type);

        // Verify the customer was created with the correct values
        assertNotNull(customer);
        assertEquals("Test Company", customer.getCustomerName().getName());
        assertEquals("PT123456789", customer.getCustomerVAT().getVatNumber());
        assertEquals("Test Street, Test City, Test State, 1234-567, Portugal", customer.getCustomerAddress().toString());
        assertEquals(CustomerType.REGULAR, customer.getCustomerType());
        assertTrue(customer.getRepresentatives().isEmpty());
    }

    @Test
    void ensureCustomerCanAddRepresentative() {
        // Create customer with valid data
        CustomerName name = new CustomerName("Test Company");
        CustomerVAT vat = new CustomerVAT("PT123456789");
        Address address = new Address("Test Street", "Test City", "Test State", "1234-567", "Portugal");
        CustomerType type = CustomerType.REGULAR;
        Customer customer = new Customer(name, vat, address, type);

        // Create representative with valid data
        RepresentativeName repName = new RepresentativeName("John");
        RepresentativeEmail repEmail = new RepresentativeEmail("john@testcompany.com");
        RepresentativePhoneNumber repPhone = new RepresentativePhoneNumber("+351912345678");
        RepresentativePosition repPosition = new RepresentativePosition("Manager");
        RepresentativePassword repPassword = new RepresentativePassword("password123");

        // Create the representative
        CustomerRepresentative representative = new CustomerRepresentative(
                repName, repEmail, repPhone, repPosition, repPassword);

        // Add representative to customer
        customer.addCustomerRepresentative(representative);

        // Verify representative was added correctly
        assertEquals(1, customer.getRepresentatives().size());
        assertSame(representative, customer.getRepresentatives().get(0));
    }

    @Test
    void ensureCustomersSameAsWorks() {
        // Create two customers with same VAT
        CustomerName name1 = new CustomerName("Test Company 1");
        CustomerVAT vat = new CustomerVAT("PT123456789");
        Address address1 = new Address("Test Street 1", "Test City 1", "Test State", "1234-567", "Portugal");
        CustomerType type1 = CustomerType.REGULAR;
        Customer customer1 = new Customer(name1, vat, address1, type1);

        CustomerName name2 = new CustomerName("Test Company 2");
        Address address2 = new Address("Test Street 2", "Test City 2", "Test State", "1234-568", "Portugal");
        CustomerType type2 = CustomerType.VIP;
        Customer customer2 = new Customer(name2, vat, address2, type2);

        // They should be considered the same because they have the same VAT
        assertTrue(customer1.sameAs(customer2));
    }

    @Test
    void ensureCustomersSameAsWorksDifferentVAT() {
        // Create two customers with different VAT
        CustomerName name1 = new CustomerName("Test Company");
        CustomerVAT vat1 = new CustomerVAT("PT123456789");
        Address address = new Address("Test Street", "Test City", "Test State", "1234-567", "Portugal");
        CustomerType type = CustomerType.REGULAR;
        Customer customer1 = new Customer(name1, vat1, address, type);

        CustomerName name2 = new CustomerName("Test Company");
        CustomerVAT vat2 = new CustomerVAT("PT987654321");
        Customer customer2 = new Customer(name2, vat2, address, type);

        // They should be considered different
        assertFalse(customer1.sameAs(customer2));
    }
} 
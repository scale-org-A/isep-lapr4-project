package shodrone.base.customer_representative.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerRepresentativeTest {

    @Test
    void ensureCustomerRepresentativeCanBeCreatedWithValidParameters() {
        System.out.println("customer representative can be created with valid parameters");

        RepresentativeName name = new RepresentativeName("John Doe");
        RepresentativeEmail email = new RepresentativeEmail("john.doe@example.com");
        RepresentativePhoneNumber phoneNumber = new RepresentativePhoneNumber("123456789");
        RepresentativePosition position = new RepresentativePosition("Sales Manager");
        RepresentativePassword password = new RepresentativePassword("password123");

        CustomerRepresentative representative = new CustomerRepresentative(name, email, phoneNumber, position, password);

        assertEquals(name, representative.getRepName());
        assertEquals(email, representative.getRepEmail());
        assertEquals(phoneNumber, representative.getRepPhoneNumber());
        assertEquals(position, representative.getRepPosition());
        assertEquals(password, representative.getRepPassword());
        assertEquals(RepresentativeStatus.ACTIVE, representative.getRepStatus());
    }

    @Test
    void ensureMustHaveName() {
        System.out.println("ensure customer representative must have a name");

        RepresentativeEmail email = new RepresentativeEmail("john.doe@example.com");
        RepresentativePhoneNumber phoneNumber = new RepresentativePhoneNumber("123456789");
        RepresentativePosition position = new RepresentativePosition("Sales Manager");
        RepresentativePassword password = new RepresentativePassword("password123");

        assertThrows(IllegalArgumentException.class, () -> new CustomerRepresentative(null, email, phoneNumber, position, password));
    }

    @Test
    void ensureMustHaveEmail() {
        System.out.println("ensure customer representative must have an email");

        RepresentativeName name = new RepresentativeName("John Doe");
        RepresentativePhoneNumber phoneNumber = new RepresentativePhoneNumber("123456789");
        RepresentativePosition position = new RepresentativePosition("Sales Manager");
        RepresentativePassword password = new RepresentativePassword("password123");

        assertThrows(IllegalArgumentException.class, () ->
                new CustomerRepresentative(name, null, phoneNumber, position, password));
    }

    @Test
    void ensureMustHavePhoneNumber() {
        System.out.println("ensure customer representative must have a phone number");

        RepresentativeName name = new RepresentativeName("John Doe");
        RepresentativeEmail email = new RepresentativeEmail("john.doe@example.com");
        RepresentativePosition position = new RepresentativePosition("Sales Manager");
        RepresentativePassword password = new RepresentativePassword("password123");

        assertThrows(IllegalArgumentException.class, () ->
                new CustomerRepresentative(name, email, null, position, password));
    }

    @Test
    void ensureMustHavePosition() {
        System.out.println("ensure customer representative must have a position");

        RepresentativeName name = new RepresentativeName("John Doe");
        RepresentativeEmail email = new RepresentativeEmail("john.doe@example.com");
        RepresentativePhoneNumber phoneNumber = new RepresentativePhoneNumber("123456789");
        RepresentativePassword password = new RepresentativePassword("password123");

        assertThrows(IllegalArgumentException.class, () ->
                new CustomerRepresentative(name, email, phoneNumber, null, password));
    }

    @Test
    void ensureMustHavePassword() {
        System.out.println("ensure customer representative must have a password");

        RepresentativeName name = new RepresentativeName("John Doe");
        RepresentativeEmail email = new RepresentativeEmail("john.doe@example.com");
        RepresentativePhoneNumber phoneNumber = new RepresentativePhoneNumber("123456789");
        RepresentativePosition position = new RepresentativePosition("Sales Manager");

        assertThrows(IllegalArgumentException.class, () ->
                new CustomerRepresentative(name, email, phoneNumber, position, null));
    }
}
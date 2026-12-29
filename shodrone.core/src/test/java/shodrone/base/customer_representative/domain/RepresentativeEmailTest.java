package shodrone.base.customer_representative.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepresentativeEmailTest {

    @Test
    void ensureEmailCanBeCreatedWithValidParameters() {
        System.out.println("representative email can be created with valid parameters");
        
        RepresentativeEmail email = new RepresentativeEmail("john.doe@example.com");
        
        assertEquals("john.doe@example.com", email.getRepEmail());
        assertEquals("john.doe@example.com", email.toString());
    }
    
    @Test
    void ensureEmailCannotBeEmpty() {
        System.out.println("representative email cannot be empty");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeEmail(""));
    }
    
    @Test
    void ensureEmailCannotBeNull() {
        System.out.println("representative email cannot be null");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeEmail(null));
    }
    
    @Test
    void ensureEmailMustHaveValidFormat() {
        System.out.println("representative email must have valid format");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeEmail("johndoeexample.com"));
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeEmail("johndoe@"));
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeEmail("@example.com"));
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeEmail("johndoe@example.c"));
    }
}

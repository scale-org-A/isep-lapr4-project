package shodrone.base.customer_representative.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepresentativePasswordTest {

    @Test
    void ensurePasswordCanBeCreatedWithValidParameters() {
        System.out.println("representative password can be created with valid parameters");
        
        RepresentativePassword password = new RepresentativePassword("password123");
        
        assertEquals("password123", password.getRepPassword());
        assertEquals("password123", password.toString());
    }
    
    @Test
    void ensurePasswordCannotBeEmpty() {
        System.out.println("representative password cannot be empty");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePassword(""));
    }
    
    @Test
    void ensurePasswordCannotBeNull() {
        System.out.println("representative password cannot be null");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePassword(null));
    }
    
    @Test
    void ensurePasswordCannotExceedMaxLength() {
        System.out.println("representative password cannot exceed max length");
        
        String longPassword = "a".repeat(51); // 51 characters, exceeding the 50 character limit
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePassword(longPassword));
    }
}

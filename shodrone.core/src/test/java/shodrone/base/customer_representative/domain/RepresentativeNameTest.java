package shodrone.base.customer_representative.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepresentativeNameTest {

    @Test
    void ensureNameCanBeCreatedWithValidParameters() {
        System.out.println("representative name can be created with valid parameters");
        
        RepresentativeName name = new RepresentativeName("John Doe");
        
        assertEquals("John Doe", name.getRepName());
        assertEquals("John Doe", name.toString());
    }
    
    @Test
    void ensureNameCannotBeEmpty() {
        System.out.println("representative name cannot be empty");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeName(""));
    }
    
    @Test
    void ensureNameCannotBeNull() {
        System.out.println("representative name cannot be null");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeName(null));
    }
    
    @Test
    void ensureNameCannotExceedMaxLength() {
        System.out.println("representative name cannot exceed max length");
        
        String longName = "a".repeat(51);
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativeName(longName));
    }
}

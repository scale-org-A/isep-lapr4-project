package shodrone.base.customer_representative.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepresentativePositionTest {

    @Test
    void ensurePositionCanBeCreatedWithValidParameters() {
        System.out.println("representative position can be created with valid parameters");
        
        RepresentativePosition position = new RepresentativePosition("Sales Manager");
        
        assertEquals("Sales Manager", position.getRepPosition());
        assertEquals("Sales Manager", position.toString());
    }
    
    @Test
    void ensurePositionCannotBeEmpty() {
        System.out.println("representative position cannot be empty");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePosition(""));
    }
    
    @Test
    void ensurePositionCannotBeNull() {
        System.out.println("representative position cannot be null");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePosition(null));
    }
    
    @Test
    void ensurePositionCannotExceedMaxLength() {
        System.out.println("representative position cannot exceed max length");
        
        String longPosition = "a".repeat(51);
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePosition(longPosition));
    }
}

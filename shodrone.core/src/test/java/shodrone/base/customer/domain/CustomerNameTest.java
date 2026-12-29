package shodrone.base.customer.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerNameTest {

    @Test
    void ensureValidNameIsAccepted() {
        CustomerName name = new CustomerName("Test Company Ltd.");
        assertEquals("Test Company Ltd.", name.toString());
    }
    
    @Test
    void ensureEmptyNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new CustomerName(""));
    }
    
    @Test
    void ensureTooLongNameIsRejected() {
        // Generate a string that exceeds the maximum length of 100
        String tooLongName = "A".repeat(101);
        
        assertThrows(IllegalArgumentException.class, () -> new CustomerName(tooLongName));
    }
    
    @Test
    void ensureEqualsMethodWorks() {
        CustomerName name1 = new CustomerName("Test Company");
        CustomerName name2 = new CustomerName("Test Company");
        CustomerName name3 = new CustomerName("Different Company");
        
        // Same names should be equal
        assertEquals(name1, name2);
        
        // Different names should not be equal
        assertNotEquals(name1, name3);
        
        // Same object should be equal to itself
        assertEquals(name1, name1);
        
        // Should not be equal to null or different object type
        assertNotEquals(name1, null);
        assertNotEquals(name1, "Test Company");
    }
    
    @Test
    void ensureToStringWorks() {
        CustomerName name = new CustomerName("Test Company");
        assertEquals("Test Company", name.toString());
    }
} 
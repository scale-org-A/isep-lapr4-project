package shodrone.base.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void ensureValidAddressIsAccepted() {
        Address address = new Address(
                "Avenida da Liberdade 123", 
                "Lisboa",
                "Lisboa",
                "1250-147", 
                "Portugal"
        );
        
        assertEquals("Avenida da Liberdade 123", address.getStreet());
        assertEquals("Lisboa", address.getCity());
        assertEquals("1250-147", address.getPostalCode());
        assertEquals("Portugal", address.getCountry());
    }
    
    @Test
    void ensureEmptyFieldsAreRejected() {
        // Empty street
        assertThrows(IllegalArgumentException.class, 
                () -> new Address("", "Lisboa", "Lisboa", "1250-147", "Portugal"));
        
        // Empty city
        assertThrows(IllegalArgumentException.class, 
                () -> new Address("Avenida da Liberdade 123", "", "Lisboa", "1250-147", "Portugal"));

        // Empty state
        assertThrows(IllegalArgumentException.class,
                () -> new Address("Avenida da Liberdade 123", "Lisboa", "", "1250-147", "Portugal"));
        
        // Empty postal code
        assertThrows(IllegalArgumentException.class, 
                () -> new Address("Avenida da Liberdade 123", "Lisboa", "Lisboa", "", "Portugal"));
        
        // Empty country
        assertThrows(IllegalArgumentException.class, 
                () -> new Address("Avenida da Liberdade 123", "Lisboa", "Lisboa", "1250-147", ""));
    }
    
    @Test
    void ensureTooLongFieldsAreRejected() {
        // Generate strings that exceed the maximum length
        String tooLongStreet = "A".repeat(101);  // Street max is 100
        String tooLongCity = "A".repeat(51);     // City max is 50
        String tooLongState = "A".repeat(51);    // State max is 50
        String tooLongPostalCode = "A".repeat(21);  // Postal code max is 20
        String tooLongCountry = "A".repeat(51);  // Country max is 50
        
        // Too long street
        assertThrows(IllegalArgumentException.class, 
                () -> new Address(tooLongStreet, "Lisboa", "Lisboa", "1250-147", "Portugal"));
        
        // Too long city
        assertThrows(IllegalArgumentException.class, 
                () -> new Address("Avenida da Liberdade 123", tooLongCity, "Lisboa", "1250-147", "Portugal"));

        // Too long city
        assertThrows(IllegalArgumentException.class,
                () -> new Address("Avenida da Liberdade 123", "Lisboa", tooLongState, "1250-147", "Portugal"));
        
        // Too long postal code
        assertThrows(IllegalArgumentException.class, 
                () -> new Address("Avenida da Liberdade 123", "Lisboa", "Lisboa", tooLongPostalCode, "Portugal"));
        
        // Too long country
        assertThrows(IllegalArgumentException.class, 
                () -> new Address("Avenida da Liberdade 123", "Lisboa", "Lisboa", "1250-147", tooLongCountry));
    }
    
    @Test
    void ensureEqualsMethodWorks() {
        Address address1 = new Address(
                "Avenida da Liberdade 123", 
                "Lisboa",
                "Lisboa",
                "1250-147", 
                "Portugal"
        );
        
        Address address2 = new Address(
                "Avenida da Liberdade 123", 
                "Lisboa",
                "Lisboa",
                "1250-147", 
                "Portugal"
        );
        
        Address address3 = new Address(
                "Rua Augusta 10", 
                "Lisboa",
                "Lisboa",
                "1100-100", 
                "Portugal"
        );
        
        // Same addresses should be equal
        assertEquals(address1, address2);
        
        // Different addresses should not be equal
        assertNotEquals(address1, address3);
        
        // Same object should be equal to itself
        assertEquals(address1, address1);
        
        // Should not be equal to null or different object type
        assertNotEquals(address1, null);
        assertNotEquals(address1, "Address string");
    }
    
    @Test
    void ensureToStringWorks() {
        Address address = new Address(
                "Avenida da Liberdade 123", 
                "Lisboa",
                "Lisboa",
                "1250-147", 
                "Portugal"
        );
        
        assertEquals("Avenida da Liberdade 123, Lisboa, Lisboa, 1250-147, Portugal", address.toString());
    }
} 
package shodrone.base.customer.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerVATTest {

    @Test
    void ensureValidVATNumberIsAccepted() {
        // Valid European VAT format examples
        CustomerVAT vat1 = new CustomerVAT("PT123456789");
        CustomerVAT vat2 = new CustomerVAT("ES12345678X");
        CustomerVAT vat3 = new CustomerVAT("DE123456789");
        
        assertEquals("PT123456789", vat1.getVatNumber());
        assertEquals("ES12345678X", vat2.getVatNumber());
        assertEquals("DE123456789", vat3.getVatNumber());
    }
    
    @Test
    void ensureInvalidVATNumberIsRejected() {
        // Invalid formats that should be rejected
        assertThrows(IllegalArgumentException.class, () -> new CustomerVAT(""));
        assertThrows(IllegalArgumentException.class, () -> new CustomerVAT("123456789")); // Missing country code
        assertThrows(IllegalArgumentException.class, () -> new CustomerVAT("P123456789")); // Only one letter for country code
        assertThrows(IllegalArgumentException.class, () -> new CustomerVAT("PTX")); // Too short
    }
    
    @Test
    void ensureEqualsMethodWorks() {
        CustomerVAT vat1 = new CustomerVAT("PT123456789");
        CustomerVAT vat2 = new CustomerVAT("PT123456789");
        CustomerVAT vat3 = new CustomerVAT("ES123456789");
        
        // Same VAT numbers should be equal
        assertEquals(vat1, vat2);
        
        // Different VAT numbers should not be equal
        assertNotEquals(vat1, vat3);
        
        // Same object should be equal to itself
        assertEquals(vat1, vat1);
        
        // Should not be equal to null or different object type
        assertNotEquals(vat1, null);
        assertNotEquals(vat1, "PT123456789");
    }
    
    @Test
    void ensureToStringWorks() {
        CustomerVAT vat = new CustomerVAT("PT123456789");
        assertEquals("PT123456789", vat.toString());
    }
} 
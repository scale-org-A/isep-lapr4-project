package shodrone.base.customer_representative.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepresentativePhoneNumberTest {

    @Test
    void ensurePhoneNumberCanBeCreatedWithValidParameters() {
        System.out.println("representative phone number can be created with valid parameters");
        
        RepresentativePhoneNumber phoneNumber = new RepresentativePhoneNumber("123456789");
        
        assertEquals("123456789", phoneNumber.getRepPhoneNumber());
        assertEquals("123456789", phoneNumber.toString());
    }
    
    @Test
    void ensurePhoneNumberCannotBeEmpty() {
        System.out.println("representative phone number cannot be empty");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePhoneNumber(""));
    }
    
    @Test
    void ensurePhoneNumberCannotBeNull() {
        System.out.println("representative phone number cannot be null");
        
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePhoneNumber(null));
    }
    
    @Test
    void ensurePhoneNumberMustContainOnlyDigitsWithOptionalPlusPrefix() {
        System.out.println("representative phone number must contain only digits with optional plus prefix");

        assertThrows(IllegalArgumentException.class, () -> new RepresentativePhoneNumber("123-456-789"));
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePhoneNumber("123abc456"));
        assertThrows(IllegalArgumentException.class, () -> new RepresentativePhoneNumber("(123)456789"));
        
        assertDoesNotThrow(() -> new RepresentativePhoneNumber("123456789"));
        assertDoesNotThrow(() -> new RepresentativePhoneNumber("+351123456789"));
    }
}

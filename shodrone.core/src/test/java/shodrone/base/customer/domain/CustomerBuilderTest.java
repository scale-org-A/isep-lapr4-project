package shodrone.base.customer.domain;

import eapli.framework.general.domain.model.EmailAddress;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerBuilderTest {

    @Test
    void ensureCanBuildCustomerWithRequiredFields() {
        CustomerBuilder builder = new CustomerBuilder();
        
        Customer customer = builder
                .withName("Test Company")
                .withVAT("PT123456789")
                .withAddress("Test Street", "Test City", "Test State","1234-567", "Portugal")
                .withType(CustomerType.REGULAR)
                .build();
        
        assertNotNull(customer);
        assertEquals("Test Company", customer.getCustomerName().getName());
        assertEquals("PT123456789", customer.getCustomerVAT().getVatNumber());
        assertEquals("Test Street, Test City, Test State, 1234-567, Portugal", customer.getCustomerAddress().toString());
        assertEquals(CustomerType.REGULAR, customer.getCustomerType());
    }
    
    @Test
    void ensureCanBuildCustomerWithEmail() {
        CustomerBuilder builder = new CustomerBuilder();
        
        // Using the EmailAddress.valueOf method to create a valid email
        EmailAddress email = EmailAddress.valueOf("info@testcompany.com");
        
        Customer customer = builder
                .withName("Test Company")
                .withVAT("PT123456789")
                .withAddress("Test Street", "Test City", "Test State","1234-567", "Portugal")
                .withType(CustomerType.REGULAR)
                .withEmail(email)
                .build();
        
        assertNotNull(customer);
        assertEquals("Test Company", customer.getCustomerName().getName());
        assertEquals("PT123456789", customer.getCustomerVAT().getVatNumber());
        assertEquals("Test Street, Test City, Test State, 1234-567, Portugal", customer.getCustomerAddress().toString());
        assertEquals(CustomerType.REGULAR, customer.getCustomerType());
        assertEquals(email, customer.getEmail());
    }
    
    @Test
    void ensureBuilderMethodsAreChainable() {
        CustomerBuilder builder = new CustomerBuilder();
        
        // All methods should return the builder for chaining
        assertSame(builder, builder.withName("Test"));
        assertSame(builder, builder.withVAT("PT123456789"));
        assertSame(builder, builder.withAddress("Street", "City", "Test State", "1234", "Country"));
        assertSame(builder, builder.withType(CustomerType.REGULAR));
        assertSame(builder, builder.withEmail(EmailAddress.valueOf("test@example.com")));
    }
} 
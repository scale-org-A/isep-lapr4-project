package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Insurance value object.
 */
@DisplayName("Insurance Tests")
class InsuranceTest {

    @Test
    @DisplayName("Should create insurance with valid amount")
    void shouldCreateInsuranceWithValidAmount() {
        // Arrange & Act
        double amount = 5000.0;
        Insurance insurance = new Insurance(amount);
        
        // Assert
        assertEquals(amount, insurance.getInsuranceAmount());
    }
    
    @Test
    @DisplayName("Should create insurance with zero amount")
    void shouldCreateInsuranceWithZeroAmount() {
        // Arrange & Act
        double amount = 0.0;
        Insurance insurance = new Insurance(amount);
        
        // Assert
        assertEquals(amount, insurance.getInsuranceAmount());
    }
    
    @Test
    @DisplayName("Should create insurance with negative amount")
    void shouldCreateInsuranceWithNegativeAmount() {
        // Arrange & Act
        double amount = -1000.0;
        Insurance insurance = new Insurance(amount);
        
        // Assert
        assertEquals(amount, insurance.getInsuranceAmount());
    }
    
    @Test
    @DisplayName("Should create default insurance with protected constructor")
    void shouldCreateDefaultInsuranceWithProtectedConstructor() {
        // This test verifies the behavior of the protected constructor
        // which is used by the ORM. Since we can't directly call it,
        // we're testing the expected default value indirectly.
        
        // Arrange & Act
        Insurance insurance = new Insurance();
        
        // Assert
        assertEquals(0.0, insurance.getInsuranceAmount());
    }
}

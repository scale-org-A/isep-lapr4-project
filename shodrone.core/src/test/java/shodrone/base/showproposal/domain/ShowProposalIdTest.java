package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ShowProposalId value object.
 */
@DisplayName("ShowProposalId Tests")
class ShowProposalIdTest {

    @Test
    @DisplayName("Should create id with random UUID")
    void shouldCreateIdWithRandomUUID() {
        // Arrange & Act
        ShowProposalId id1 = new ShowProposalId();
        ShowProposalId id2 = new ShowProposalId();
        
        // Assert
        assertNotNull(id1.getValue());
        assertNotNull(id2.getValue());
        assertNotEquals(id1.getValue(), id2.getValue());
    }
    
    @Test
    @DisplayName("Should create id with specified value")
    void shouldCreateIdWithSpecifiedValue() {
        // Arrange & Act
        String value = "test-id-123";
        ShowProposalId id = new ShowProposalId(value);
        
        // Assert
        assertEquals(value, id.getValue());
    }
    
    @Test
    @DisplayName("Should throw exception when creating id with null value")
    void shouldThrowExceptionWhenCreatingIdWithNullValue() {
        // Assert
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalId(null));
    }
    
    @Test
    @DisplayName("Should throw exception when creating id with empty value")
    void shouldThrowExceptionWhenCreatingIdWithEmptyValue() {
        // Assert
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalId(""));
    }
    
    @Test
    @DisplayName("Should throw exception when creating id with blank value")
    void shouldThrowExceptionWhenCreatingIdWithBlankValue() {
        // Assert
        assertThrows(IllegalArgumentException.class, () -> new ShowProposalId("   "));
    }
    
    @Test
    @DisplayName("Should create id using valueOf method")
    void shouldCreateIdUsingValueOfMethod() {
        // Arrange & Act
        String value = "test-id-456";
        ShowProposalId id = ShowProposalId.valueOf(value);
        
        // Assert
        assertEquals(value, id.getValue());
    }
    
    @Test
    @DisplayName("Should be equal when values are the same")
    void shouldBeEqualWhenValuesAreSame() {
        // Arrange
        String value = "same-id-value";
        ShowProposalId id1 = new ShowProposalId(value);
        ShowProposalId id2 = new ShowProposalId(value);
        
        // Assert
        assertEquals(id1, id2);
        assertEquals(id1.hashCode(), id2.hashCode());
    }
    
    @Test
    @DisplayName("Should not be equal when values are different")
    void shouldNotBeEqualWhenValuesAreDifferent() {
        // Arrange
        ShowProposalId id1 = new ShowProposalId("id-1");
        ShowProposalId id2 = new ShowProposalId("id-2");
        
        // Assert
        assertNotEquals(id1, id2);
        assertNotEquals(id1.hashCode(), id2.hashCode());
    }
    
    @Test
    @DisplayName("Should not be equal to null")
    void shouldNotBeEqualToNull() {
        // Arrange
        ShowProposalId id = new ShowProposalId("test-id");
        
        // Assert
        assertNotEquals(id, null);
    }
    
    @Test
    @DisplayName("Should not be equal to different type")
    void shouldNotBeEqualToDifferentType() {
        // Arrange
        ShowProposalId id = new ShowProposalId("test-id");
        
        // Assert
        assertNotEquals(id, "Not a ShowProposalId");
    }
    
    @Test
    @DisplayName("Should generate string representation")
    void shouldGenerateStringRepresentation() {
        // Arrange
        String value = "test-id-789";
        ShowProposalId id = new ShowProposalId(value);
        
        // Act
        String result = id.toString();
        
        // Assert
        assertEquals(value, result);
    }
    
    @Test
    @DisplayName("Should compare ids correctly")
    void shouldCompareIdsCorrectly() {
        // Arrange
        ShowProposalId id1 = new ShowProposalId("a");
        ShowProposalId id2 = new ShowProposalId("b");
        ShowProposalId id3 = new ShowProposalId("a");
        
        // Assert
        assertTrue(id1.compareTo(id2) < 0);
        assertTrue(id2.compareTo(id1) > 0);
        assertEquals(0, id1.compareTo(id3));
    }
}

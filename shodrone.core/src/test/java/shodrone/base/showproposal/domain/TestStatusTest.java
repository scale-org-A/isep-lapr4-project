package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Domain tests for TestStatus enum.
 * Tests all values and behaviors of the TestStatus enum.
 */
@DisplayName("TestStatus Domain Tests")
public class TestStatusTest {

    @Test
    @DisplayName("Should have all expected enum values")
    void shouldHaveAllExpectedEnumValues() {
        // Given & When
        TestStatus[] values = TestStatus.values();

        // Then
        assertEquals(3, values.length);
        assertTrue(containsValue(values, TestStatus.NOT_TESTED));
        assertTrue(containsValue(values, TestStatus.TESTED_SUCCESSFUL));
        assertTrue(containsValue(values, TestStatus.TESTED_FAILED));
    }

    @Test
    @DisplayName("Should have NOT_TESTED as initial status")
    void shouldHaveNotTestedAsInitialStatus() {
        // Given & When
        TestStatus notTested = TestStatus.NOT_TESTED;

        // Then
        assertNotNull(notTested);
        assertEquals("NOT_TESTED", notTested.name());
    }

    @Test
    @DisplayName("Should have TESTED_SUCCESSFUL for successful tests")
    void shouldHaveTestedSuccessfulForSuccessfulTests() {
        // Given & When
        TestStatus testedSuccessful = TestStatus.TESTED_SUCCESSFUL;

        // Then
        assertNotNull(testedSuccessful);
        assertEquals("TESTED_SUCCESSFUL", testedSuccessful.name());
    }

    @Test
    @DisplayName("Should have TESTED_FAILED for failed tests")
    void shouldHaveTestedFailedForFailedTests() {
        // Given & When
        TestStatus testedFailed = TestStatus.TESTED_FAILED;

        // Then
        assertNotNull(testedFailed);
        assertEquals("TESTED_FAILED", testedFailed.name());
    }

    @Test
    @DisplayName("Should support valueOf for all enum values")
    void shouldSupportValueOfForAllEnumValues() {
        // Given & When & Then
        assertEquals(TestStatus.NOT_TESTED, TestStatus.valueOf("NOT_TESTED"));
        assertEquals(TestStatus.TESTED_SUCCESSFUL, TestStatus.valueOf("TESTED_SUCCESSFUL"));
        assertEquals(TestStatus.TESTED_FAILED, TestStatus.valueOf("TESTED_FAILED"));
    }

    @Test
    @DisplayName("Should throw exception for invalid valueOf")
    void shouldThrowExceptionForInvalidValueOf() {
        // Given & When & Then
        assertThrows(IllegalArgumentException.class, () -> TestStatus.valueOf("INVALID_STATUS"));
        assertThrows(IllegalArgumentException.class, () -> TestStatus.valueOf(""));
        assertThrows(IllegalArgumentException.class, () -> TestStatus.valueOf("not_tested"));
        assertThrows(IllegalArgumentException.class, () -> TestStatus.valueOf("TESTED"));
    }

    @Test
    @DisplayName("Should throw exception for null valueOf")
    void shouldThrowExceptionForNullValueOf() {
        // Given & When & Then
        assertThrows(NullPointerException.class, () -> TestStatus.valueOf(null));
    }

    @Test
    @DisplayName("Should have consistent ordinal values")
    void shouldHaveConsistentOrdinalValues() {
        // Given & When & Then
        assertEquals(0, TestStatus.NOT_TESTED.ordinal());
        assertEquals(1, TestStatus.TESTED_SUCCESSFUL.ordinal());
        assertEquals(2, TestStatus.TESTED_FAILED.ordinal());
    }

    @Test
    @DisplayName("Should support comparison operations")
    void shouldSupportComparisonOperations() {
        // Given & When & Then
        assertTrue(TestStatus.NOT_TESTED.compareTo(TestStatus.TESTED_SUCCESSFUL) < 0);
        assertTrue(TestStatus.TESTED_SUCCESSFUL.compareTo(TestStatus.TESTED_FAILED) < 0);
        assertTrue(TestStatus.TESTED_FAILED.compareTo(TestStatus.NOT_TESTED) > 0);
        assertEquals(0, TestStatus.NOT_TESTED.compareTo(TestStatus.NOT_TESTED));
    }

    @Test
    @DisplayName("Should have proper toString representation")
    void shouldHaveProperToStringRepresentation() {
        // Given & When & Then
        assertEquals("NOT_TESTED", TestStatus.NOT_TESTED.toString());
        assertEquals("TESTED_SUCCESSFUL", TestStatus.TESTED_SUCCESSFUL.toString());
        assertEquals("TESTED_FAILED", TestStatus.TESTED_FAILED.toString());
    }

    @Test
    @DisplayName("Should support equality operations")
    void shouldSupportEqualityOperations() {
        // Given & When & Then
        assertEquals(TestStatus.NOT_TESTED, TestStatus.NOT_TESTED);
        assertEquals(TestStatus.TESTED_SUCCESSFUL, TestStatus.TESTED_SUCCESSFUL);
        assertEquals(TestStatus.TESTED_FAILED, TestStatus.TESTED_FAILED);
        
        assertNotEquals(TestStatus.NOT_TESTED, TestStatus.TESTED_SUCCESSFUL);
        assertNotEquals(TestStatus.TESTED_SUCCESSFUL, TestStatus.TESTED_FAILED);
        assertNotEquals(TestStatus.TESTED_FAILED, TestStatus.NOT_TESTED);
    }

    @Test
    @DisplayName("Should have consistent hashCode")
    void shouldHaveConsistentHashCode() {
        // Given & When & Then
        assertEquals(TestStatus.NOT_TESTED.hashCode(), TestStatus.NOT_TESTED.hashCode());
        assertEquals(TestStatus.TESTED_SUCCESSFUL.hashCode(), TestStatus.TESTED_SUCCESSFUL.hashCode());
        assertEquals(TestStatus.TESTED_FAILED.hashCode(), TestStatus.TESTED_FAILED.hashCode());
        
        assertNotEquals(TestStatus.NOT_TESTED.hashCode(), TestStatus.TESTED_SUCCESSFUL.hashCode());
        assertNotEquals(TestStatus.TESTED_SUCCESSFUL.hashCode(), TestStatus.TESTED_FAILED.hashCode());
    }

    @Test
    @DisplayName("Should be usable in switch statements")
    void shouldBeUsableInSwitchStatements() {
        // Given
        TestStatus[] statuses = {TestStatus.NOT_TESTED, TestStatus.TESTED_SUCCESSFUL, TestStatus.TESTED_FAILED};
        
        for (TestStatus status : statuses) {
            // When
            String result = switch (status) {
                case NOT_TESTED -> "Not tested yet";
                case TESTED_SUCCESSFUL -> "Test passed";
                case TESTED_FAILED -> "Test failed";
            };
            
            // Then
            assertNotNull(result);
            assertFalse(result.isEmpty());
        }
    }

    @Test
    @DisplayName("Should represent logical test progression")
    void shouldRepresentLogicalTestProgression() {
        // Given & When & Then
        // NOT_TESTED should come first (ordinal 0)
        assertEquals(0, TestStatus.NOT_TESTED.ordinal());
        
        // TESTED_SUCCESSFUL should come after NOT_TESTED
        assertTrue(TestStatus.TESTED_SUCCESSFUL.ordinal() > TestStatus.NOT_TESTED.ordinal());
        
        // TESTED_FAILED should come after NOT_TESTED
        assertTrue(TestStatus.TESTED_FAILED.ordinal() > TestStatus.NOT_TESTED.ordinal());
    }

    @Test
    @DisplayName("Should handle enum array operations")
    void shouldHandleEnumArrayOperations() {
        // Given
        TestStatus[] values = TestStatus.values();
        
        // When & Then
        assertNotNull(values);
        assertEquals(3, values.length);
        
        // Verify array contains all expected values
        boolean hasNotTested = false;
        boolean hasTestedSuccessful = false;
        boolean hasTestedFailed = false;
        
        for (TestStatus status : values) {
            switch (status) {
                case NOT_TESTED -> hasNotTested = true;
                case TESTED_SUCCESSFUL -> hasTestedSuccessful = true;
                case TESTED_FAILED -> hasTestedFailed = true;
            }
        }
        
        assertTrue(hasNotTested);
        assertTrue(hasTestedSuccessful);
        assertTrue(hasTestedFailed);
    }

    /**
     * Helper method to check if an array contains a specific value
     */
    private boolean containsValue(TestStatus[] values, TestStatus target) {
        for (TestStatus value : values) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }
} 
package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Domain tests for ShowProposalStatus enum.
 * Tests all values and behaviors of the ShowProposalStatus enum.
 */
@DisplayName("ShowProposalStatus Domain Tests")
public class ShowProposalStatusTest {



    @Test
    @DisplayName("Should have DRAFT as initial status")
    void shouldHaveDraftAsInitialStatus() {
        // Given & When
        ShowProposalStatus draft = ShowProposalStatus.DRAFT;

        // Then
        assertNotNull(draft);
        assertEquals("DRAFT", draft.name());
    }

    @Test
    @DisplayName("Should have WAITING for customer response")
    void shouldHaveWaitingForCustomerResponse() {
        // Given & When
        ShowProposalStatus waiting = ShowProposalStatus.WAITING;

        // Then
        assertNotNull(waiting);
        assertEquals("WAITING", waiting.name());
    }

    @Test
    @DisplayName("Should have ACCEPTEDBYCUSTOMER for customer acceptance")
    void shouldHaveAcceptedByCustomerForCustomerAcceptance() {
        // Given & When
        ShowProposalStatus acceptedByCustomer = ShowProposalStatus.ACCEPTEDBYCUSTOMER;

        // Then
        assertNotNull(acceptedByCustomer);
        assertEquals("ACCEPTEDBYCUSTOMER", acceptedByCustomer.name());
    }

    @Test
    @DisplayName("Should have ACCEPTED for final acceptance")
    void shouldHaveAcceptedForFinalAcceptance() {
        // Given & When
        ShowProposalStatus accepted = ShowProposalStatus.ACCEPTED;

        // Then
        assertNotNull(accepted);
        assertEquals("ACCEPTED", accepted.name());
    }

    @Test
    @DisplayName("Should have REJECTEDBYCUSTOMER for customer rejection")
    void shouldHaveRejectedByCustomerForCustomerRejection() {
        // Given & When
        ShowProposalStatus rejectedByCustomer = ShowProposalStatus.REJECTEDBYCUSTOMER;

        // Then
        assertNotNull(rejectedByCustomer);
        assertEquals("REJECTEDBYCUSTOMER", rejectedByCustomer.name());
    }

    @Test
    @DisplayName("Should have REJECTED for final rejection")
    void shouldHaveRejectedForFinalRejection() {
        // Given & When
        ShowProposalStatus rejected = ShowProposalStatus.REJECTED;

        // Then
        assertNotNull(rejected);
        assertEquals("REJECTED", rejected.name());
    }

    @Test
    @DisplayName("Should have CANCELED for canceled proposals")
    void shouldHaveCanceledForCanceledProposals() {
        // Given & When
        ShowProposalStatus canceled = ShowProposalStatus.CANCELED;

        // Then
        assertNotNull(canceled);
        assertEquals("CANCELED", canceled.name());
    }

    @Test
    @DisplayName("Should support valueOf for all enum values")
    void shouldSupportValueOfForAllEnumValues() {
        // Given & When & Then
        assertEquals(ShowProposalStatus.DRAFT, ShowProposalStatus.valueOf("DRAFT"));
        assertEquals(ShowProposalStatus.WAITING, ShowProposalStatus.valueOf("WAITING"));
        assertEquals(ShowProposalStatus.ACCEPTEDBYCUSTOMER, ShowProposalStatus.valueOf("ACCEPTEDBYCUSTOMER"));
        assertEquals(ShowProposalStatus.ACCEPTED, ShowProposalStatus.valueOf("ACCEPTED"));
        assertEquals(ShowProposalStatus.REJECTEDBYCUSTOMER, ShowProposalStatus.valueOf("REJECTEDBYCUSTOMER"));
        assertEquals(ShowProposalStatus.REJECTED, ShowProposalStatus.valueOf("REJECTED"));
        assertEquals(ShowProposalStatus.CANCELED, ShowProposalStatus.valueOf("CANCELED"));
    }

    @Test
    @DisplayName("Should throw exception for invalid valueOf")
    void shouldThrowExceptionForInvalidValueOf() {
        // Given & When & Then
        assertThrows(IllegalArgumentException.class, () -> ShowProposalStatus.valueOf("INVALID_STATUS"));
        assertThrows(IllegalArgumentException.class, () -> ShowProposalStatus.valueOf(""));
        assertThrows(IllegalArgumentException.class, () -> ShowProposalStatus.valueOf("draft"));
        assertThrows(IllegalArgumentException.class, () -> ShowProposalStatus.valueOf("PENDING"));
    }

    @Test
    @DisplayName("Should throw exception for null valueOf")
    void shouldThrowExceptionForNullValueOf() {
        // Given & When & Then
        assertThrows(NullPointerException.class, () -> ShowProposalStatus.valueOf(null));
    }

    @Test
    @DisplayName("Should have consistent ordinal values")
    void shouldHaveConsistentOrdinalValues() {
        // Given & When & Then
        assertEquals(0, ShowProposalStatus.DRAFT.ordinal());
        assertEquals(1, ShowProposalStatus.WAITING.ordinal());
        assertEquals(2, ShowProposalStatus.ACCEPTEDBYCUSTOMER.ordinal());
        assertEquals(3, ShowProposalStatus.ACCEPTED.ordinal());
        assertEquals(4, ShowProposalStatus.REJECTEDBYCUSTOMER.ordinal());
        assertEquals(5, ShowProposalStatus.REJECTED.ordinal());
        assertEquals(6, ShowProposalStatus.CANCELED.ordinal());
    }

    @Test
    @DisplayName("Should support fromString method for all valid statuses")
    void shouldSupportFromStringMethodForAllValidStatuses() {
        // Given & When & Then
        assertEquals(ShowProposalStatus.DRAFT, ShowProposalStatus.fromString("draft"));
        assertEquals(ShowProposalStatus.WAITING, ShowProposalStatus.fromString("waiting accept"));
        assertEquals(ShowProposalStatus.ACCEPTEDBYCUSTOMER, ShowProposalStatus.fromString("accepted by customer"));
        assertEquals(ShowProposalStatus.ACCEPTED, ShowProposalStatus.fromString("accepted"));
        assertEquals(ShowProposalStatus.REJECTEDBYCUSTOMER, ShowProposalStatus.fromString("rejected by customer"));
        assertEquals(ShowProposalStatus.REJECTED, ShowProposalStatus.fromString("rejected"));
        assertEquals(ShowProposalStatus.CANCELED, ShowProposalStatus.fromString("canceled"));
    }




    @Test
    @DisplayName("Should support comparison operations")
    void shouldSupportComparisonOperations() {
        // Given & When & Then
        assertTrue(ShowProposalStatus.DRAFT.compareTo(ShowProposalStatus.WAITING) < 0);
        assertTrue(ShowProposalStatus.WAITING.compareTo(ShowProposalStatus.ACCEPTEDBYCUSTOMER) < 0);
        assertTrue(ShowProposalStatus.ACCEPTEDBYCUSTOMER.compareTo(ShowProposalStatus.ACCEPTED) < 0);
        assertTrue(ShowProposalStatus.ACCEPTED.compareTo(ShowProposalStatus.DRAFT) > 0);
        assertEquals(0, ShowProposalStatus.DRAFT.compareTo(ShowProposalStatus.DRAFT));
    }

    @Test
    @DisplayName("Should have proper toString representation")
    void shouldHaveProperToStringRepresentation() {
        // Given & When & Then
        assertEquals("DRAFT", ShowProposalStatus.DRAFT.toString());
        assertEquals("WAITING", ShowProposalStatus.WAITING.toString());
        assertEquals("ACCEPTEDBYCUSTOMER", ShowProposalStatus.ACCEPTEDBYCUSTOMER.toString());
        assertEquals("ACCEPTED", ShowProposalStatus.ACCEPTED.toString());
        assertEquals("REJECTEDBYCUSTOMER", ShowProposalStatus.REJECTEDBYCUSTOMER.toString());
        assertEquals("REJECTED", ShowProposalStatus.REJECTED.toString());
        assertEquals("CANCELED", ShowProposalStatus.CANCELED.toString());
    }

    @Test
    @DisplayName("Should support equality operations")
    void shouldSupportEqualityOperations() {
        // Given & When & Then
        assertEquals(ShowProposalStatus.DRAFT, ShowProposalStatus.DRAFT);
        assertEquals(ShowProposalStatus.WAITING, ShowProposalStatus.WAITING);
        assertEquals(ShowProposalStatus.ACCEPTED, ShowProposalStatus.ACCEPTED);
        
        assertNotEquals(ShowProposalStatus.DRAFT, ShowProposalStatus.WAITING);
        assertNotEquals(ShowProposalStatus.ACCEPTED, ShowProposalStatus.REJECTED);
        assertNotEquals(ShowProposalStatus.ACCEPTEDBYCUSTOMER, ShowProposalStatus.REJECTEDBYCUSTOMER);
    }

    @Test
    @DisplayName("Should have consistent hashCode")
    void shouldHaveConsistentHashCode() {
        // Given & When & Then
        assertEquals(ShowProposalStatus.DRAFT.hashCode(), ShowProposalStatus.DRAFT.hashCode());
        assertEquals(ShowProposalStatus.ACCEPTED.hashCode(), ShowProposalStatus.ACCEPTED.hashCode());
        
        assertNotEquals(ShowProposalStatus.DRAFT.hashCode(), ShowProposalStatus.WAITING.hashCode());
        assertNotEquals(ShowProposalStatus.ACCEPTED.hashCode(), ShowProposalStatus.REJECTED.hashCode());
    }

    @Test
    @DisplayName("Should be usable in switch statements")
    void shouldBeUsableInSwitchStatements() {
        // Given
        ShowProposalStatus[] statuses = ShowProposalStatus.values();
        
        for (ShowProposalStatus status : statuses) {
            // When
            String result = switch (status) {
                case DRAFT -> "In draft";
                case WAITING -> "Waiting for customer";
                case ACCEPTEDBYCUSTOMER -> "Accepted by customer";
                case ACCEPTED -> "Fully accepted";
                case REJECTEDBYCUSTOMER -> "Rejected by customer";
                case REJECTED -> "Fully rejected";
                case CANCELED -> "Canceled";
            };
            
            // Then
            assertNotNull(result);
            assertFalse(result.isEmpty());
        }
    }

    @Test
    @DisplayName("Should represent logical proposal workflow")
    void shouldRepresentLogicalProposalWorkflow() {
        // Given & When & Then
        // DRAFT should come first (ordinal 0)
        assertEquals(0, ShowProposalStatus.DRAFT.ordinal());
        
        // WAITING should come after DRAFT
        assertTrue(ShowProposalStatus.WAITING.ordinal() > ShowProposalStatus.DRAFT.ordinal());
        
        // ACCEPTEDBYCUSTOMER should come after WAITING
        assertTrue(ShowProposalStatus.ACCEPTEDBYCUSTOMER.ordinal() > ShowProposalStatus.WAITING.ordinal());
        
        // ACCEPTED should come after ACCEPTEDBYCUSTOMER
        assertTrue(ShowProposalStatus.ACCEPTED.ordinal() > ShowProposalStatus.ACCEPTEDBYCUSTOMER.ordinal());
    }

    @Test
    @DisplayName("Should handle case insensitive fromString operations")
    void shouldHandleCaseInsensitiveFromStringOperations() {
        // Given & When & Then
        assertEquals(ShowProposalStatus.DRAFT, ShowProposalStatus.fromString("DRAFT"));
        assertEquals(ShowProposalStatus.DRAFT, ShowProposalStatus.fromString("Draft"));
        assertEquals(ShowProposalStatus.DRAFT, ShowProposalStatus.fromString("dRaFt"));
        
        assertEquals(ShowProposalStatus.ACCEPTED, ShowProposalStatus.fromString("ACCEPTED"));
        assertEquals(ShowProposalStatus.ACCEPTED, ShowProposalStatus.fromString("Accepted"));
        assertEquals(ShowProposalStatus.ACCEPTED, ShowProposalStatus.fromString("aCcEpTeD"));
    }

    @Test
    @DisplayName("Should handle enum array operations")
    void shouldHandleEnumArrayOperations() {
        // Given
        ShowProposalStatus[] values = ShowProposalStatus.values();
        
        // When & Then
        assertNotNull(values);
        assertEquals(7, values.length);
        
        // Verify array contains all expected values
        boolean hasDraft = false;
        boolean hasWaiting = false;
        boolean hasAcceptedByCustomer = false;
        boolean hasAccepted = false;
        boolean hasRejectedByCustomer = false;
        boolean hasRejected = false;
        boolean hasCanceled = false;
        
        for (ShowProposalStatus status : values) {
            switch (status) {
                case DRAFT -> hasDraft = true;
                case WAITING -> hasWaiting = true;
                case ACCEPTEDBYCUSTOMER -> hasAcceptedByCustomer = true;
                case ACCEPTED -> hasAccepted = true;
                case REJECTEDBYCUSTOMER -> hasRejectedByCustomer = true;
                case REJECTED -> hasRejected = true;
                case CANCELED -> hasCanceled = true;
            }
        }
        
        assertTrue(hasDraft);
        assertTrue(hasWaiting);
        assertTrue(hasAcceptedByCustomer);
        assertTrue(hasAccepted);
        assertTrue(hasRejectedByCustomer);
        assertTrue(hasRejected);
        assertTrue(hasCanceled);
    }

    /**
     * Helper method to check if an array contains a specific value
     */
    private boolean containsValue(ShowProposalStatus[] values, ShowProposalStatus target) {
        for (ShowProposalStatus value : values) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }
} 
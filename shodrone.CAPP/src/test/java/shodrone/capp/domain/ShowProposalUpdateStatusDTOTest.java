package shodrone.capp.domain;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for ShowProposalUpdateStatusDTO record.
 * Tests validation annotations, construction, and business logic.
 */
@DisplayName("ShowProposalUpdateStatusDTO Domain Tests")
public class ShowProposalUpdateStatusDTOTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Nested
    @DisplayName("Record Construction Tests")
    class RecordConstructionTests {

        @Test
        @DisplayName("Should create record with valid status and feedback")
        void shouldCreateRecordWithValidStatusAndFeedback() {
            // Given
            String status = "accepted by customer";
            String feedback = "Great proposal, we love it!";

            // When
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO(status, feedback);

            // Then
            assertNotNull(dto);
            assertEquals(status, dto.status());
            assertEquals(feedback, dto.feedback());
        }

        @Test
        @DisplayName("Should create record with valid status and null feedback")
        void shouldCreateRecordWithValidStatusAndNullFeedback() {
            // Given
            String status = "rejected by csutomer";
            String feedback = null;

            // When
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO(status, feedback);

            // Then
            assertNotNull(dto);
            assertEquals(status, dto.status());
            assertNull(dto.feedback());
        }

        @Test
        @DisplayName("Should create record with valid status and empty feedback")
        void shouldCreateRecordWithValidStatusAndEmptyFeedback() {
            // Given
            String status = "accepted by customer";
            String feedback = "";

            // When
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO(status, feedback);

            // Then
            assertNotNull(dto);
            assertEquals(status, dto.status());
            assertEquals(feedback, dto.feedback());
        }
    }

    @Nested
    @DisplayName("Validation Tests")
    class ValidationTests {

        @Test
        @DisplayName("Should pass validation with 'accepted by customer' status")
        void shouldPassValidationWithAcceptedByCustomerStatus() {
            // Given
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("accepted by customer", "Great!");

            // When
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);

            // Then
            assertTrue(violations.isEmpty());
        }

        @Test
        @DisplayName("Should pass validation with 'rejected by csutomer' status")
        void shouldPassValidationWithRejectedByCustomerStatus() {
            // Given
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("rejected by csutomer", "Not suitable");

            // When
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);

            // Then
            assertTrue(violations.isEmpty());
        }

        @Test
        @DisplayName("Should fail validation with invalid status")
        void shouldFailValidationWithInvalidStatus() {
            // Given
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("pending", "Waiting for review");

            // When
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);

            // Then
            assertFalse(violations.isEmpty());
            assertEquals(1, violations.size());
            
            ConstraintViolation<ShowProposalUpdateStatusDTO> violation = violations.iterator().next();
            assertEquals("Value must be 'accepted' or 'rejected'", violation.getMessage());
            assertEquals("status", violation.getPropertyPath().toString());
        }

        @Test
        @DisplayName("Should fail validation with null status")
        void shouldFailValidationWithNullStatus() {
            // Given
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO(null, "Some feedback");

            // When
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);

            // Then
            assertFalse(violations.isEmpty());
            assertEquals(1, violations.size());
            
            ConstraintViolation<ShowProposalUpdateStatusDTO> violation = violations.iterator().next();
            assertEquals("A status of 'accepted' or 'rejected' must be provided", violation.getMessage());
            assertEquals("status", violation.getPropertyPath().toString());
        }

        @Test
        @DisplayName("Should fail validation with empty status")
        void shouldFailValidationWithEmptyStatus() {
            // Given
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("", "Some feedback");

            // When
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);

            // Then
            assertFalse(violations.isEmpty());
            assertEquals(2, violations.size()); // Both @NotBlank and @Pattern will fail
            
            boolean hasNotBlankViolation = violations.stream()
                .anyMatch(v -> v.getMessage().equals("A status of 'accepted' or 'rejected' must be provided"));
            boolean hasPatternViolation = violations.stream()
                .anyMatch(v -> v.getMessage().equals("Value must be 'accepted' or 'rejected'"));
            
            assertTrue(hasNotBlankViolation);
            assertTrue(hasPatternViolation);
        }

        @Test
        @DisplayName("Should fail validation with whitespace-only status")
        void shouldFailValidationWithWhitespaceOnlyStatus() {
            // Given
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("   ", "Some feedback");

            // When
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);

            // Then
            assertFalse(violations.isEmpty());
            assertEquals(2, violations.size()); // Both @NotBlank and @Pattern will fail
        }

        @Test
        @DisplayName("Should fail validation with case-sensitive status mismatch")
        void shouldFailValidationWithCaseSensitiveStatusMismatch() {
            // Given - Testing case sensitivity
            ShowProposalUpdateStatusDTO dto1 = new ShowProposalUpdateStatusDTO("ACCEPTED BY CUSTOMER", "Great!");
            ShowProposalUpdateStatusDTO dto2 = new ShowProposalUpdateStatusDTO("Accepted By Customer", "Great!");
            ShowProposalUpdateStatusDTO dto3 = new ShowProposalUpdateStatusDTO("REJECTED BY CSUTOMER", "Not good");

            // When
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations1 = validator.validate(dto1);
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations2 = validator.validate(dto2);
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations3 = validator.validate(dto3);

            // Then
            assertFalse(violations1.isEmpty());
            assertFalse(violations2.isEmpty());
            assertFalse(violations3.isEmpty());
        }

        @Test
        @DisplayName("Should fail validation with similar but incorrect status values")
        void shouldFailValidationWithSimilarButIncorrectStatusValues() {
            // Given - Testing similar but incorrect values
            String[] invalidStatuses = {
                "accepted",
                "rejected",
                "accepted by client",
                "rejected by client",
                "accepted by customer ",  // trailing space
                " accepted by customer",  // leading space
                "rejected by customer",   // correct spelling
                "accepted by csutomer",   // wrong combination
            };

            for (String status : invalidStatuses) {
                // When
                ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO(status, "feedback");
                Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);

                // Then
                assertFalse(violations.isEmpty(), "Status '" + status + "' should be invalid");
            }
        }

        @Test
        @DisplayName("Should not validate feedback field")
        void shouldNotValidateFeedbackField() {
            // Given - Testing that feedback has no validation constraints
            String[] feedbackValues = {
                null,
                "",
                "   ",
                "Valid feedback",
                "Very long feedback that exceeds normal limits and contains special characters !@#$%^&*()",
                "Feedback with\nnewlines\nand\ttabs"
            };

            for (String feedback : feedbackValues) {
                // When
                ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("accepted by customer", feedback);
                Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);

                // Then
                assertTrue(violations.isEmpty(), "Feedback '" + feedback + "' should not cause validation errors");
            }
        }
    }

    @Nested
    @DisplayName("Record Behavior Tests")
    class RecordBehaviorTests {

        @Test
        @DisplayName("Should implement equals correctly")
        void shouldImplementEqualsCorrectly() {
            // Given
            ShowProposalUpdateStatusDTO dto1 = new ShowProposalUpdateStatusDTO("accepted by customer", "Great!");
            ShowProposalUpdateStatusDTO dto2 = new ShowProposalUpdateStatusDTO("accepted by customer", "Great!");
            ShowProposalUpdateStatusDTO dto3 = new ShowProposalUpdateStatusDTO("rejected by csutomer", "Not good");
            ShowProposalUpdateStatusDTO dto4 = new ShowProposalUpdateStatusDTO("accepted by customer", "Different feedback");

            // When & Then
            assertEquals(dto1, dto2);
            assertNotEquals(dto1, dto3);
            assertNotEquals(dto1, dto4);
            assertNotEquals(dto1, null);
            assertNotEquals(dto1, "not a dto");
        }

        @Test
        @DisplayName("Should implement hashCode correctly")
        void shouldImplementHashCodeCorrectly() {
            // Given
            ShowProposalUpdateStatusDTO dto1 = new ShowProposalUpdateStatusDTO("accepted by customer", "Great!");
            ShowProposalUpdateStatusDTO dto2 = new ShowProposalUpdateStatusDTO("accepted by customer", "Great!");
            ShowProposalUpdateStatusDTO dto3 = new ShowProposalUpdateStatusDTO("rejected by csutomer", "Not good");

            // When & Then
            assertEquals(dto1.hashCode(), dto2.hashCode());
            assertNotEquals(dto1.hashCode(), dto3.hashCode());
        }

        @Test
        @DisplayName("Should implement toString correctly")
        void shouldImplementToStringCorrectly() {
            // Given
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("accepted by customer", "Great proposal!");

            // When
            String toString = dto.toString();

            // Then
            assertNotNull(toString);
            assertTrue(toString.contains("accepted by customer"));
            assertTrue(toString.contains("Great proposal!"));
            assertTrue(toString.contains("ShowProposalUpdateStatusDTO"));
        }

        @Test
        @DisplayName("Should handle null feedback in toString")
        void shouldHandleNullFeedbackInToString() {
            // Given
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("rejected by csutomer", null);

            // When
            String toString = dto.toString();

            // Then
            assertNotNull(toString);
            assertTrue(toString.contains("rejected by csutomer"));
            assertTrue(toString.contains("null") || toString.contains("feedback=null"));
        }
    }

    @Nested
    @DisplayName("Business Logic Tests")
    class BusinessLogicTests {

        @Test
        @DisplayName("Should represent customer acceptance correctly")
        void shouldRepresentCustomerAcceptanceCorrectly() {
            // Given
            ShowProposalUpdateStatusDTO acceptedDto = new ShowProposalUpdateStatusDTO("accepted by customer", "We love this proposal!");

            // When & Then
            assertEquals("accepted by customer", acceptedDto.status());
            assertEquals("We love this proposal!", acceptedDto.feedback());
        }

        @Test
        @DisplayName("Should represent customer rejection correctly")
        void shouldRepresentCustomerRejectionCorrectly() {
            // Given
            ShowProposalUpdateStatusDTO rejectedDto = new ShowProposalUpdateStatusDTO("rejected by csutomer", "This doesn't meet our requirements");

            // When & Then
            assertEquals("rejected by csutomer", rejectedDto.status());
            assertEquals("This doesn't meet our requirements", rejectedDto.feedback());
        }

        @Test
        @DisplayName("Should handle rejection without feedback")
        void shouldHandleRejectionWithoutFeedback() {
            // Given
            ShowProposalUpdateStatusDTO rejectedDto = new ShowProposalUpdateStatusDTO("rejected by csutomer", null);

            // When & Then
            assertEquals("rejected by csutomer", rejectedDto.status());
            assertNull(rejectedDto.feedback());
        }

        @Test
        @DisplayName("Should handle acceptance with detailed feedback")
        void shouldHandleAcceptanceWithDetailedFeedback() {
            // Given
            String detailedFeedback = "This proposal perfectly matches our vision. The drone formations are spectacular and the timing is perfect for our event. We're excited to proceed!";
            ShowProposalUpdateStatusDTO acceptedDto = new ShowProposalUpdateStatusDTO("accepted by customer", detailedFeedback);

            // When & Then
            assertEquals("accepted by customer", acceptedDto.status());
            assertEquals(detailedFeedback, acceptedDto.feedback());
        }
    }

    @Nested
    @DisplayName("Edge Cases Tests")
    class EdgeCasesTests {

        @Test
        @DisplayName("Should handle record with both null values")
        void shouldHandleRecordWithBothNullValues() {
            // Given & When
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO(null, null);

            // Then
            assertNotNull(dto);
            assertNull(dto.status());
            assertNull(dto.feedback());
            
            // Validation should fail for null status
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);
            assertFalse(violations.isEmpty());
        }

        @Test
        @DisplayName("Should handle record with empty strings")
        void shouldHandleRecordWithEmptyStrings() {
            // Given & When
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("", "");

            // Then
            assertNotNull(dto);
            assertEquals("", dto.status());
            assertEquals("", dto.feedback());
            
            // Validation should fail for empty status
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);
            assertFalse(violations.isEmpty());
        }

        @Test
        @DisplayName("Should handle record with very long feedback")
        void shouldHandleRecordWithVeryLongFeedback() {
            // Given
            String longFeedback = "A".repeat(10000); // Very long feedback
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("accepted by customer", longFeedback);

            // When & Then
            assertEquals("accepted by customer", dto.status());
            assertEquals(longFeedback, dto.feedback());
            assertEquals(10000, dto.feedback().length());
            
            // Should still pass validation (no length constraint on feedback)
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);
            assertTrue(violations.isEmpty());
        }

        @Test
        @DisplayName("Should handle record with special characters in feedback")
        void shouldHandleRecordWithSpecialCharactersInFeedback() {
            // Given
            String specialFeedback = "Feedback with special chars: !@#$%^&*()_+-=[]{}|;':\",./<>?`~";
            ShowProposalUpdateStatusDTO dto = new ShowProposalUpdateStatusDTO("rejected by csutomer", specialFeedback);

            // When & Then
            assertEquals("rejected by csutomer", dto.status());
            assertEquals(specialFeedback, dto.feedback());
            
            // Should pass validation
            Set<ConstraintViolation<ShowProposalUpdateStatusDTO>> violations = validator.validate(dto);
            assertTrue(violations.isEmpty());
        }
    }
} 
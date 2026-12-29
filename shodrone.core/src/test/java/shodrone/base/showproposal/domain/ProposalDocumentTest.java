package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Domain tests for ProposalDocument value object.
 * Tests all business rules and behaviors of the ProposalDocument class.
 */
@DisplayName("ProposalDocument Domain Tests")
public class ProposalDocumentTest {

    private ProposalDocument proposalDocument;
    private final String validDocument = "This is a valid proposal document content";

    @BeforeEach
    void setUp() {
        proposalDocument = new ProposalDocument(validDocument);
    }

    @Test
    @DisplayName("Should create ProposalDocument with valid document content")
    void shouldCreateProposalDocumentWithValidContent() {
        // Given & When
        ProposalDocument document = new ProposalDocument(validDocument);

        // Then
        assertEquals(validDocument, document.getDocument());
        assertFalse(document.isSent());
        assertNull(document.getSentDate());
    }

    @Test
    @DisplayName("Should create ProposalDocument with empty content")
    void shouldCreateProposalDocumentWithEmptyContent() {
        // Given & When
        ProposalDocument document = new ProposalDocument("");

        // Then
        assertEquals("", document.getDocument());
        assertFalse(document.isSent());
        assertNull(document.getSentDate());
    }

    @Test
    @DisplayName("Should create ProposalDocument with null content")
    void shouldCreateProposalDocumentWithNullContent() {
        // Given & When
        ProposalDocument document = new ProposalDocument(null);

        // Then
        assertNull(document.getDocument());
        assertFalse(document.isSent());
        assertNull(document.getSentDate());
    }

    @Test
    @DisplayName("Should change status to sent")
    void shouldChangeStatusToSent() {
        // Given
        assertFalse(proposalDocument.isSent());

        // When
        proposalDocument.changeStatus();

        // Then
        assertTrue(proposalDocument.isSent());
    }

    @Test
    @DisplayName("Should update sent date")
    void shouldUpdateSentDate() {
        // Given
        LocalDate sentDate = LocalDate.now();
        assertNull(proposalDocument.getSentDate());

        // When
        proposalDocument.updateSentDate(sentDate);

        // Then
        assertEquals(sentDate, proposalDocument.getSentDate());
    }

    @Test
    @DisplayName("Should update sent date with null value")
    void shouldUpdateSentDateWithNull() {
        // Given
        proposalDocument.updateSentDate(LocalDate.now());
        assertNotNull(proposalDocument.getSentDate());

        // When
        proposalDocument.updateSentDate(null);

        // Then
        assertNull(proposalDocument.getSentDate());
    }

    @Test
    @DisplayName("Should be equal when documents have same content")
    void shouldBeEqualWhenDocumentsHaveSameContent() {
        // Given
        ProposalDocument document1 = new ProposalDocument(validDocument);
        ProposalDocument document2 = new ProposalDocument(validDocument);

        // When & Then
        assertEquals(document1, document2);
        assertEquals(document1.hashCode(), document2.hashCode());
    }

    @Test
    @DisplayName("Should not be equal when documents have different content")
    void shouldNotBeEqualWhenDocumentsHaveDifferentContent() {
        // Given
        ProposalDocument document1 = new ProposalDocument(validDocument);
        ProposalDocument document2 = new ProposalDocument("Different content");

        // When & Then
        assertNotEquals(document1, document2);
        assertNotEquals(document1.hashCode(), document2.hashCode());
    }

    @Test
    @DisplayName("Should not be equal to null")
    void shouldNotBeEqualToNull() {
        // Given & When & Then
        assertNotEquals(proposalDocument, null);
    }

    @Test
    @DisplayName("Should not be equal to different class")
    void shouldNotBeEqualToDifferentClass() {
        // Given & When & Then
        assertNotEquals(proposalDocument, "String object");
    }

    @Test
    @DisplayName("Should be equal to itself")
    void shouldBeEqualToItself() {
        // Given & When & Then
        assertEquals(proposalDocument, proposalDocument);
    }

    @Test
    @DisplayName("Should have consistent toString representation")
    void shouldHaveConsistentToStringRepresentation() {
        // Given & When
        String toString = proposalDocument.toString();

        // Then
        assertNotNull(toString);
        assertTrue(toString.contains("Document:"));
        assertTrue(toString.contains(validDocument));
    }

    @Test
    @DisplayName("Should handle complete workflow - create, change status, update date")
    void shouldHandleCompleteWorkflow() {
        // Given
        LocalDate sentDate = LocalDate.now();

        // When
        proposalDocument.changeStatus();
        proposalDocument.updateSentDate(sentDate);

        // Then
        assertTrue(proposalDocument.isSent());
        assertEquals(sentDate, proposalDocument.getSentDate());
        assertEquals(validDocument, proposalDocument.getDocument());
    }

    @Test
    @DisplayName("Should handle multiple status changes")
    void shouldHandleMultipleStatusChanges() {
        // Given
        assertFalse(proposalDocument.isSent());

        // When
        proposalDocument.changeStatus();
        proposalDocument.changeStatus(); // Second call should not affect

        // Then
        assertTrue(proposalDocument.isSent());
    }

    @Test
    @DisplayName("Should handle multiple date updates")
    void shouldHandleMultipleDateUpdates() {
        // Given
        LocalDate firstDate = LocalDate.now();
        LocalDate secondDate = LocalDate.now().plusDays(1);

        // When
        proposalDocument.updateSentDate(firstDate);
        assertEquals(firstDate, proposalDocument.getSentDate());

        proposalDocument.updateSentDate(secondDate);

        // Then
        assertEquals(secondDate, proposalDocument.getSentDate());
    }
} 
package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the FeedBack value object.
 */
@DisplayName("FeedBack Tests")
class FeedBackTest {

    @Test
    @DisplayName("Should create feedback with valid content")
    void shouldCreateFeedbackWithValidContent() {
        // Arrange & Act
        String content = "This is a valid feedback";
        FeedBack feedback = new FeedBack(content);
        
        // Assert
        assertEquals(content, feedback.getFeedback());
    }
    
    @Test
    @DisplayName("Should create feedback with empty content")
    void shouldCreateFeedbackWithEmptyContent() {
        // Arrange & Act
        String content = "";
        FeedBack feedback = new FeedBack(content);
        
        // Assert
        assertEquals(content, feedback.getFeedback());
    }
    
    @Test
    @DisplayName("Should create feedback with null content")
    void shouldCreateFeedbackWithNullContent() {
        // Arrange & Act
        FeedBack feedback = new FeedBack(null);
        
        // Assert
        assertNull(feedback.getFeedback());
    }
    
    @Test
    @DisplayName("Should create default feedback with protected constructor")
    void shouldCreateDefaultFeedbackWithProtectedConstructor() {
        // This test verifies the behavior of the protected constructor
        // which is used by the ORM. Since we can't directly call it,
        // we're testing the expected default value indirectly.
        
        // Arrange & Act
        FeedBack feedback = new FeedBack();
        
        // Assert
        assertNull(feedback.getFeedback());
    }
    
    @Test
    @DisplayName("Should be equal when feedback content is the same")
    void shouldBeEqualWhenFeedbackContentIsTheSame() {
        // Arrange
        String content = "Same feedback content";
        FeedBack feedback1 = new FeedBack(content);
        FeedBack feedback2 = new FeedBack(content);
        
        // Assert
        assertEquals(feedback1, feedback2);
        assertEquals(feedback1.hashCode(), feedback2.hashCode());
    }
    
    @Test
    @DisplayName("Should not be equal when feedback content is different")
    void shouldNotBeEqualWhenFeedbackContentIsDifferent() {
        // Arrange
        FeedBack feedback1 = new FeedBack("First feedback");
        FeedBack feedback2 = new FeedBack("Second feedback");
        
        // Assert
        assertNotEquals(feedback1, feedback2);
        assertNotEquals(feedback1.hashCode(), feedback2.hashCode());
    }
    
    @Test
    @DisplayName("Should not be equal to null")
    void shouldNotBeEqualToNull() {
        // Arrange
        FeedBack feedback = new FeedBack("Some feedback");
        
        // Assert
        assertNotEquals(feedback, null);
    }
    
    @Test
    @DisplayName("Should not be equal to different type")
    void shouldNotBeEqualToDifferentType() {
        // Arrange
        FeedBack feedback = new FeedBack("Some feedback");
        
        // Assert
        assertNotEquals(feedback, "Not a FeedBack");
    }
    
    @Test
    @DisplayName("Should generate string representation")
    void shouldGenerateStringRepresentation() {
        // Arrange
        String content = "Feedback content";
        FeedBack feedback = new FeedBack(content);
        
        // Act
        String result = feedback.toString();
        
        // Assert
        assertNotNull(result);
        assertTrue(result.contains(content));
    }
}

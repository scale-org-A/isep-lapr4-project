package shodrone.base.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;

public class KeywordTest {
    @Test
    void ensureKeywordIsCreatedSuccessfully() {
        var keyword = new Keyword("test");
        assertEquals("test", keyword.toString());
    }

    @Test
    void ensureKeywordTrimsAndLowercasesInput() {
        var keyword = new Keyword("  Test  ");
        assertEquals("test", keyword.toString());
    }

    @Test
    void ensureKeywordThrowsExceptionWhenEmpty() {
        var exception = assertThrows(IllegalArgumentException.class, () -> new Keyword("  "));
        assertEquals("keyword cannot be empty", exception.getMessage());
    }

    @Test
    void ensureKeywordThrowsExceptionWhenShorterThanThreeCharacters() {
        var exception = assertThrows(IllegalArgumentException.class, () -> new Keyword("ab"));
        assertEquals("keyword should have at least 3 characters", exception.getMessage());
    }

    @Test
    void ensureKeywordEqualityBasedOnName() {
        var keyword1 = new Keyword("test");
        var keyword2 = new Keyword("test");
        assertEquals(keyword1, keyword2);
    }

    @Test
    void ensureKeywordNotEqualsDifferentKeyword() {
        var keyword1 = new Keyword("test");
        var keyword2 = new Keyword("other");
        assertNotEquals(keyword1, keyword2);
    }

    @Test
    void ensureKeywordNotEqualsNullOrDifferentType() {
        var keyword = new Keyword("test");
        assertNotEquals(null, keyword);
        assertNotEquals("not a keyword", keyword);
    }

    @Test
    void ensureKeywordValueOfReturnsCorrectInstance() {
        var keyword = Keyword.valueOf("Test");
        assertEquals("test", keyword.toString());
    }
}

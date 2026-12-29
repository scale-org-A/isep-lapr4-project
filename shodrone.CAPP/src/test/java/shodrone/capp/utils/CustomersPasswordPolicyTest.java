package shodrone.capp.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for CustomersPasswordPolicy class.
 * Tests password validation rules, strength evaluation, and business logic.
 */
@DisplayName("CustomersPasswordPolicy Domain Tests")
public class CustomersPasswordPolicyTest {

    private CustomersPasswordPolicy passwordPolicy;

    @BeforeEach
    void setUp() {
        passwordPolicy = new CustomersPasswordPolicy();
    }

    @Nested
    @DisplayName("Password Validation Tests")
    class PasswordValidationTests {

        @Test
        @DisplayName("Should accept valid password with minimum requirements")
        void shouldAcceptValidPasswordWithMinimumRequirements() {
            // Given
            String validPassword = "Pass1A"; // 6 chars, 1 digit, 1 capital

            // When
            boolean result = passwordPolicy.isSatisfiedBy(validPassword);

            // Then
            assertTrue(result);
        }

        @Test
        @DisplayName("Should accept password with exactly 6 characters")
        void shouldAcceptPasswordWithExactly6Characters() {
            // Given
            String password = "Abc123"; // Exactly 6 chars, 1 digit, 1 capital

            // When
            boolean result = passwordPolicy.isSatisfiedBy(password);

            // Then
            assertTrue(result);
        }

        @Test
        @DisplayName("Should accept password with multiple digits and capitals")
        void shouldAcceptPasswordWithMultipleDigitsAndCapitals() {
            // Given
            String password = "ABC123def456"; // Multiple digits and capitals

            // When
            boolean result = passwordPolicy.isSatisfiedBy(password);

            // Then
            assertTrue(result);
        }

        @Test
        @DisplayName("Should accept password with special characters")
        void shouldAcceptPasswordWithSpecialCharacters() {
            // Given
            String password = "Pass1@#$"; // Contains special chars

            // When
            boolean result = passwordPolicy.isSatisfiedBy(password);

            // Then
            assertTrue(result);
        }

        @ParameterizedTest
        @ValueSource(strings = {"Pass1A", "MyPass123", "ABC123def", "Test1B", "Strong9X"})
        @DisplayName("Should accept various valid passwords")
        void shouldAcceptVariousValidPasswords(String password) {
            // When
            boolean result = passwordPolicy.isSatisfiedBy(password);

            // Then
            assertTrue(result, "Password '" + password + "' should be valid");
        }


        @Test
        @DisplayName("Should throw exception for empty password")
        void shouldThrowExceptionForEmptyPassword() {
            // Given
            String emptyPassword = "";

            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> passwordPolicy.isSatisfiedBy(emptyPassword));
            assertEquals("Password don't match with the actual Policy", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw exception for password shorter than 6 characters")
        void shouldThrowExceptionForPasswordShorterThan6Characters() {
            // Given
            String shortPassword = "Ab1"; // Only 3 characters

            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> passwordPolicy.isSatisfiedBy(shortPassword));
            assertEquals("Password don't match with the actual Policy", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw exception for password without digits")
        void shouldThrowExceptionForPasswordWithoutDigits() {
            // Given
            String passwordWithoutDigits = "Password"; // No digits

            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> passwordPolicy.isSatisfiedBy(passwordWithoutDigits));
            assertEquals("Password don't match with the actual Policy", exception.getMessage());
        }

        @Test
        @DisplayName("Should return false for password without capital letters")
        void shouldReturnFalseForPasswordWithoutCapitalLetters() {
            // Given
            String passwordWithoutCapitals = "password123"; // No capitals

            // When
            boolean result = passwordPolicy.isSatisfiedBy(passwordWithoutCapitals);

            // Then
            assertFalse(result);
        }

        @ParameterizedTest
        @ValueSource(strings = {"", "a", "ab", "abc", "abcd", "abcde"})
        @DisplayName("Should throw exception for passwords shorter than 6 characters")
        void shouldThrowExceptionForPasswordsShorterThan6Characters(String password) {
            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> passwordPolicy.isSatisfiedBy(password));
            assertEquals("Password don't match with the actual Policy", exception.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {"abcdef", "ABCDEF", "AbCdEf", "password", "PASSWORD"})
        @DisplayName("Should throw exception for passwords without digits")
        void shouldThrowExceptionForPasswordsWithoutDigits(String password) {
            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> passwordPolicy.isSatisfiedBy(password));
            assertEquals("Password don't match with the actual Policy", exception.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {"password123", "mypass456", "test789", "hello123"})
        @DisplayName("Should return false for passwords without capital letters")
        void shouldReturnFalseForPasswordsWithoutCapitalLetters(String password) {
            // When
            boolean result = passwordPolicy.isSatisfiedBy(password);

            // Then
            assertFalse(result);
        }

        @Test
        @DisplayName("Should handle whitespace-only password")
        void shouldHandleWhitespaceOnlyPassword() {
            // Given
            String whitespacePassword = "      "; // 6 spaces

            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> passwordPolicy.isSatisfiedBy(whitespacePassword));
            assertEquals("Password don't match with the actual Policy", exception.getMessage());
        }

        @Test
        @DisplayName("Should handle password with mixed case and numbers")
        void shouldHandlePasswordWithMixedCaseAndNumbers() {
            // Given
            String mixedPassword = "MyPassword123";

            // When
            boolean result = passwordPolicy.isSatisfiedBy(mixedPassword);

            // Then
            assertTrue(result);
        }
    }

    @Nested
    @DisplayName("Password Strength Evaluation Tests")
    class PasswordStrengthEvaluationTests {

        @Test
        @DisplayName("Should evaluate 6-character password as WEAK")
        void shouldEvaluate6CharacterPasswordAsWeak() {
            // Given
            String weakPassword = "Pass1A"; // Exactly 6 characters

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(weakPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.WEAK, strength);
        }

        @Test
        @DisplayName("Should evaluate 7-character password as WEAK")
        void shouldEvaluate7CharacterPasswordAsWeak() {
            // Given
            String weakPassword = "Pass1Ab"; // 7 characters

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(weakPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.WEAK, strength);
        }

        @Test
        @DisplayName("Should evaluate 8-character password as GOOD")
        void shouldEvaluate8CharacterPasswordAsGood() {
            // Given
            String goodPassword = "Password1"; // Exactly 8 characters

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(goodPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.GOOD, strength);
        }

        @Test
        @DisplayName("Should evaluate 11-character password as GOOD")
        void shouldEvaluate11CharacterPasswordAsGood() {
            // Given
            String goodPassword = "MyPassword1"; // 11 characters

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(goodPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.GOOD, strength);
        }

        @Test
        @DisplayName("Should evaluate 12-character password as EXCELLENT")
        void shouldEvaluate12CharacterPasswordAsExcellent() {
            // Given
            String excellentPassword = "MyPassword12"; // Exactly 12 characters

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(excellentPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.EXCELENT, strength);
        }

        @Test
        @DisplayName("Should evaluate 8-character password with special chars as EXCELLENT")
        void shouldEvaluate8CharacterPasswordWithSpecialCharsAsExcellent() {
            // Given
            String excellentPassword = "Pass1@#$"; // 8 chars with special characters

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(excellentPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.EXCELENT, strength);
        }

        @Test
        @DisplayName("Should evaluate password with multiple special characters as EXCELLENT")
        void shouldEvaluatePasswordWithMultipleSpecialCharactersAsExcellent() {
            // Given
            String excellentPassword = "Test1$#!"; // 8 chars with multiple special chars

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(excellentPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.EXCELENT, strength);
        }

        @ParameterizedTest
        @ValueSource(strings = {"$", "#", "!", "%", "&", "?", "@", "_", "-", "|", "/", "(", ")", "[", "]"})
        @DisplayName("Should recognize individual special characters for EXCELLENT rating")
        void shouldRecognizeIndividualSpecialCharactersForExcellentRating(String specialChar) {
            // Given
            String password = "Test123" + specialChar; // 8 chars with special char

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(password);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.EXCELENT, strength);
        }

        @Test
        @DisplayName("Should evaluate very long password as EXCELLENT")
        void shouldEvaluateVeryLongPasswordAsExcellent() {
            // Given
            String veryLongPassword = "ThisIsAVeryLongPasswordWithMoreThan12Characters123";

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(veryLongPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.EXCELENT, strength);
        }

        @Test
        @DisplayName("Should handle empty password in strength evaluation")
        void shouldHandleEmptyPasswordInStrengthEvaluation() {
            // Given
            String emptyPassword = "";

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(emptyPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.WEAK, strength);
        }

        @Test
        @DisplayName("Should handle null password in strength evaluation")
        void shouldHandleNullPasswordInStrengthEvaluation() {
            // Given
            String nullPassword = null;

            // When & Then
            assertThrows(NullPointerException.class, () -> passwordPolicy.strength(nullPassword));
        }

        @Test
        @DisplayName("Should evaluate password with 8 chars but no special chars as GOOD")
        void shouldEvaluatePasswordWith8CharsButNoSpecialCharsAsGood() {
            // Given
            String goodPassword = "Password123"; // 11 chars, no special chars

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(goodPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.GOOD, strength);
        }

        @Test
        @DisplayName("Should evaluate password with 7 chars and special chars as WEAK")
        void shouldEvaluatePasswordWith7CharsAndSpecialCharsAsWeak() {
            // Given
            String weakPassword = "Pass1@#"; // 7 chars with special chars

            // When
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(weakPassword);

            // Then
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.WEAK, strength);
        }
    }

    @Nested
    @DisplayName("Password Strength Enum Tests")
    class PasswordStrengthEnumTests {

        @Test
        @DisplayName("Should have all expected enum values")
        void shouldHaveAllExpectedEnumValues() {
            // Given & When
            CustomersPasswordPolicy.PasswordStrength[] values = CustomersPasswordPolicy.PasswordStrength.values();

            // Then
            assertEquals(3, values.length);
            assertEquals(CustomersPasswordPolicy.PasswordStrength.WEAK, values[0]);
            assertEquals(CustomersPasswordPolicy.PasswordStrength.GOOD, values[1]);
            assertEquals(CustomersPasswordPolicy.PasswordStrength.EXCELENT, values[2]);
        }

        @Test
        @DisplayName("Should support valueOf operations")
        void shouldSupportValueOfOperations() {
            // Given & When & Then
            assertEquals(CustomersPasswordPolicy.PasswordStrength.WEAK, 
                CustomersPasswordPolicy.PasswordStrength.valueOf("WEAK"));
            assertEquals(CustomersPasswordPolicy.PasswordStrength.GOOD, 
                CustomersPasswordPolicy.PasswordStrength.valueOf("GOOD"));
            assertEquals(CustomersPasswordPolicy.PasswordStrength.EXCELENT, 
                CustomersPasswordPolicy.PasswordStrength.valueOf("EXCELENT"));
        }

        @Test
        @DisplayName("Should throw exception for invalid enum value")
        void shouldThrowExceptionForInvalidEnumValue() {
            // Given & When & Then
            assertThrows(IllegalArgumentException.class, 
                () -> CustomersPasswordPolicy.PasswordStrength.valueOf("INVALID"));
        }

        @Test
        @DisplayName("Should have correct ordinal values")
        void shouldHaveCorrectOrdinalValues() {
            // Given & When & Then
            assertEquals(0, CustomersPasswordPolicy.PasswordStrength.WEAK.ordinal());
            assertEquals(1, CustomersPasswordPolicy.PasswordStrength.GOOD.ordinal());
            assertEquals(2, CustomersPasswordPolicy.PasswordStrength.EXCELENT.ordinal());
        }

        @Test
        @DisplayName("Should support comparison operations")
        void shouldSupportComparisonOperations() {
            // Given
            CustomersPasswordPolicy.PasswordStrength weak = CustomersPasswordPolicy.PasswordStrength.WEAK;
            CustomersPasswordPolicy.PasswordStrength good = CustomersPasswordPolicy.PasswordStrength.GOOD;
            CustomersPasswordPolicy.PasswordStrength excellent = CustomersPasswordPolicy.PasswordStrength.EXCELENT;

            // When & Then
            assertTrue(weak.compareTo(good) < 0);
            assertTrue(good.compareTo(excellent) < 0);
            assertTrue(excellent.compareTo(weak) > 0);
            assertEquals(0, weak.compareTo(weak));
        }
    }

    @Nested
    @DisplayName("Integration and Edge Cases Tests")
    class IntegrationAndEdgeCasesTests {

        @Test
        @DisplayName("Should validate and evaluate strength consistently")
        void shouldValidateAndEvaluateStrengthConsistently() {
            // Given
            String[] validPasswords = {
                "Pass1A",      // WEAK
                "Password1",   // GOOD  
                "Pass1@#$",    // EXCELLENT
                "VeryLongPassword123" // EXCELLENT
            };

            for (String password : validPasswords) {
                // When
                boolean isValid = passwordPolicy.isSatisfiedBy(password);
                NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(password);

                // Then
                assertTrue(isValid, "Password '" + password + "' should be valid");
                assertNotNull(strength, "Strength should not be null for password '" + password + "'");
            }
        }

        @Test
        @DisplayName("Should handle password with all character types")
        void shouldHandlePasswordWithAllCharacterTypes() {
            // Given
            String complexPassword = "MyPass123!@#abc"; // lowercase, uppercase, digits, special chars

            // When
            boolean isValid = passwordPolicy.isSatisfiedBy(complexPassword);
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(complexPassword);

            // Then
            assertTrue(isValid);
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.EXCELENT, strength);
        }

        @Test
        @DisplayName("Should handle password with Unicode characters")
        void shouldHandlePasswordWithUnicodeCharacters() {
            // Given
            String unicodePassword = "Pássw0rd"; // Contains accented character

            // When
            boolean isValid = passwordPolicy.isSatisfiedBy(unicodePassword);
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(unicodePassword);

            // Then
            assertTrue(isValid);
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.GOOD, strength);
        }

        @Test
        @DisplayName("Should handle password with numbers at different positions")
        void shouldHandlePasswordWithNumbersAtDifferentPositions() {
            // Given
            String[] passwords = {
                "1Password",  // digit at start
                "Pass1word",  // digit in middle
                "Password1",  // digit at end
                "1Pass2word3" // multiple digits
            };

            for (String password : passwords) {
                // When
                boolean isValid = passwordPolicy.isSatisfiedBy(password);

                // Then
                assertTrue(isValid, "Password '" + password + "' should be valid");
            }
        }

        @Test
        @DisplayName("Should handle password with capitals at different positions")
        void shouldHandlePasswordWithCapitalsAtDifferentPositions() {
            // Given
            String[] passwords = {
                "Password1",  // capital at start
                "passWord1",  // capital in middle
                "password1A", // capital at end
                "PassWorD1"   // multiple capitals
            };

            for (String password : passwords) {
                // When
                boolean isValid = passwordPolicy.isSatisfiedBy(password);

                // Then
                assertTrue(isValid, "Password '" + password + "' should be valid");
            }
        }

        @Test
        @DisplayName("Should handle boundary conditions for length")
        void shouldHandleBoundaryConditionsForLength() {
            // Given
            String exactly6Chars = "Pass1A";      // 6 chars - minimum valid
            String exactly8Chars = "Password1";   // 8 chars - GOOD threshold
            String exactly12Chars = "MyPassword12"; // 12 chars - EXCELLENT threshold

            // When & Then
            assertTrue(passwordPolicy.isSatisfiedBy(exactly6Chars));
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.WEAK, passwordPolicy.strength(exactly6Chars));

            assertTrue(passwordPolicy.isSatisfiedBy(exactly8Chars));
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.GOOD, passwordPolicy.strength(exactly8Chars));

            assertTrue(passwordPolicy.isSatisfiedBy(exactly12Chars));
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.EXCELENT, passwordPolicy.strength(exactly12Chars));
        }

        @Test
        @DisplayName("Should handle password with only minimum required characters")
        void shouldHandlePasswordWithOnlyMinimumRequiredCharacters() {
            // Given
            String minimalPassword = "A1bcde"; // 6 chars, 1 capital, 1 digit

            // When
            boolean isValid = passwordPolicy.isSatisfiedBy(minimalPassword);
            NonCustomersPasswordPolicy.PasswordStrength strength = passwordPolicy.strength(minimalPassword);

            // Then
            assertTrue(isValid);
            assertEquals(NonCustomersPasswordPolicy.PasswordStrength.WEAK, strength);
        }
    }
} 
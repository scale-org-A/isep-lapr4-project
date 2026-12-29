package shodrone.capp.utils;

import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;
import eapli.framework.strings.util.StringPredicates;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;

/**
 * Password policy implementation for customer users in the ShoDrone system.
 * <p>
 * This class implements the PasswordPolicy interface and defines the rules for
 * valid customer passwords. The policy requires passwords to:
 * <ul>
 *   <li>Be at least 6 characters long</li>
 *   <li>Contain at least one digit</li>
 *   <li>Contain at least one capital letter</li>
 * </ul>
 * It also provides a method to evaluate password strength.
 * </p>
 */
public class CustomersPasswordPolicy implements PasswordPolicy {

    /**
     * Checks if a password satisfies the customer password policy.
     * <p>
     * A valid password must:
     * <ul>
     *   <li>Not be null or empty</li>
     *   <li>Be at least 6 characters long</li>
     *   <li>Contain at least one digit</li>
     *   <li>Contain at least one capital letter</li>
     * </ul>
     * </p>
     *
     * @param rawPassword The password to check
     * @return true if the password satisfies the policy, false otherwise
     * @throws IllegalArgumentException if the password does not meet basic requirements
     */
    @Override
    public boolean isSatisfiedBy(final String rawPassword) {
        if (StringPredicates.isNullOrEmpty(rawPassword) | rawPassword.length() < 6 | !StringPredicates.containsDigit(rawPassword)) {
            throw new IllegalArgumentException("Password don't match with the actual Policy");
        }

        // at least one capital letter
        return StringPredicates.containsCapital(rawPassword);
    }

    /**
     * Evaluates the strength of a password based on its length and character composition.
     * <p>
     * Password strength is categorized as follows:
     * <ul>
     *   <li>EXCELLENT: 12+ characters OR 8+ characters with special characters</li>
     *   <li>GOOD: 8+ characters</li>
     *   <li>WEAK: 6+ characters</li>
     * </ul>
     * </p>
     *
     * @param rawPassword The password to evaluate
     * @return The strength category of the password
     */
    public NonCustomersPasswordPolicy.PasswordStrength strength(final String rawPassword) {
        NonCustomersPasswordPolicy.PasswordStrength passwordStrength = NonCustomersPasswordPolicy.PasswordStrength.WEAK;
        if (rawPassword.length() >= 12 || (rawPassword.length() >= 8
                && StringPredicates.containsAny(rawPassword, "$#!%&?@_-|/()[]")))
        {
            passwordStrength = NonCustomersPasswordPolicy.PasswordStrength.EXCELENT;
        } else if (rawPassword.length() >= 8) {
            passwordStrength = NonCustomersPasswordPolicy.PasswordStrength.GOOD;
        } else if (rawPassword.length() >= 6) {
            passwordStrength = NonCustomersPasswordPolicy.PasswordStrength.WEAK;
        }
        return passwordStrength;
    }

    /**
     * Enumeration of password strength categories.
     * <p>
     * Defines three levels of password strength:
     * <ul>
     *   <li>WEAK: Meets minimum requirements but not recommended</li>
     *   <li>GOOD: Provides reasonable security</li>
     *   <li>EXCELENT: Provides strong security</li>
     * </ul>
     * </p>
     */
    public enum PasswordStrength {
        WEAK, GOOD, EXCELENT,
    }

}

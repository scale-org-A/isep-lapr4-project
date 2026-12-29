package shodrone.base.user_management.domain;

import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;
import eapli.framework.strings.util.StringPredicates;

public class NonCustomersPasswordPolicy implements PasswordPolicy {


    /*
     * (non-Javadoc)
     *
     * @see eapli.framework.infrastructure.authz.domain.model.PasswordPolicy#
     * meetsRequeriments(java.lang.String)
     */
    @Override
    public boolean isSatisfiedBy(final String rawPassword) {

        if (StringPredicates.isNullOrEmpty(rawPassword) | rawPassword.length() < 6 | !StringPredicates.containsDigit(rawPassword)) {
            throw new IllegalArgumentException(
                "The password must be at least 6 characters long, include a digit and an uppercase letter."
            );
        }

        // at least one capital letter
        return StringPredicates.containsCapital(rawPassword);
    }

    public PasswordStrength strength(final String rawPassword) {
        PasswordStrength passwordStrength = PasswordStrength.WEAK;
        if (rawPassword.length() >= 12 || (rawPassword.length() >= 8
                && StringPredicates.containsAny(rawPassword, "$#!%&?@_-|/()[]"))) {
            passwordStrength = PasswordStrength.EXCELENT;
        } else if (rawPassword.length() >= 8) {
            passwordStrength = PasswordStrength.GOOD;
        } else if (rawPassword.length() >= 6) {
            passwordStrength = PasswordStrength.WEAK;
        }
        return passwordStrength;
    }

    public enum PasswordStrength {
        WEAK, GOOD, EXCELENT,
    }
}

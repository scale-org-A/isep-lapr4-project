package shodrone.base.customer_representative.domain;

import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;
import eapli.framework.strings.util.StringPredicates;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;

public class CustomerPasswordPolicy implements PasswordPolicy {

    /*
     * (non-Javadoc)
     *
     * @see eapli.framework.infrastructure.authz.domain.model.PasswordPolicy#
     * meetsRequeriments(java.lang.String)
     */
    @Override
    public boolean isSatisfiedBy(final String rawPassword) {

        if (StringPredicates.isNullOrEmpty(rawPassword) | rawPassword.length() < 6 | !StringPredicates.containsDigit(rawPassword)) {
            throw new IllegalArgumentException("Password don't match with the actual Policy");
        }

        // at least one capital letter
        return StringPredicates.containsCapital(rawPassword);
    }

    public NonCustomersPasswordPolicy.PasswordStrength strength(final String rawPassword) {
        NonCustomersPasswordPolicy.PasswordStrength passwordStrength = NonCustomersPasswordPolicy.PasswordStrength.WEAK;
        if (rawPassword.length() >= 12 || (rawPassword.length() >= 8
                && StringPredicates.containsAny(rawPassword, "$#!%&?@_-|/()[]"))) {
            passwordStrength = NonCustomersPasswordPolicy.PasswordStrength.EXCELENT;
        } else if (rawPassword.length() >= 8) {
            passwordStrength = NonCustomersPasswordPolicy.PasswordStrength.GOOD;
        } else if (rawPassword.length() >= 6) {
            passwordStrength = NonCustomersPasswordPolicy.PasswordStrength.WEAK;
        }
        return passwordStrength;
    }

    public enum PasswordStrength {
        WEAK, GOOD, EXCELENT,
    }
}

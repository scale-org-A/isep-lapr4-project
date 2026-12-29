package shodrone.base.user_management.domain;

import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import eapli.framework.util.Utility;

/**
 * A helper class to create SystemUserBuilder instances to make it simpler to
 * create system users in the bootstrap and tests.
 *
 * @author Paulo Gandra de Sousa
 */
@Utility
public class UserBuilderHelper {

    private UserBuilderHelper() {
        // ensure utility
    }

    public static SystemUserBuilder builder() {
        // ensures we always use the same encoder and policy for passwords
        final NonCustomersPasswordPolicy policy = new NonCustomersPasswordPolicy();
        final PlainTextEncoder encoder = new PlainTextEncoder();
        
        // Use the consistent encoder needed for login
        return new SystemUserBuilder(policy, encoder);
    }
}

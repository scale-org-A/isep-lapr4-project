package presentation.authz;

import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.domain.model.Role;
import infrastructure.authz.AuthenticationCredentialHandler;

import java.util.Set;

/**
 * Menu action for user login. Created by Francisco Oliveira 1230684
 */
public class LoginAction implements Action {

    private final Role[] onlyWithThis;

    public LoginAction() {
        onlyWithThis = new Role[0];
    }
    /**
     *
     * @param onlyWithThis
     *            only if the user has this specific action right will be
     *            allowed to login
     */
    public LoginAction(final Role[] onlyWithThis) {
        this.onlyWithThis = onlyWithThis;
    }

    @Override
    public boolean execute() {
        return new LoginUI(new AuthenticationCredentialHandler(), onlyWithThis).show();
    }
}

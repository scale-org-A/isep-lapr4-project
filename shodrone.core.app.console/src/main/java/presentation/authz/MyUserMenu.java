package presentation.authz;

import eapli.framework.infrastructure.authz.domain.model.Role;
import infrastructure.authz.AuthenticationCredentialHandler;
import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;

import java.util.Set;


public class MyUserMenu extends Menu {
    // Colors

    public  final static String RESET = "\033[0m";
    public  static final String GREEN = "\033[1;92m";
    public static final String RED = "\033[1;31m";
    public static final String BLUE = "\033[0;34m";
    public static final String STRONGGREEN = "\033[1;32m";
    public static final String ERROR_RED = "\033[0;31m";
    public static final String PURPLE = "\033[0;95m";
    public static final String CYAN = "\033[0;96m";
    public static  final String YELLOW = "\033[0;33m";
    public static  String MAGENTA="\u001b[35m";

    private static final String MENU_TITLE = YELLOW + "My account >" + RESET;

    private static final int EXIT_OPTION = 0;

    // MY USER
    private static final int CHANGE_PASSWORD_OPTION = 2;
    private static final int LOGIN_OPTION = 1;
    private static final int LOGOUT_OPTION = 3;

    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    public MyUserMenu() {
        super(MENU_TITLE);
        buildMyUserMenu(null);
    }

    public MyUserMenu(final Role[] onlyWithThis) {
        super(MENU_TITLE);
        buildMyUserMenu(onlyWithThis);
    }

    private void buildMyUserMenu(final Role[] onlyWithThis) {
        if (authz.hasSession()) {
            addItem(MenuItem.of(LOGIN_OPTION, BLUE + "Change user" + RESET, new LoginUI(new AuthenticationCredentialHandler(), onlyWithThis)::show));
            addItem(MenuItem.of(CHANGE_PASSWORD_OPTION, BLUE + "Change password" + RESET, new ChangePasswordUI()::show));
            addItem(MenuItem.of(LOGOUT_OPTION, BLUE + "Logout" + RESET, new LogoutUI()::show));
        } else {
            addItem(MenuItem.of(LOGIN_OPTION, BLUE + "Login" + RESET, new LoginUI(new AuthenticationCredentialHandler(), onlyWithThis)::show));
        }

        addItem(MenuItem.of(EXIT_OPTION, BLUE + "Return" + RESET, Actions.SUCCESS));
    }
}

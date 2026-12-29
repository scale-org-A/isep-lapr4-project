import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.pubsub.EventDispatcher;
import infrastructure.authz.AuthenticationCredentialHandler;
import presentation.MainMenu;
import presentation.authz.LoginUI;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;

import static presentation.utils.Utils.*;


public class RunApp extends BaseApplication {

    public static void main(final String[] args) {
        // Enable GUI support for file choosers and other Swing components
        System.setProperty("java.awt.headless", "false");
        
        // Configure authentication
        AuthzRegistry.configure(PersistenceContext.repositories().users(),
                new NonCustomersPasswordPolicy(), new PlainTextEncoder());
        // Start the application
        new RunApp().run(args);
    }

    @Override
    protected void doMain(final String[] args) {
        // login and go to main menu
        if (new LoginUI(new AuthenticationCredentialHandler()).show()) {
            // go to main menu
            final MainMenu menu = new MainMenu();
            menu.mainLoop();
        }
    }

    @Override
    protected String appTitle() {
        return YELLOW + "Shoodrone Backoffice" + RESET;
    }

    @Override
    protected String appGoodbye() {
        return YELLOW + "Shoodrone Backoffice" + RESET;
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doSetupEventHandlers(final EventDispatcher dispatcher) {
        // dispatcher.subscribe(new XXXWatchDog(), XXXEvent.class);
    }
}
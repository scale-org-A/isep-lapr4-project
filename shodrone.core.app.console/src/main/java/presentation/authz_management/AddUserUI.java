package presentation.authz_management;

import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import shodrone.base.user_management.application.AddUserController;

import java.util.HashSet;
import java.util.Set;

/**
 * User interface for registering a new user in the system.
 * 
 * This UI implements the presentation layer for US211 (Register users).
 * It collects user information such as username, password, name, and email,
 * and then allows the selection of one or more roles for the new user.
 * The information is passed to the {@link AddUserController} for processing.
 * 
 * The UI handles potential errors during user creation and displays appropriate
 * messages to the user.
 */
public class AddUserUI extends AbstractUI {

    private final AddUserController theController = new AddUserController();

    /**
     * Executes the UI flow for adding a new system user.
     * 
     * This method prompts for user information, shows a roles selection menu,
     * and then attempts to create the user through the controller.
     * 
     * @return false to indicate that the UI should not be shown again
     */
    @Override
    protected boolean doShow() {
        final String username = Console.readLine("Username");
        final String password = Console.readLine("Password");
        final String firstName = Console.readLine("First Name");
        final String lastName = Console.readLine("Last Name");
        final String email = Console.readLine("E-Mail");

        final Set<Role> roleTypes = new HashSet<>();
        boolean show;
        do {
            show = showRoles(roleTypes);
        } while (!show);

        try {
            this.theController.addUser(username, password, firstName, lastName, email, roleTypes);
            System.out.println("User created successfully");
        } catch (final IntegrityViolationException e) {
            System.out.println("ERROR : That username is already in use: " + e.getMessage());
        } catch (IllegalArgumentException e){
            System.out.println("ERROR : Registering the SystemUser: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERROR : That user already exist: " + e.getMessage());
        }

        return false;
    }

    /**
     * Displays the role selection menu.
     * 
     * @param roleTypes the set that will be populated with the selected roles
     * @return true if the role selection is complete, false to show the menu again
     */
    private boolean showRoles(Set<Role> roleTypes) {
        final Menu rolesMenu = buildMenuToSelectRoles(roleTypes);
        final MenuRenderer renderer = new VerticalMenuRenderer(rolesMenu, MenuItemRenderer.DEFAULT);
        return renderer.render();
    }

    /**
     * Builds the menu for role selection.
     * 
     * @param roleTypes the set that will be populated with the selected roles
     * @return a Menu object containing options for selecting roles
     */
    private Menu buildMenuToSelectRoles(Set<Role> roleTypes) {
        final Menu rolesMenu = new Menu();
        int counter = 0;
        rolesMenu.addItem(MenuItem.of(counter++,"No Role", Actions.SUCCESS));
        for(final Role roleType : theController.getRoleTypes()){
            rolesMenu.addItem(MenuItem.of(counter++,roleType.toString(), () -> roleTypes.add(roleType)));
        }
        return rolesMenu;
    }

    /**
     * Returns the headline for this UI.
     * 
     * @return an empty string as no headline is needed
     */
    @Override
    public String headline() {
        return "";
    }
}

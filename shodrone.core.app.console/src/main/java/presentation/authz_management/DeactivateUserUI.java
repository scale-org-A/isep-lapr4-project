package presentation.authz_management;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import presentation.utils.Utils;
import shodrone.base.user_management.application.DeactivateUserController;

import java.util.ArrayList;
import java.util.List;

/**
 * User interface for deactivating system users.
 * 
 * This UI implements the presentation layer for US212 (Disable/enable users) - specifically
 * the disable functionality. It displays a list of active users and allows
 * the administrator to select one for deactivation.
 * 
 * The UI shows user details (username, first name, last name) to help the administrator
 * identify the correct user to deactivate. After selection, the user's status
 * is changed to inactive through the {@link DeactivateUserController}.
 */
public class DeactivateUserUI extends AbstractUI {

    private final DeactivateUserController theController = new DeactivateUserController();

    /**
     * Executes the UI flow for deactivating a system user.
     * 
     * This method displays a list of active users, prompts the administrator
     * to select a user to deactivate, and processes the selection.
     * If no active users exist, an appropriate message is displayed.
     * 
     * @return true to indicate that the UI should remain active for further operations
     */
    @Override
    protected boolean doShow() {
        final List<SystemUser> list = new ArrayList<>();
        final Iterable<SystemUser> iterable = this.theController.activeUsers();
        if (!iterable.iterator().hasNext()) {
            System.out.println(Utils.RED+"There is no active Users"+ Utils.RESET);
        }else{
            int count = 1;
            System.out.println("Select an User to deactivate\n");
            System.out.printf("%-6s%-10s%-30s%-30s%n", "Nº:", "Username", "Firstname", "Lastname");
            for (final SystemUser user : iterable) {
                list.add(user);
                System.out.printf("%-6d%-10s%-30s%-30s%n", count, user.username(), user.name().firstName(),
                        user.name().lastName());
                count++;
            }
            final int option = Console.readInteger("Enter user nº to deactivate or 0 to finish ");
            if (option == 0) {
                System.out.println("No user selected");
            }else{
                try {
                    this.theController.deactivateUser(list.get(option - 1));
                } catch (IntegrityViolationException | ConcurrencyException ex) {
                    System.out.println("Unfortunatelly there was an unexpected error in the application. Please try again and if the problem persists, contact the HelpDesk Team.");
                }
            }
        }
        return true;
    }

    /**
     * Returns the headline for this UI.
     * 
     * @return a string containing the UI headline
     */
    @Override
    public String headline() {
        return "Deactivate a User";
    }
}

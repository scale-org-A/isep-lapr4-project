package presentation.authz_management;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import presentation.utils.Utils;
import shodrone.base.user_management.application.ActivateUserController;

import java.util.ArrayList;
import java.util.List;

/**
 * User interface for activating previously deactivated system users.
 * 
 * This UI implements the presentation layer for US212 (Disable/enable users) - specifically
 * the enable functionality. It displays a list of deactivated users and allows
 * the administrator to select one for reactivation.
 * 
 * The UI shows user details (username, first name, last name) to help the administrator
 * identify the correct user to activate. After selection, the user's status
 * is changed to active through the {@link ActivateUserController}.
 */
public class ActivateUserUI extends AbstractUI {

    private final ActivateUserController theController = new ActivateUserController();

    /**
     * Executes the UI flow for activating a system user.
     * 
     * This method displays a list of deactivated users, prompts the administrator
     * to select a user to activate, and processes the selection.
     * If no deactivated users exist, an appropriate message is displayed.
     * 
     * @return true to indicate that the UI should remain active for further operations
     */
    @Override
    protected boolean doShow() {
        final List<SystemUser> list = new ArrayList<>();
        final Iterable<SystemUser> iterable = this.theController.deactivatedUsers();
        if (!iterable.iterator().hasNext()) {
            System.out.println(Utils.RED+"There is no deactivated Users"+ Utils.RESET);
        }else{
            int count = 1;
            System.out.println("Select an User to activate\n");
            System.out.printf("%-6s%-10s%-30s%-30s%n", "Nº:", "Username", "Firstname", "Lastname");
            for (final SystemUser user : iterable) {
                list.add(user);
                System.out.printf("%-6d%-10s%-30s%-30s%n", count, user.username(), user.name().firstName(),
                        user.name().lastName());
                count++;
            }
            final int option = Console.readInteger("Enter user nº to activate or 0 to finish ");
            if (option == 0) {
                System.out.println("No user selected");
            }else{
                try {
                    this.theController.activateUser(list.get(option - 1));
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
        return "Activate a User";
    }
}

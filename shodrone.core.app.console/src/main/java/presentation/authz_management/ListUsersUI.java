package presentation.authz_management;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.presentation.console.AbstractListUI;
import eapli.framework.visitor.Visitor;
import shodrone.base.user_management.application.ListUsersController;

/**
 * User interface for listing all system users.
 * 
 * This UI implements the presentation layer for US213 (List users).
 * It displays all users in the system along with their status (active/inactive)
 * to provide administrators with a complete view of system user accounts.
 * 
 * The UI extends AbstractListUI to leverage the common list display functionality
 * and uses {@link SystemUserPrinter} to format each user's information.
 */
public class ListUsersUI extends AbstractListUI<SystemUser> {
    final ListUsersController theController = new ListUsersController();
    
    /**
     * Returns the headline for this UI.
     * 
     * @return a string containing the UI headline
     */
    @Override
    public String headline() {
        return "List SystemUsers";
    }

    /**
     * Returns the message to display when no users are found.
     * 
     * @return a string containing the empty data message
     */
    @Override
    protected String emptyMessage() {
        return "No data found.";
    }

    /**
     * Retrieves the collection of system users to display.
     * 
     * @return an Iterable containing all SystemUser objects
     */
    @Override
    protected Iterable<SystemUser> elements() {
        // Create a new controller each time to ensure fresh data
        return theController.allUsers();
    }

    /**
     * Returns the visitor that formats and prints each system user.
     * 
     * @return a Visitor that handles the display of SystemUser objects
     */
    @Override
    protected Visitor<SystemUser> elementPrinter() {
        return new SystemUserPrinter();
    }

    /**
     * Returns the name of the element being listed.
     * 
     * @return a string representing the element name
     */
    @Override
    protected String elementName() {
        return "System User";
    }

    /**
     * Returns the header for the user list display.
     * 
     * @return a formatted string containing column headers
     */
    @Override
    protected String listHeader() {
        return String.format("#  %-15s%-30s%-30s%-30s", "ID", "C. NAME", "C. TYPE", "VAT");
    }
}

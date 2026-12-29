package presentation.authz_management;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.visitor.Visitor;

/**
 * A visitor implementation for formatting and printing SystemUser objects.
 * 
 * This class supports US213 (List users) by defining how each user's information
 * should be displayed in the console. It formats the username, first name, last name,
 * and active status into a consistent tabular format.
 * 
 * The class is used by {@link ListUsersUI} as part of the visitor pattern
 * implementation for displaying collections of objects.
 */
public class SystemUserPrinter implements Visitor<SystemUser> {

    /**
     * Formats and prints a single SystemUser object.
     * 
     * This method prints the user's information in a tabular format, including:
     * - Username
     * - First name
     * - Last name
     * - Active status (true/false)
     * 
     * @param visitee the SystemUser object to format and print
     */
    @Override
    public void visit(final SystemUser visitee) {
        System.out.printf("%-15s%-30s%-30s%-30b", visitee.username(), visitee.name().firstName(), visitee.name().lastName(), visitee.isActive());
    }

}

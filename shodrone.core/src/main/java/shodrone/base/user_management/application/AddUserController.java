package shodrone.base.user_management.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.time.util.CurrentTimeCalendars;
import shodrone.base.user_management.domain.Roles;

import java.util.Calendar;
import java.util.Set;

/**
 * Controller for adding new system users to the application.
 * 
 * This controller implements the functionality required by US211 (Register users).
 * It provides methods to add new system users with various roles and ensures that
 * only authorized users (admins and power users) can perform these operations.
 * 
 * The class uses the {@link UserManagementService} for the actual user registration
 * operations and the {@link AuthorizationService} to check if the current user
 * has the necessary permissions.
 *
 * @author Francisco Oliveira 1230684
 */
public class AddUserController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();

    /**
     * Retrieves the list of valid role types that can be assigned to a new user.
     * 
     * These roles are restricted to non-user roles as defined in the {@link Roles} class.
     *
     * @return an array of Role objects representing the available role types
     */
    public Role[] getRoleTypes() {
        return Roles.nonUserValues();
    }

    /**
     * Registers a new user in the system with a specific creation date.
     * 
     * This method requires that the current authenticated user has either POWER_USER
     * or ADMIN role. It delegates the actual user creation to the UserManagementService.
     *
     * @param username  the username for the new user (must be unique)
     * @param password  the password for the new user (must comply with password policy)
     * @param firstName the first name of the new user
     * @param lastName  the last name of the new user
     * @param email     the email address of the new user
     * @param roles     the set of roles to assign to the new user
     * @param createdOn the date when the user is created
     * @return the newly created SystemUser object
     * @throws IllegalArgumentException if any of the input parameters are invalid
     */
    public SystemUser addUser(final String username, final String password, final String firstName,
                              final String lastName, final String email, final Set<Role> roles,
                              final Calendar createdOn) {

        authz.ensureAuthenticatedUserHasAnyOf(Roles.POWER_USER, Roles.ADMIN);

        try {
            return userSvc.registerNewUser(username, password, firstName, lastName, email, roles, createdOn);
        } catch (IllegalArgumentException ex) {
            String msg = ex.getMessage();
            if (msg == null || msg.isBlank()) {
                msg = "Dados inválidos: verifique se a senha atende à política, se o username/e-mail já existem ou se há campos faltando.";
            }
            throw new IllegalArgumentException(msg, ex);
        }
    }

    /**
     * Registers a new user in the system using the current date as the creation date.
     * 
     * This is a convenience method that calls {@link #addUser(String, String, String, String, String, Set, Calendar)}
     * with the current time.
     *
     * @param username  the username for the new user (must be unique)
     * @param password  the password for the new user (must comply with password policy)
     * @param firstName the first name of the new user
     * @param lastName  the last name of the new user
     * @param email     the email address of the new user
     * @param roles     the set of roles to assign to the new user
     * @return the newly created SystemUser object
     * @throws IllegalArgumentException if any of the input parameters are invalid
     */
    public SystemUser addUser(final String username, final String password, final String firstName,
                              final String lastName,
                              final String email, final Set<Role> roles) {
        return addUser(username, password, firstName, lastName, email, roles, CurrentTimeCalendars.now());
    }
}

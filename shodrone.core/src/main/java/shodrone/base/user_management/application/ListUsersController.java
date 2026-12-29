package shodrone.base.user_management.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import shodrone.base.user_management.domain.Roles;

import java.util.Optional;
/**
 * Controller for listing and finding system users.
 * 
 * This controller implements the functionality required by US213 (List users).
 * It provides methods to list all users in the system and to find a specific
 * user by their username. The controller ensures that only authorized users 
 * (administrators and power users) can perform these operations.
 *
 * @author Francisco Oliveira 1230684
 */
public class ListUsersController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();

    /**
     * Lists all users in the system, including their status (active/inactive).
     * 
     * This method requires that the current authenticated user has either POWER_USER
     * or ADMIN role. It delegates the actual user listing to the UserManagementService.
     * 
     * @return an Iterable containing all SystemUser objects
     * @throws IllegalStateException if the current user doesn't have the required permissions
     */
    public Iterable<SystemUser> allUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.POWER_USER, Roles.ADMIN);
 
        return userSvc.allUsers();
    }

    /**
     * Finds a specific user by their username.
     * 
     * This method requires that the current authenticated user has either POWER_USER
     * or ADMIN role. It delegates the actual user search to the UserManagementService.
     * 
     * @param u the Username to search for
     * @return an Optional containing the SystemUser if found, or empty if no such user exists
     * @throws IllegalStateException if the current user doesn't have the required permissions
     */
    public Optional<SystemUser> find(final Username u) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.POWER_USER, Roles.ADMIN);

        return userSvc.userOfIdentity(u);
    }
}

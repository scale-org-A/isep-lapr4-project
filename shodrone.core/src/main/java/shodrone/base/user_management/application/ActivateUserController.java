package shodrone.base.user_management.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.base.user_management.domain.Roles;

/**
 * Controller for activating deactivated system users.
 * 
 * This controller implements part of the functionality required by US212 (Disable/enable users).
 * It provides methods to list all deactivated users and to reactivate a specific user.
 * The controller ensures that only authorized users (administrators and power users)
 * can perform these operations.
 * 
 * When a user is activated, they will be able to authenticate into the system again
 * using their existing credentials.
 *
 * @author Francisco Oliveira 1230684
 */
@UseCaseController
public class ActivateUserController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();
    
    /**
     * Retrieves all currently deactivated users in the system.
     * 
     * This method requires that the current authenticated user has either POWER_USER
     * or ADMIN role. It delegates the actual user listing to the UserManagementService.
     * 
     * @return an Iterable containing all deactivated SystemUser objects
     * @throws IllegalStateException if the current user doesn't have the required permissions
     */
    public Iterable<SystemUser> deactivatedUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.POWER_USER, Roles.ADMIN);

        return userSvc.deactivatedUsers();
    }
    
    /**
     * Activates a specific user in the system.
     * 
     * This method requires that the current authenticated user has either POWER_USER
     * or ADMIN role. It delegates the actual user activation to the UserManagementService.
     * After activation, the user will be able to log into the system again.
     * 
     * @param user the SystemUser to be activated
     * @return the updated SystemUser object with the active flag set to true
     * @throws IllegalStateException if the current user doesn't have the required permissions
     * @throws IllegalArgumentException if the user is null or already active
     */
    public SystemUser activateUser(final SystemUser user) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.POWER_USER, Roles.ADMIN);
        return userSvc.activateUser(user);
    }
}

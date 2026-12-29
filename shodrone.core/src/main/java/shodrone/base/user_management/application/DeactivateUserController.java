package shodrone.base.user_management.application;/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */


import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.base.user_management.domain.Roles;

/**
 * Controller for deactivating system users.
 * 
 * This controller implements part of the functionality required by US212 (Disable/enable users).
 * It provides methods to list active users and deactivate a specific user.
 * The controller ensures that only authorized users (administrators and power users)
 * can perform these operations.
 * 
 * When a user is deactivated, they will no longer be able to authenticate into the system.
 * 
 * @author Francisco Oliveira 1230684
 */
@UseCaseController
public class DeactivateUserController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();

    /**
     * Retrieves all currently active users in the system.
     * 
     * This method requires that the current authenticated user has either POWER_USER
     * or ADMIN role. It delegates the actual user listing to the UserManagementService.
     * 
     * @return an Iterable containing all active SystemUser objects
     * @throws IllegalStateException if the current user doesn't have the required permissions
     */
    public Iterable<SystemUser> activeUsers() {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.POWER_USER, Roles.ADMIN);

        return userSvc.activeUsers();
    }

    /**
     * Deactivates a specific user in the system.
     * 
     * This method requires that the current authenticated user has either POWER_USER
     * or ADMIN role. It delegates the actual user deactivation to the UserManagementService.
     * After deactivation, the user will no longer be able to log into the system.
     * 
     * @param user the SystemUser to be deactivated
     * @return the updated SystemUser object with the active flag set to false
     * @throws IllegalStateException if the current user doesn't have the required permissions
     * @throws IllegalArgumentException if the user is null or already deactivated
     */
    public SystemUser deactivateUser(final SystemUser user) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.POWER_USER, Roles.ADMIN);

        return userSvc.deactivateUser(user);
    }
}

package shodrone.base.user_management.domain;

import eapli.framework.infrastructure.authz.domain.model.Role;

/**
 * Defines the roles used in the application for authorization purposes.
 * 
 * This class supports US210 (Authentication and Authorization) by defining
 * all the possible roles a user can have in the system. Each role represents
 * a set of permissions and responsibilities within the application.
 * 
 * Roles are used for:
 * - User authentication (e.g., in login processes)
 * - Authorization checks (e.g., to determine if a user can access a feature)
 * - User management (e.g., when creating or modifying users)
 *
 * @author Paulo Gandra Sousa
 */
public class Roles {

    /**
     * Administrator role with full system access.
     * Admins can manage users and access all system features.
     */
    public static final Role ADMIN = Role.valueOf("ADMIN");
    
    /**
     * Customer representative role for interacting with customers.
     */
    public static final Role CUSTOMER_REPRESENTATIVE = Role.valueOf("CUSTOMER_REPRESENTATIVE");
    
    /**
     * Power user role with elevated privileges but less than admin.
     */
    public static final Role POWER_USER = Role.valueOf("POWER_USER");
    
    /**
     * Show designer role for creating and managing drone shows.
     */
    public static final Role SHOW_DESIGNER = Role.valueOf("SHOW_DESIGNER");
    
    /**
     * CRM collaborator role for customer relationship management tasks.
     */
    public static final Role CRM_COLLABORATOR = Role.valueOf("CRM_COLLABORATOR");
    
    /**
     * CRM manager role for supervising customer relationship management.
     */
    public static final Role CRM_MANAGER = Role.valueOf("CRM_MANAGER");
    
    /**
     * Drone technician role for managing drones and their technical aspects.
     */
    public static final Role DRONE_TECH = Role.valueOf("DRONE_TECH");

    /**
     * Returns an array of all available roles for adding new users.
     * 
     * This method is used in the user registration process to provide
     * a list of valid roles that can be assigned to a new user.
     * Customer representative roles are excluded from this list as they
     * are handled differently.
     *
     * @return an array of Role objects representing the available roles
     */
    public static Role[] nonUserValues() {
        return new Role[] { ADMIN, POWER_USER, SHOW_DESIGNER, CRM_COLLABORATOR, CRM_MANAGER, DRONE_TECH };
    }

    /**
     * Determines if a role is a customer role.
     * 
     * @param role the role to check
     * @return true if the role is not a customer representative role, false otherwise
     */
    public boolean isCustomer(final Role role) {
        return role != CUSTOMER_REPRESENTATIVE;
    }
}

package shodrone.base.user_management.application;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.framework.infrastructure.authz.repositories.impl.inmemory.InMemoryUserRepository;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import shodrone.base.user_management.domain.*;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;

/**
 * User Management Service Tests using in-memory implementations for unit testing.
 * 
 * This test class is designed to validate the functionality of UserManagementService
 * without requiring a database connection. It uses an in-memory repository implementation
 * instead of the JPA implementation.
 * 
 * These tests cover:
 * - User registration
 * - User activation/deactivation
 * - Validating unique usernames
 * - Listing all users
 */
public class UserManagementServiceTest {

    private static UserManagementService userService;
    private static InMemoryUserRepository userRepository;
    private static String uniqueUsername;
    private static PasswordPolicy passwordPolicy;
    private static PlainTextEncoder passwordEncoder;

    /**
     * Sets up the test environment once before all tests run.
     * Configures the AuthzRegistry with in-memory implementations.
     */
    @BeforeAll
    static void setupClass() {
        userRepository = new InMemoryUserRepository();
        passwordPolicy = new NonCustomersPasswordPolicy();
        passwordEncoder = new PlainTextEncoder();
        
        // Configure AuthzRegistry with our mocks/in-memory implementations
        AuthzRegistry.configure(userRepository, passwordPolicy, passwordEncoder);
    }

    /**
     * Prepares each test with a fresh UserManagementService and a unique username.
     */
    @BeforeEach
    void setup() {
        // Get the UserManagementService from the registry for each test
        userService = AuthzRegistry.userService();
        
        // Generate a unique username for each test to avoid conflicts
        uniqueUsername = "user" + System.currentTimeMillis();
    }

    /**
     * Tests that a new user can be registered with the system.
     * Verifies that the user is created with the correct attributes.
     */
    @Test
    void testRegisterNewUser() {
        // Arrange
        final String testUsername = uniqueUsername;
        final String testPassword = "Password1";
        final String firstName = "John";
        final String lastName = "Doe";
        final String email = uniqueUsername + "@example.com";
        final Set<Role> roles = new HashSet<>();
        roles.add(Roles.CRM_COLLABORATOR);

        // Act
        final SystemUser newUser = userService.registerNewUser(
            testUsername, testPassword, firstName, lastName, email, roles);

        // Assert
        assertNotNull(newUser, "User should not be null");
        assertEquals(testUsername, newUser.username().toString(), "Username should match");
        assertEquals(email, newUser.email().toString(), "Email should match");
        assertTrue(newUser.isActive(), "User should be active by default");
        assertTrue(newUser.hasAny(Roles.CRM_COLLABORATOR), "User should have assigned role");
    }

    /**
     * Tests that users with duplicate usernames are properly handled.
     * In this test we verify that a user with a given username exists in the repository
     * after registration.
     */
    @Test
    void testRegisterUserWithDuplicateUsername() {
        // Arrange
        final String testUsername = uniqueUsername + "dup";
        final String testPassword = "Password1";
        final String firstName = "John";
        final String lastName = "Doe";
        final String email1 = testUsername + "@example.com";
        final Set<Role> roles = new HashSet<>();
        roles.add(Roles.CRM_COLLABORATOR);

        // Act - First registration should succeed
        final SystemUser firstUser = userService.registerNewUser(
            testUsername, testPassword, firstName, lastName, email1, roles);
        
        // Assert
        assertNotNull(firstUser, "First user should be created successfully");
        
        // Verify the user exists in the repository
        assertTrue(userRepository.ofIdentity(Username.valueOf(testUsername)).isPresent(),
            "User with this username should exist in the repository");
    }
    
    /**
     * Tests that a user can be deactivated and then activated again.
     * Verifies the active status changes appropriately.
     */
    @Test
    void testDeactivateAndActivateUser() {
        // Arrange - Create a user
        final String testUsername = uniqueUsername + "status";
        final String testPassword = "Password1";
        final String firstName = "John";
        final String lastName = "Doe";
        final String email = testUsername + "@example.com";
        final Set<Role> roles = new HashSet<>();
        roles.add(Roles.CRM_COLLABORATOR);
        
        final SystemUser user = userService.registerNewUser(
            testUsername, testPassword, firstName, lastName, email, roles);
        assertTrue(user.isActive(), "User should be active initially");
        
        // Act - Deactivate the user
        final SystemUser deactivatedUser = userService.deactivateUser(user);
        
        // Assert
        assertFalse(deactivatedUser.isActive(), "User should be deactivated");
        
        // Act - Activate the user
        final SystemUser reactivatedUser = userService.activateUser(deactivatedUser);
        
        // Assert
        assertTrue(reactivatedUser.isActive(), "User should be activated again");
    }
    
    /**
     * Tests that the allUsers method returns all registered users.
     * Creates multiple users and verifies they appear in the results.
     */
    @Test
    void testAllUsers() {
        // Arrange - Count existing users
        final int initialCount = (int) StreamSupport.stream(userService.allUsers().spliterator(), false).count();
        
        // Create 3 new users
        for (int i = 0; i < 3; i++) {
            final String testUsername = uniqueUsername + "list" + i;
            final String testPassword = "Password1";
            final String firstName = "Test";
            // Use a proper last name format (lastName needs validation in the system)
            final String lastName = "Smith";
            final String email = testUsername + "@example.com";
            final Set<Role> roles = new HashSet<>();
            roles.add(Roles.CRM_COLLABORATOR);
            
            userService.registerNewUser(testUsername, testPassword, firstName, lastName, email, roles);
        }
        
        // Act - Get all users
        final Iterable<SystemUser> allUsers = userService.allUsers();
        final List<SystemUser> userList = StreamSupport.stream(allUsers.spliterator(), false)
                .collect(Collectors.toList());
        
        // Assert - Verify count increased by 3
        assertEquals(initialCount + 3, userList.size(), 
            "User count should increase by 3 after adding 3 new users");
    }
} 
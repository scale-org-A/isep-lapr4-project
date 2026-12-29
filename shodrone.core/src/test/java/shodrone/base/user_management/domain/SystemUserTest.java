package shodrone.base.user_management.domain;

import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.authz.domain.model.Password;
import eapli.framework.infrastructure.authz.domain.model.Name;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.time.util.CurrentTimeCalendars;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class SystemUserTest {
    
    private String testUsername;
    private static final String TEST_PASSWORD = "TestPassword1";
    private String firstName;
    private String lastName;
    private String email;
    private Set<Role> roles;
    private Calendar createdOn;
    private SystemUserBuilder builder;
    private PlainTextEncoder encoder;
    private NonCustomersPasswordPolicy policy;
    
    @BeforeEach
    public void setup() {
        testUsername = "testuser" + System.currentTimeMillis();
        firstName = "Test";
        lastName = "User";
        email = testUsername + "@test.com";
        roles = new HashSet<>();
        roles.add(Roles.CRM_COLLABORATOR);
        createdOn = CurrentTimeCalendars.now();
        
        // Initialize builder with password policy and encoder
        builder = UserBuilderHelper.builder();
        encoder = new PlainTextEncoder();
        policy = new NonCustomersPasswordPolicy();
    }
    
    @Test
    public void testCreateSystemUser() {
        Optional<Password> password = Password.encodedAndValid(TEST_PASSWORD, policy, encoder);
        assertTrue(password.isPresent(), "Password should be valid");
        
        SystemUser user = builder
            .with(Username.valueOf(testUsername), password.get(), 
                  Name.valueOf(firstName, lastName), EmailAddress.valueOf(email))
            .withRoles(roles)
            .createdOn(createdOn)
            .build();
        
        assertNotNull(user, "User should not be null");
        assertEquals(testUsername, user.username().toString(), "Username should match");
        assertEquals(firstName, user.name().firstName(), "First name should match");
        assertEquals(lastName, user.name().lastName(), "Last name should match");
        assertEquals(email, user.email().toString(), "Email should match");
        assertTrue(user.isActive(), "User should be active by default");
        assertTrue(user.hasAny(Roles.CRM_COLLABORATOR), "User should have the assigned role");
    }
    
    @Test
    public void testDeactivateUser() {
        Optional<Password> password = Password.encodedAndValid(TEST_PASSWORD, policy, encoder);
        assertTrue(password.isPresent(), "Password should be valid");
        
        SystemUser user = builder
            .with(Username.valueOf(testUsername), password.get(), 
                  Name.valueOf(firstName, lastName), EmailAddress.valueOf(email))
            .withRoles(roles)
            .createdOn(createdOn)
            .build();
            
        assertTrue(user.isActive(), "User should be active initially");
        
        user.deactivate(CurrentTimeCalendars.now());
        
        assertFalse(user.isActive(), "User should be deactivated");
    }
    
    @Test
    public void testActivateUser() {
        Optional<Password> password = Password.encodedAndValid(TEST_PASSWORD, policy, encoder);
        assertTrue(password.isPresent(), "Password should be valid");
        
        SystemUser user = builder
            .with(Username.valueOf(testUsername), password.get(), 
                  Name.valueOf(firstName, lastName), EmailAddress.valueOf(email))
            .withRoles(roles)
            .createdOn(createdOn)
            .build();
            
        user.deactivate(CurrentTimeCalendars.now());
        assertFalse(user.isActive(), "User should be deactivated initially");
        
        user.activate();
        
        assertTrue(user.isActive(), "User should be activated");
    }
    
    @Test
    public void testUserRoles() {
        Optional<Password> password = Password.encodedAndValid(TEST_PASSWORD, policy, encoder);
        assertTrue(password.isPresent(), "Password should be valid");
        
        SystemUser user = builder
            .with(Username.valueOf(testUsername), password.get(), 
                  Name.valueOf(firstName, lastName), EmailAddress.valueOf(email))
            .withRoles(roles)
            .createdOn(createdOn)
            .build();
        
        // Test hasAny
        assertTrue(user.hasAny(Roles.CRM_COLLABORATOR), "User should have CRM_COLLABORATOR role");
        assertFalse(user.hasAny(Roles.ADMIN), "User should not have ADMIN role");
        
        // Test hasAll
        assertTrue(user.hasAll(Roles.CRM_COLLABORATOR), "User should have all required roles");
        assertFalse(user.hasAll(Roles.CRM_COLLABORATOR, Roles.ADMIN), "User should not have all required roles");
    }
    
    @Test
    public void testPasswordMatching() {
        Optional<Password> password = Password.encodedAndValid(TEST_PASSWORD, policy, encoder);
        assertTrue(password.isPresent(), "Password should be valid");
        
        SystemUser user = builder
            .with(Username.valueOf(testUsername), password.get(), 
                  Name.valueOf(firstName, lastName), EmailAddress.valueOf(email))
            .withRoles(roles)
            .createdOn(createdOn)
            .build();
        
        assertTrue(user.passwordMatches(TEST_PASSWORD, encoder), "Password should match");
        assertFalse(user.passwordMatches("WrongPassword", encoder), "Password should not match");
    }
} 
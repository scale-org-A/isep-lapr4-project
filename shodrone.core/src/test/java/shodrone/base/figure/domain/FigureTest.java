package shodrone.base.figure.domain;

import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.framework.time.util.CurrentTimeCalendars;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerName;
import shodrone.base.customer.domain.CustomerType;
import shodrone.base.customer.domain.CustomerVAT;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;
import shodrone.base.user_management.domain.Roles;
import shodrone.base.user_management.domain.UserBuilderHelper;
import shodrone.base.utils.Address;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FigureTest {

    private Figure validFigure;
    private Figure anotherFigure;
    private Figure differentFigure;
    private FigureCategory validCategory;
    private SystemUser creator;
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
    void setUp() {
        testUsername = "testuser" + System.currentTimeMillis();
        firstName = "Test";
        lastName = "User";
        email = testUsername + "@test.com";
        roles = new HashSet<>();
        roles.add(Roles.CRM_COLLABORATOR);
        createdOn = CurrentTimeCalendars.now();
        builder = UserBuilderHelper.builder();
        encoder = new PlainTextEncoder();
        policy = new NonCustomersPasswordPolicy();


        Optional<Password> password = Password.encodedAndValid(TEST_PASSWORD, policy, encoder);
        assertTrue(password.isPresent(), "Password should be valid");

        SystemUser user = builder
                .with(Username.valueOf(testUsername), password.get(),
                        Name.valueOf(firstName, lastName), EmailAddress.valueOf(email))
                .withRoles(roles)
                .createdOn(createdOn)
                .build();

        creator = user;



        Customer customer = new Customer(new CustomerName("customer"), new CustomerVAT("PT123456789"), new Address("ola", "city", "state", "4405-906", "portugal"), CustomerType.REGULAR);
        validCategory = new FigureCategory("Test","test");
       validFigure = new Figure(
             new FigureCode("F123"),
               new Description("Test figure"),
               new Version(1),
              FigureCatalogueStatus.ACTIVE,
               validCategory,
               new DSLCode("DSL_CODE"),
              new CreationDate(LocalDate.now()),
               new LastStatusUpdateDate(LocalDate.now()),
               new ExclusivityClause(customer, LocalDate.now()),
               new HashSet<>(),
               creator
       );

        anotherFigure = new Figure(
            new FigureCode("F123"),
                new Description("Test figure"),
                new Version(1),
                FigureCatalogueStatus.ACTIVE,
               validCategory,
                new DSLCode("DSL_CODE"),
                new CreationDate(LocalDate.now()),
               new LastStatusUpdateDate(LocalDate.now()),
                new ExclusivityClause(customer, LocalDate.now()),
               new HashSet<>(),
                creator
        );

         differentFigure = new Figure(
               new FigureCode("F124"),
                new Description("Different figure"), new Version(1), FigureCatalogueStatus.ACTIVE, validCategory, new DSLCode("DSL_CODE_2"), new CreationDate(LocalDate.now()), new LastStatusUpdateDate(LocalDate.now()), new ExclusivityClause(customer, LocalDate.now()), new HashSet<>(), creator);
    }

    @Test void ensureFigureIsCreatedSuccessfully() {
        assertNotNull(validFigure);assertEquals("F123", validFigure.getFigureCode().toString());assertEquals("Test figure", validFigure.getDescription().toString());}

    @Test void ensureDecommissionFigureUpdatesStatus() {
        validFigure.decommissionFigure();
        assertEquals(FigureCatalogueStatus.DECOMMISSIONED, validFigure.getStatus());assertNotNull(validFigure.getStatusLastUpdateDate());assertEquals(LocalDate.now().toString(), validFigure.getStatusLastUpdateDate().toString());
    }
        @Test void ensureSameAsReturnsTrueForSameFigure() {assertTrue(validFigure.sameAs(anotherFigure));}@Test void ensureSameAsReturnsFalseForDifferentFigures() {
            assertFalse(validFigure.sameAs(differentFigure));}
}

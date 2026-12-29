package shodrone.base.showproposal.domain;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.repositories.impl.inmemory.InMemoryUserRepository;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerBuilder;
import shodrone.base.customer.domain.CustomerType;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneModelName;
import shodrone.base.dronemodel.domain.DroneWindBehaviour;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.figure.domain.Description;
import shodrone.base.programminglanguage.domain.LanguageVersion;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateContent;
import shodrone.base.proposaltemplate.domain.TemplateName;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;
import shodrone.base.user_management.domain.Roles;
import shodrone.base.utils.Address;
import shodrone.base.utils.FQClassName;


public class ShowProposalTest {
    private static UserManagementService userService;
    private static InMemoryUserRepository userRepository;
    private static PasswordPolicy passwordPolicy;
    private static PlainTextEncoder passwordEncoder;
    private static SystemUser newUser;
    ShowProposal showProposal;
    @BeforeAll
    static void setupClass() {

        userRepository = new InMemoryUserRepository();
        passwordPolicy = new NonCustomersPasswordPolicy();
        passwordEncoder = new PlainTextEncoder();
        final String testUsername = "testCollaborator";
        final String testPassword = "Password1";
        final String firstName = "John";
        final String lastName = "Doe";
        final String email = "testCollaborator" + "@example.com";
        final Set<Role> roles = new HashSet<>();
        roles.add(Roles.CRM_COLLABORATOR);
        // Configure AuthzRegistry with our mocks/in-memory implementations
        AuthzRegistry.configure(userRepository, passwordPolicy, passwordEncoder);
        userService = AuthzRegistry.userService();
        newUser = userService.registerNewUser(
                testUsername, testPassword, firstName, lastName, email, roles);
    }
    @BeforeEach
    public void setUp() {

        // This method can be used to set up any common test data or configurations
        // before each test is run, if needed.
        CustomerBuilder builder = new CustomerBuilder();
        Customer customer = builder
                .withName("John Doe")
                .withVAT("PT123456008")
                .withAddress("Rua da Alegria", "Lisboa", "Lisboa","1234-123","Portugal")
                .withType(CustomerType.REGULAR)
                .build();
        Date dt = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE, 10);
        dt = c.getTime();
        Address address = new Address("Rua da Alegria", "Lisboa", "Lisboa","1234-123","Portugal");
        ShowRequest showRequest = new ShowRequest("Proper bunch of drones, all in the sky, flying high", 1000, dt, address, true, "No special indications", "1h", customer);
        final TemplateName name = new TemplateName("Basic Show Package");
        final String text = "Dear Sirs,\n" +
                "[Company name]\n" +
                "[Address with postal code and country]\n" +
                "[VAT Number]\n" +
                "\n" +
                "Reference [proposal number] / [date]\n" +
                "Show Proposal\n" +
                "\n" +
                "Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.\n" +
                "Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link [link to show video] there is a video with a simulation of the proposed show.\n" +
                "\n" +
                "With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of [insurance amount] for the show. Detailed show data is presented in the attachment.\n" +
                "\n" +
                "Being certain that we will be the target of your preference.\n" +
                "\n" +
                "We subscribe at your disposal.\n" +
                "\n" +
                "Best regards,\n" +
                "\n" +
                "[CRM Manager Name]\n" +
                "CRM Manager\n" +
                "\n" +
                "[page break]\n" +
                "\n" +
                "Attachment – Show Details [show proposal number]\n" +
                "\n" +
                "Location – [GPS coordinates of the location]\n" +
                "Date – [date of the event]\n" +
                "Time – [time of the event]\n" +
                "Duration – [duration] minutes\n" +
                "\n" +
                "#List of used drones\n" +
                "[model] – [quantity] units.\n" +
                "...\n" +
                "\n" +
                "#List of figures\n" +
                "[position in show] – [figure name]";
        final TemplateContent content= new TemplateContent(text);
        final ProposalTemplate template = new ProposalTemplate(name, content, "PORTUGUESE");
        DroneModelName modelName = new DroneModelName("High Performance Drone");
        DroneWindBehaviour droneWindBehaviour = new DroneWindBehaviour(0.5, 0.5, 0.5, true);
        List<DroneWindBehaviour> droneWindBehaviours = List.of(droneWindBehaviour);
        Designation languageName = Designation.valueOf("Python");
        LanguageVersion languageVersion = new LanguageVersion(3);
        FQClassName fqClassName = FQClassName.valueOf("shodrone.base.programminglanguage.domain.PythonLanguage");
        ProgrammingLanguage language = new ProgrammingLanguage(languageName, languageVersion, fqClassName);
        Quantity quantity = new Quantity(10);
        DroneModel droneModel = new DroneModel(modelName, droneWindBehaviours, language, quantity, 1);
        DroneModels droneModels = new DroneModels(Map.of(droneModel,quantity));
        Description description = new Description("Big show");
        LocalDate date = LocalDate.now().plusDays(9);
        ShowProposalStatus status = ShowProposalStatus.WAITING;
        Insurance insurance = new Insurance(1000000);
        showProposal = new ShowProposal(new ShowProposalId(),showRequest,template,droneModels,description,date,status,newUser,insurance);
    }
    @Test
    public void ensureShowProposalIsAcceptedByCRM() {
        FeedBack feedBack = new FeedBack("");
        showProposal.acceptProposal(feedBack);
        // When
        boolean isAccepted = showProposal.crmAcceptProposal();
        Assertions.assertTrue(isAccepted && showProposal.isAcceptedByCRM());
    }

    @Test
    public void ensureShowProposalCantBeAcceptedByCRMWhenCustomerHasntAcceptedYet() {
        // When
        boolean isAccepted = showProposal.crmAcceptProposal();
        Assertions.assertFalse(isAccepted || showProposal.isAcceptedByCRM());
    }

    @Test
    public void ensureShowProposalCanHaveDronesAdded() {
        DroneModelName modelName = new DroneModelName("High Performance Drone2");
        DroneWindBehaviour droneWindBehaviour = new DroneWindBehaviour(0.5, 0.5, 0.5, true);
        List<DroneWindBehaviour> droneWindBehaviours = List.of(droneWindBehaviour);
        Designation languageName = Designation.valueOf("Python");
        LanguageVersion languageVersion = new LanguageVersion(3);
        FQClassName fqClassName = FQClassName.valueOf("shodrone.base.programminglanguage.domain.PythonLanguage");
        ProgrammingLanguage language = new ProgrammingLanguage(languageName, languageVersion, fqClassName);
        Quantity quantity = new Quantity(11);
        DroneModel droneModel = new DroneModel(modelName, droneWindBehaviours, language, quantity, 1);
        showProposal.addDrones(showProposal.getDroneModels().addDroneModels(Map.of(droneModel,quantity)));
        // Assert
        Assertions.assertTrue(showProposal.getDroneModels().getDroneModels().containsKey(droneModel));
    }
}

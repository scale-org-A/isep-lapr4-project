package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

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

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Domain tests for video functionality in ShowProposal class.
 * Tests all video-related business rules and behaviors.
 */
@DisplayName("ShowProposal Video Functionality Domain Tests")
public class ShowProposalVideoTest {

    private ShowProposal showProposal;
    private SystemUser creator;

    @BeforeEach
    void setUp() {
        // Setup user management
        InMemoryUserRepository userRepository = new InMemoryUserRepository();
        PasswordPolicy passwordPolicy = new NonCustomersPasswordPolicy();
        PlainTextEncoder passwordEncoder = new PlainTextEncoder();
        AuthzRegistry.configure(userRepository, passwordPolicy, passwordEncoder);
        UserManagementService userService = AuthzRegistry.userService();

        final String testUsername = "testCollaborator";
        final String testPassword = "Password1";
        final String firstName = "John";
        final String lastName = "Doe";
        final String email = "testCollaborator@example.com";
        final Set<Role> roles = new HashSet<>();
        roles.add(Roles.CRM_COLLABORATOR);

        creator = userService.registerNewUser(testUsername, testPassword, firstName, lastName, email, roles);

        // Create test data
        CustomerBuilder builder = new CustomerBuilder();
        Customer customer = builder
                .withName("John Doe")
                .withVAT("PT123456008")
                .withAddress("Rua da Alegria", "Lisboa", "Lisboa", "1234-123", "Portugal")
                .withType(CustomerType.REGULAR)
                .build();

        Date dt = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE, 10);
        dt = c.getTime();

        Address address = new Address("Rua da Alegria", "Lisboa", "Lisboa", "1234-123", "Portugal");
        ShowRequest showRequest = new ShowRequest("Proper bunch of drones, all in the sky, flying high", 
                1000, dt, address, true, "No special indications", "1h", customer);

        final TemplateName name = new TemplateName("Basic Show Package");
        final String text = "Template content";
        final TemplateContent content = new TemplateContent(text);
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
        DroneModels droneModels = new DroneModels(Map.of(droneModel, quantity));

        Description description = new Description("Big show");
        LocalDate date = LocalDate.now().plusDays(9);
        ShowProposalStatus status = ShowProposalStatus.WAITING;
        Insurance insurance = new Insurance(1000000);

        showProposal = new ShowProposal(new ShowProposalId(), showRequest, template, droneModels, 
                description, date, status, creator, insurance);
    }

    @Test
    @DisplayName("Should initially have no video")
    void shouldInitiallyHaveNoVideo() {
        // Given & When & Then
        assertFalse(showProposal.hasVideo());
        assertNull(showProposal.getVideoPath());
        assertNull(showProposal.getVideoDescription());
    }

    @Test
    @DisplayName("Should add video with valid path and description")
    void shouldAddVideoWithValidPathAndDescription() {
        // Given
        String videoPath = "/uploads/videos/show_video.mp4";
        String videoDescription = "Amazing drone show simulation";

        // When
        showProposal.editProposalVideo(videoPath, videoDescription);

        // Then
        assertTrue(showProposal.hasVideo());
        assertEquals(videoPath, showProposal.getVideoPath());
        assertEquals(videoDescription, showProposal.getVideoDescription());
    }

    @Test
    @DisplayName("Should throw exception for null video path")
    void shouldThrowExceptionForNullVideoPath() {
        // Given
        String videoDescription = "Valid description";

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> showProposal.editProposalVideo(null, videoDescription));
        assertEquals("Video path cannot be null or empty", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception for empty video path")
    void shouldThrowExceptionForEmptyVideoPath() {
        // Given
        String videoDescription = "Valid description";

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> showProposal.editProposalVideo("", videoDescription));
        assertEquals("Video path cannot be null or empty", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception for null video description")
    void shouldThrowExceptionForNullVideoDescription() {
        // Given
        String videoPath = "/uploads/videos/show_video.mp4";

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> showProposal.editProposalVideo(videoPath, null));
        assertEquals("Video description cannot be null or empty", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception for video description exceeding 500 characters")
    void shouldThrowExceptionForVideoDescriptionExceeding500Characters() {
        // Given
        String videoPath = "/uploads/videos/show_video.mp4";
        String longDescription = "A".repeat(501); // 501 characters

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> showProposal.editProposalVideo(videoPath, longDescription));
        assertEquals("Video description cannot exceed 500 characters", exception.getMessage());
    }

    @Test
    @DisplayName("Should accept video description with exactly 500 characters")
    void shouldAcceptVideoDescriptionWithExactly500Characters() {
        // Given
        String videoPath = "/uploads/videos/show_video.mp4";
        String maxDescription = "A".repeat(500); // Exactly 500 characters

        // When
        showProposal.editProposalVideo(videoPath, maxDescription);

        // Then
        assertTrue(showProposal.hasVideo());
        assertEquals(videoPath, showProposal.getVideoPath());
        assertEquals(maxDescription, showProposal.getVideoDescription());
        assertEquals(500, showProposal.getVideoDescription().length());
    }

    @Test
    @DisplayName("Should handle different video file formats")
    void shouldHandleDifferentVideoFileFormats() {
        // Given
        String[] videoFormats = {
            "/uploads/videos/show.mp4",
            "/uploads/videos/show.avi",
            "/uploads/videos/show.mov",
            "/uploads/videos/show.wmv",
            "/uploads/videos/show.flv",
            "/uploads/videos/show.mkv"
        };
        String description = "Video description";

        for (String videoPath : videoFormats) {
            // When
            showProposal.editProposalVideo(videoPath, description);

            // Then
            assertTrue(showProposal.hasVideo());
            assertEquals(videoPath, showProposal.getVideoPath());
            assertEquals(description, showProposal.getVideoDescription());
        }
    }

    @Test
    @DisplayName("Should maintain video information after other operations")
    void shouldMaintainVideoInformationAfterOtherOperations() {
        // Given
        String videoPath = "/uploads/videos/show_video.mp4";
        String videoDescription = "Amazing drone show simulation";
        showProposal.editProposalVideo(videoPath, videoDescription);

        // When - Perform other operations
        showProposal.updateStatus(ShowProposalStatus.ACCEPTEDBYCUSTOMER);
        FeedBack feedback = new FeedBack("Great proposal!");
        showProposal.acceptProposal(feedback);

        // Then - Video information should be preserved
        assertTrue(showProposal.hasVideo());
        assertEquals(videoPath, showProposal.getVideoPath());
        assertEquals(videoDescription, showProposal.getVideoDescription());
    }

    @Test
    @DisplayName("Should include video information in toString when video exists")
    void shouldIncludeVideoInformationInToStringWhenVideoExists() {
        // Given
        String videoPath = "/uploads/videos/show_video.mp4";
        String videoDescription = "Amazing drone show simulation";
        showProposal.editProposalVideo(videoPath, videoDescription);

        // When
        String toStringResult = showProposal.toString();

        // Then
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("hasVideo=true"));
    }

    @Test
    @DisplayName("Should include video information in toString when no video exists")
    void shouldIncludeVideoInformationInToStringWhenNoVideoExists() {
        // Given & When
        String toStringResult = showProposal.toString();

        // Then
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("hasVideo=false"));
    }
} 
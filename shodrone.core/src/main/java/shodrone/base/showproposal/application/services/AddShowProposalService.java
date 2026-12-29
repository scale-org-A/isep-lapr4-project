package shodrone.base.showproposal.application.services;


import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.dronemodel.dto.DroneModelDTO;
import shodrone.base.dronemodel.repositories.DroneModelRepository;

import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateName;
import shodrone.base.showproposal.application.ShowProposalBuilder;
import shodrone.base.showproposal.domain.DroneModels;
import shodrone.base.showproposal.domain.Insurance;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showproposal.repositories.ProposalTemplateRepository;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.repositories.ShowRequestRepository;
import shodrone.base.user_management.domain.Roles;


import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service for adding show proposals.
 * 
 * This service provides methods for creating show proposals in response to customer show requests.
 */
public class AddShowProposalService {
    private final TransactionalContext txCtx;
    private final ShowProposalRepository showProposalRepository;
    private final ShowRequestRepository showRequestRepository;
    private final DroneModelRepository droneModelRepository;
    private final ProposalTemplateRepository templateRepository;
    private final AuthorizationService authService;

    /**
     * Constructs a new AddShowProposalService with the required repositories and services.
     * The repositories are obtained from the PersistenceContext with proper transaction management.
     */
    public AddShowProposalService() {
        this.txCtx = PersistenceContext.repositories().newTransactionalContext();
        this.showProposalRepository = PersistenceContext.repositories().showProposals(txCtx);
        this.showRequestRepository = PersistenceContext.repositories().showRequest();
        this.droneModelRepository = PersistenceContext.repositories().droneModels();
        this.templateRepository = PersistenceContext.repositories().proposalTemplates();
        this.authService = AuthzRegistry.authorizationService();
    }

    /**
     * Gets all available templates that can be used for creating show proposals.
     *
     * @return An iterable of available templates
     */
    public Iterable<ProposalTemplate> getAvailableTemplates() {
        // Ensure the user has the CRM Collaborator role
        authService.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);
        
        return templateRepository.findActive();
    }

    /**
     * Gets all available drone models that can be used for creating show proposals.
     *
     * @return An iterable of available drone models
     */
    public Iterable<DroneModel> getAvailableDroneModels() {
        return droneModelRepository.findAllDroneModels();
    }

    /**
     * Creates a new show proposal for a specific show request.
     *
     * @param requestId The ID of the show request
     * @param name The name of the template to use
     * @param droneModels The ID of the drone model to use
     * @param totalDrones The total number of drones for the show
     * @param description A description of the proposal
     * @return The created show proposal
     * @throws IllegalArgumentException if any of the provided IDs do not exist
     */
    public ShowProposal createShowProposal(String requestId, String name, Map<DroneModelDTO, Integer> droneModels,
                                          int totalDrones, String description, double insuranceAmount) {
        // Ensure the user has the CRM Collaborator role
        authService.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);

        // Begin transaction to ensure data is committed to the database
        txCtx.beginTransaction();
        try {
            SystemUser currentUser = authService.session().get().authenticatedUser();
            
            // Find the show request
            ShowRequest showRequest = findShowRequestById(requestId);

            var templateName = TemplateName.valueOf(name);
            
            // Find the template
            var optionalTemplate = templateRepository.findByName(templateName);
            var template = optionalTemplate.orElseThrow(() ->
                    new IllegalArgumentException("Category with name '" + optionalTemplate + "' not found."));
            // Find the drone model
            DroneModels droneModels2 = new DroneModels(droneModels.entrySet().stream()
                    .map(entry -> {
                        DroneModel droneModel = findDroneModelById(entry.getKey().droneModelID());
                        return Map.entry(droneModel, new Quantity(entry.getValue()));
                    })
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));

            // Create the show proposal
            ShowProposal proposal = new ShowProposalBuilder()
                    .withShowRequest(showRequest)
                    .withTemplate(template)
                    .withDroneModels(droneModels2)
                    .withTotalDrones(totalDrones)
                    .withDescription(description)
                    .withCreationDate(LocalDate.now())
                    .withStatus(ShowProposalStatus.DRAFT)
                    .withCreator(currentUser)
                    .withInsuranceAmount(new Insurance(insuranceAmount))
                    .build();
            
            // Save the proposal
            ShowProposal savedProposal = showProposalRepository.save(proposal);
            
            // Commit the transaction to ensure data is persisted
            txCtx.commit();
            
            System.out.println("DEBUG: Show proposal successfully committed to database with ID: " + savedProposal.getId());
            
            return savedProposal;
        } catch (Exception e) {
            txCtx.rollback();
            System.err.println("DEBUG: Error creating show proposal, transaction rolled back: " + e.getMessage());
            throw new RuntimeException("Error creating show proposal: " + e.getMessage(), e);
        }
    }

    /**
     * Finds a show request by its ID.
     *
     * @param requestId The ID of the show request to find
     * @return The found show request
     * @throws IllegalArgumentException if no show request exists with the provided ID
     */
    public ShowRequest findShowRequestById(String requestId) {
        Optional<ShowRequest> showRequest = showRequestRepository.findById(requestId);
        if (showRequest.isEmpty()) {
            throw new IllegalArgumentException("Show request with ID " + requestId + " does not exist.");
        }
        return showRequest.get();
    }

    /**
     * Finds a drone model by its ID.
     *
     * @param droneModelId The ID of the drone model to find
     * @return The found drone model
     * @throws IllegalArgumentException if no drone model exists with the provided ID
     */
    private DroneModel findDroneModelById(Long droneModelId) {
        Optional<DroneModel> droneModel = Optional.of(droneModelRepository.findDroneModelByID(droneModelId));
        if (droneModel.isEmpty()) {
            throw new IllegalArgumentException("Drone model with ID " + droneModelId + " does not exist.");
        }
        return droneModel.get();
    }

    public Iterable<ShowRequest> findShowRequests() {
        return showRequestRepository.findAll();
    }
}

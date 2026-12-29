package aggregate.controllers;

import org.springframework.stereotype.Service;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.dto.DroneModelDTO;
import shodrone.base.showproposal.application.services.AddShowProposalService;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showrequest.domain.ShowRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Service for managing show proposals in the REST API.
 */
@Service
public class ShowProposalService {
    private final AddShowProposalService proposalService;

    /**
     * Constructs a new ShowProposalService with the required controllers.
     */
    public ShowProposalService() {
        this.proposalService = new AddShowProposalService();

    }

    /**
     * Gets all available show requests.
     *
     * @return A list of available show requests
     */
    public List<ShowRequest> getAvailableShowRequests() {
        Iterable<ShowRequest> requests = proposalService.findShowRequests();
        List<ShowRequest> requestList = new ArrayList<>();
        requests.forEach(requestList::add);
        return requestList;
    }

    /**
     * Gets all available templates for creating show proposals.
     *
     * @return A list of available templates
     */
    public List<ProposalTemplate> getAvailableTemplates() {
        Iterable<ProposalTemplate> templates = proposalService.getAvailableTemplates();
        List<ProposalTemplate> templateList = new ArrayList<>();
        templates.forEach(templateList::add);
        return templateList;
    }

    /**
     * Gets all available drone models for creating show proposals.
     *
     * @return A list of available drone models
     */
    public List<DroneModel> getAvailableDroneModels() {
        Iterable<DroneModel> droneModels = proposalService.getAvailableDroneModels();
        List<DroneModel> droneModelList = new ArrayList<>();
        droneModels.forEach(droneModelList::add);
        return droneModelList;
    }

    /**
     * Creates a new show proposal.
     *
     * @param requestId The ID of the show request
     * @param templateId The ID of the template to use
     * @param droneModels The ID of the drone model to use
     * @param totalDrones The total number of drones for the show
     * @param description A description of the proposal
     * @return The created show proposal
     * @throws IllegalArgumentException if any of the provided IDs do not exist
     */
    public ShowProposal createShowProposal(String requestId, String templateId, Map<DroneModelDTO, Integer> droneModels,
                                          int totalDrones, String description, double insuranceAmount) {
        return proposalService.createShowProposal(requestId, templateId, droneModels, totalDrones, description, insuranceAmount);
    }
}
package api.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import aggregate.controllers.ShowProposalService;
import api.dto.ShowProposalDTO;
import api.dto.ShowRequestDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.dto.DroneModelDTO;
import shodrone.base.dronemodel.dto.DroneModelDTOMapper;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.dto.ProposalTemplateDTO;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showrequest.domain.ShowRequest;

/**
 * REST API controller for managing show proposals.
 */
@RestController
@RequestMapping("/api/proposals")
@CrossOrigin(origins = "*")
@Tag(name = "Show Proposals", description = "API for managing show proposals")
public class ShowProposalResource {
    private final ShowProposalService proposalService;

    /**
     * Constructs a new ShowProposalResource with the required service.
     *
     * @param proposalService The service for managing show proposals
     */
    public ShowProposalResource(ShowProposalService proposalService) {
        this.proposalService = proposalService;
    }

    /**
     * Gets all available show requests.
     *
     * @return A list of available show requests
     */
    @GetMapping("/requests")
    @Operation(summary = "Get available show requests", description = "Returns all available show requests")
    public ResponseEntity<List<ShowRequestDTO>> getAvailableShowRequests() {
        try {
            List<ShowRequest> requests = proposalService.getAvailableShowRequests();
            List<ShowRequestDTO> requestDTOs = requests.stream()
                    .map(this::mapToShowRequestDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(requestDTOs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Gets all available templates for creating show proposals.
     *
     * @return A list of available templates
     */
    @GetMapping("/templates")
    @Operation(summary = "Get available templates", description = "Returns all available templates for creating show proposals")
    public ResponseEntity<List<ProposalTemplateDTO>> getAvailableTemplates() {
        try {
            List<ProposalTemplate> templates = proposalService.getAvailableTemplates();
            List<ProposalTemplateDTO> templateDTOs = templates.stream()
                    .map(this::mapToProposalTemplateDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(templateDTOs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Gets all available drone models for creating show proposals.
     *
     * @return A list of available drone models
     */
    @GetMapping("/drone-models")
    @Operation(summary = "Get available drone models", description = "Returns all available drone models for creating show proposals")
    public ResponseEntity<List<DroneModelDTO>> getAvailableDroneModels() {
        try {
            List<DroneModel> droneModels = proposalService.getAvailableDroneModels();
            List<DroneModelDTO> droneModelDTOs = droneModels.stream()
                    .map(this::mapToDroneModelDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(droneModelDTOs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Creates a new show proposal.
     *
     * @param proposalDTO The data for creating the proposal
     * @return The created show proposal
     */
    @PostMapping
    @Operation(summary = "" +
            "Create show proposal", description = "Creates a new show proposal")
    public ResponseEntity<ShowProposalDTO> createShowProposal(@RequestBody ShowProposalDTO proposalDTO) {
        try {
            ShowProposal proposal = proposalService.createShowProposal(
                    proposalDTO.getRequestId(),
                    proposalDTO.getTemplateId(),
                    proposalDTO.getDroneModels(),
                    proposalDTO.getTotalDrones(),
                    proposalDTO.getDescription(),
                    proposalDTO.getInsuranceAmount()
            );
            ShowProposalDTO createdProposalDTO = mapToShowProposalDTO(proposal);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdProposalDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Maps a ShowRequest to a ShowRequestDTO.
     *
     * @param showRequest The show request to map
     * @return The mapped DTO
     */
    private ShowRequestDTO mapToShowRequestDTO(ShowRequest showRequest) {
        ShowRequestDTO dto = new ShowRequestDTO();
        dto.setId(showRequest.getId().toString());
        dto.setCustomerName(showRequest.getCustomer().getCustomerName().toString());
        dto.setEventDate(showRequest.getDate().toString());
        dto.setLocation(showRequest.getPlace().toString());
        dto.setDescription(showRequest.getDescription().toString());
        return dto;
    }

    /**
     * Maps a ProposalTemplate to a ProposalTemplateDTO.
     *
     * @param template The template to map
     * @return The mapped DTO
     */

    private ProposalTemplateDTO mapToProposalTemplateDTO(ProposalTemplate template) {
        ProposalTemplateDTO dto = new ProposalTemplateDTO(template.getName().toString(), template.getContent().toString(), template.getCreationDate().toString(), template.getPlugin());
        return dto;
    }

    /**
     * Maps a DroneModel to a DroneModelDTO.
     *
     * @param droneModel The drone model to map
     * @return The mapped DTO
     */
    private DroneModelDTO mapToDroneModelDTO(DroneModel droneModel) {
        return DroneModelDTOMapper.toDTO(droneModel);
    }

    /**
     * Maps a ShowProposal to a ShowProposalDTO.
     *
     * @param proposal The show proposal to map
     * @return The mapped DTO
     */
    private ShowProposalDTO mapToShowProposalDTO(ShowProposal proposal) {
        ShowProposalDTO dto = new ShowProposalDTO();
        dto.setId(proposal.getId().toString());
        dto.setRequestId(proposal.getShowRequest().getId().toString());
        dto.setTemplateId(proposal.getTemplate().getId().toString());
        Map<DroneModelDTO, Integer> droneModels = proposal.getDroneModels().getDroneModels()
                .entrySet().stream()
                .collect(Collectors.toMap(entry -> mapToDroneModelDTO(entry.getKey()),
                        entry -> entry.getValue()
                ));
        dto.setDroneModels(droneModels);
        dto.setTotalDrones(proposal.getDroneModels().getTotalQuantity());
        dto.setDescription(proposal.getDescription().getDescription());
        dto.setCreationDate(proposal.getCreationDate().toString());
        dto.setStatus(proposal.getStatus().toString());
        dto.setCreatorId(proposal.getCreator().identity().toString());
        return dto;
    }
}

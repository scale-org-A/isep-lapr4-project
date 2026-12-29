package api.controller;

import aggregate.controllers.VideoProposalService;
import api.dto.ShowProposalDTO;
import api.dto.VideoUploadResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import shodrone.base.dronemodel.dto.DroneModelDTO;
import shodrone.base.dronemodel.dto.DroneModelDTOMapper;
import shodrone.base.showproposal.domain.ShowProposal;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * REST API controller for managing video uploads for show proposals.
 */
@RestController
@RequestMapping("/api/proposals/videos")
@CrossOrigin(origins = "*")
public class VideoProposalResource {
    private final VideoProposalService videoService;

    /**
     * Constructs a new VideoProposalResource with the required service.
     *
     * @param videoService The service for managing video uploads
     */
    public VideoProposalResource(VideoProposalService videoService) {
        this.videoService = videoService;
    }

    /**
     * Gets all available proposals that are in DRAFT status.
     *
     * @return A list of available proposals
     */
    @GetMapping("/available")
    public ResponseEntity<List<ShowProposalDTO>> getAvailableProposals() {
        try {
            List<ShowProposal> proposals = videoService.getAvailableProposals();
            List<ShowProposalDTO> proposalDTOs = proposals.stream()
                    .map(this::mapToShowProposalDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(proposalDTOs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Uploads a video file to a specific proposal.
     *
     * @param proposalId The ID of the proposal to add the video to
     * @param videoFile The video file to upload
     * @param description A description of the video
     * @return Information about the uploaded video
     */
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<VideoUploadResponseDTO> uploadVideo(
            @RequestParam("proposalId") String proposalId,
            @RequestParam("videoFile") MultipartFile videoFile,
            @RequestParam("description") String description) {
        
        try {
            if (videoFile.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            
            ShowProposal updatedProposal = videoService.uploadVideo(proposalId, videoFile, description);
            
            VideoUploadResponseDTO response = new VideoUploadResponseDTO();
            response.setProposalId(updatedProposal.getId().toString());
            response.setVideoPath(updatedProposal.getVideoPath());
            response.setVideoDescription(updatedProposal.getVideoDescription());
            response.setUploadDate(updatedProposal.getCreationDate().toString());
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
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
        Map<DroneModelDTO, Integer> droneModels = proposal.getDroneModels().getDroneModels().entrySet().stream()
                .map(entry -> new HashMap.SimpleEntry<>(
                        DroneModelDTOMapper.toDTO(entry.getKey()),
                        entry.getValue())).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        dto.setDroneModels(droneModels);
        dto.setTotalDrones(proposal.getDroneModels().getTotalQuantity());
        dto.setDescription(proposal.getDescription().getDescription());
        dto.setCreationDate(proposal.getCreationDate().toString());
        dto.setStatus(proposal.getStatus().toString());
        dto.setCreatorId(proposal.getCreator().identity().toString());
        
        // Add video information if available
        if (proposal.hasVideo()) {
            dto.setVideoPath(proposal.getVideoPath());
            dto.setVideoDescription(proposal.getVideoDescription());
        }
        
        return dto;
    }
}

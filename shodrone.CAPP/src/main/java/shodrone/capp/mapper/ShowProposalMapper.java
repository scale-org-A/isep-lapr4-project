package shodrone.capp.mapper;

import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.FigureSP;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.capp.domain.ShowProposalDTO;
import shodrone.capp.domain.ShowProposalDTO.DroneModelInfoDTO;
import shodrone.capp.domain.ShowProposalDTO.FigureInfoDTO;
import shodrone.capp.domain.ShowProposalDTO.InsuranceInfoDTO;
import shodrone.capp.domain.ShowProposalDTO.TemplateInfoDTO;
import shodrone.capp.domain.ShowProposalDTO.ShowRequestInfoDTO;
import shodrone.capp.services.VideoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Enhanced Mapper class for converting ShowProposal domain objects to comprehensive ShowProposalDTO objects.
 * Implements US373 - Get Show Info functionality with complete show details and video streaming.
 * <p>
 * This class provides methods to convert individual ShowProposal objects or lists of
 * ShowProposal objects to their corresponding DTO representations, including all
 * technical specifications, figures, drone models, and video streaming URLs.
 * </p>
 */
@Component
public class ShowProposalMapper {
    
    @Autowired
    private VideoService videoService;
    
    /**
     * Converts a list of ShowProposal domain objects to a list of ShowProposalDTO objects.
     * <p>
     * This method iterates through the provided list of ShowProposal objects and converts
     * each one to a comprehensive ShowProposalDTO using the toDto method.
     * </p>
     *
     * @param proposals The list of ShowProposal domain objects to convert
     * @return A list of ShowProposalDTO objects with complete information
     */
    public List<ShowProposalDTO> listTolistDTO(List<ShowProposal> proposals) {
        List<ShowProposalDTO> dtos = new ArrayList<>();
        for (ShowProposal proposal : proposals){
            dtos.add(toDto(proposal));
        }
        return dtos;
    }

    /**
     * Converts a single ShowProposal domain object to a comprehensive ShowProposalDTO object.
     * Implements US373 requirements by including all show details: basic information,
     * technical specifications, figures, drone models, insurance, template information, and video streaming.
     * <p>
     * This method maps all the relevant properties from the domain object to the DTO,
     * including:
     * <ul>
     *   <li>Basic properties like ID (using sp.getId().toString() format), request ID, template ID, etc.</li>
     *   <li>Technical specifications: drone models with quantities and specifications</li>
     *   <li>Content details: figures with positions, names, descriptions, and durations</li>
     *   <li>Insurance information</li>
     *   <li>Template details</li>
     *   <li>Show request information (location, date, duration)</li>
     *   <li>Video streaming URLs for frontend playback</li>
     * </ul>
     * If the input proposal is null, the method returns null.
     * </p>
     *
     * @param proposal The ShowProposal domain object to convert
     * @return A comprehensive ShowProposalDTO object containing all mapped data, or null if the input is null
     */
    public ShowProposalDTO toDto(ShowProposal proposal) {
        if (proposal == null) {
            return null;
        }

        ShowProposalDTO dto = new ShowProposalDTO();
        
        // Map basic properties - ID format: sp.getId().toString()
        dto.setId(proposal.getId().toString());
        dto.setRequestId(proposal.getShowRequest().identity().toString());
        dto.setTemplateId(proposal.getTemplate().identity().toString());
        dto.setDescription(proposal.getDescription().getDescription());
        dto.setCreationDate(proposal.getCreationDate().toString());
        dto.setStatus(proposal.getStatus().toString());
        dto.setCreatorId(proposal.getCreator().identity().toString());
        
        // Map video properties with streaming URLs
        if (proposal.hasVideo()) {
            // Convert file path to streaming URL
            String streamingUrl = videoService.getVideoStreamingUrl(proposal.getVideoPath());
            dto.setVideoPath(streamingUrl != null ? streamingUrl : proposal.getVideoPath());
            dto.setVideoDescription(proposal.getVideoDescription());
        }
        
        // Map drone models with comprehensive information
        List<DroneModelInfoDTO> droneModelInfos = new ArrayList<>();
        int totalDrones = 0;
        
        if (proposal.getDroneModels() != null && proposal.getDroneModels().getDroneModels() != null) {
            for (Map.Entry<DroneModel, Integer> entry : proposal.getDroneModels().getDroneModels().entrySet()) {
                DroneModel droneModel = entry.getKey();
                Integer quantity = entry.getValue();
                
                DroneModelInfoDTO droneModelInfo = new DroneModelInfoDTO(
                    droneModel.identity().toString(),
                    droneModel.getDroneModelName().toString(),
                    quantity,
                    buildDroneSpecifications(droneModel)
                );
                
                droneModelInfos.add(droneModelInfo);
                totalDrones += quantity;
            }
        }
        
        dto.setDroneModels(droneModelInfos);
        dto.setTotalDrones(totalDrones);
        
        // Map figures with comprehensive information
        List<FigureInfoDTO> figureInfos = new ArrayList<>();
        if (proposal.figureSequence() != null) {
            int position = 1;
            for (FigureSP figureSP : proposal.figureSequence()) {
                if (figureSP.getFigure() != null) {
                    FigureInfoDTO figureInfo = new FigureInfoDTO(
                        figureSP.getFigure().identity().toString(),
                        figureSP.getFigure().getFigureCode().toString(),
                        figureSP.getFigure().getCategory().name().toString(), // Use category name as figure name
                        figureSP.getFigure().getDescription().getDescription(),
                        0, // Duration not available in Figure domain, default to 0
                        position++
                    );
                    figureInfos.add(figureInfo);
                }
            }
        }
        dto.setFigures(figureInfos);
        
        // Map insurance information
        if (proposal.getInsurance() != null) {
            InsuranceInfoDTO insuranceInfo = new InsuranceInfoDTO(
                proposal.getInsurance().getInsuranceAmount(),
                "EUR" // Default currency, can be enhanced later
            );
            dto.setInsurance(insuranceInfo);
        }
        
        // Map template information
        if (proposal.getTemplate() != null) {
            TemplateInfoDTO templateInfo = new TemplateInfoDTO(
                proposal.getTemplate().identity().toString(),
                proposal.getTemplate().getName().toString(),
                proposal.getTemplate().getContent().toString()
            );
            dto.setTemplate(templateInfo);
        }
        
        // Map show request information
        if (proposal.getShowRequest() != null) {
            ShowRequestInfoDTO showRequestInfo = new ShowRequestInfoDTO(
                proposal.getShowRequest().identity().toString(),
                proposal.getShowRequest().getDate().toString(),
                proposal.getShowRequest().getPlace().toString(),
                proposal.getShowRequest().getDuration().toString(),
                proposal.getShowRequest().getCustomer().getCustomerName().toString()
            );
            dto.setShowRequest(showRequestInfo);
        }
        
        return dto;
    }
    
    /**
     * Builds a comprehensive specifications string for a drone model.
     * This includes technical details that customers need to understand the capabilities.
     * 
     * @param droneModel The drone model to build specifications for
     * @return A formatted string with drone specifications
     */
    private String buildDroneSpecifications(DroneModel droneModel) {
        StringBuilder specs = new StringBuilder();
        
        try {
            // Add programming language information
            if (droneModel.getLanguage() != null) {
                specs.append("Programming Language: ")
                     .append(droneModel.getLanguage().toString())
                     .append("; ");
            }
            
            // Add wind behavior information if available
            if (droneModel.getDroneWindBehaviours() != null && !droneModel.getDroneWindBehaviours().isEmpty()) {
                specs.append("Wind Resistance: Optimized for various conditions (")
                     .append(droneModel.getDroneWindBehaviours().size())
                     .append(" behavior patterns); ");
            }
            
            // Add inventory information
            specs.append("Available in inventory: ").append(droneModel.getAmountInInventory()).append(" units; ");
            
            // Default fallback
            if (specs.length() == 0) {
                specs.append("High-performance drone suitable for aerial shows");
            }
            
        } catch (Exception e) {
            // Fallback to basic information if detailed specs fail
            specs.append("Professional drone model: ").append(droneModel.getDroneModelName());
        }
        
        return specs.toString();
    }
}

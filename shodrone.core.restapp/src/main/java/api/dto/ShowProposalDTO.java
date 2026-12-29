package api.dto;

import shodrone.base.dronemodel.dto.DroneModelDTO;

import java.io.Serializable;
import java.util.Map;

/**
 * Data Transfer Object for show proposals.
 */
public class ShowProposalDTO implements Serializable {
    private String id;
    private String requestId;
    private String templateId;
    private Map<DroneModelDTO,Integer> droneModels;
    private int totalDrones;
    private String description;
    private String creationDate;
    private String status;
    private String creatorId;
    private String videoPath;
    private String videoDescription;
    private double insuranceAmount;

    /**
     * Default constructor.
     */
    public ShowProposalDTO() {
        // Empty constructor required for Jackson
    }

    /**
     * Gets the ID of this proposal.
     *
     * @return The proposal ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of this proposal.
     *
     * @param id The proposal ID to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the ID of the show request for this proposal.
     *
     * @return The show request ID
     */
    public String getRequestId() {
        return requestId;
    }

    /**
     * Sets the ID of the show request for this proposal.
     *
     * @param requestId The show request ID to set
     */
    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setInsuranceAmount(double amount) {
        this.insuranceAmount = amount;
    }

    public double getInsuranceAmount() {
        return insuranceAmount;
    }
    /**
     * Gets the ID of the template used for this proposal.
     *
     * @return The template ID
     */
    public String getTemplateId() {
        return templateId;
    }

    /**
     * Sets the ID of the template used for this proposal.
     *
     * @param templateId The template ID to set
     */
    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    /**
     * Gets the ID of the drone model used for this proposal.
     *
     * @return The drone model ID
     */
    public Map<DroneModelDTO, Integer> getDroneModels() {
        return droneModels;
    }

    /**
     * Sets the ID of the drone model used for this proposal.
     *
     * @param droneModels The drone model ID to set
     */
    public void setDroneModels(Map<DroneModelDTO, Integer> droneModels) {
        this.droneModels = droneModels;
    }

    /**
     * Gets the total number of drones for this proposal.
     *
     * @return The total number of drones
     */
    public int getTotalDrones() {
        return totalDrones;
    }

    /**
     * Sets the total number of drones for this proposal.
     *
     * @param totalDrones The total number of drones to set
     */
    public void setTotalDrones(int totalDrones) {
        this.totalDrones = totalDrones;
    }

    /**
     * Gets the description of this proposal.
     *
     * @return The proposal description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of this proposal.
     *
     * @param description The proposal description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the creation date of this proposal.
     *
     * @return The creation date as a string
     */
    public String getCreationDate() {
        return creationDate;
    }

    /**
     * Sets the creation date of this proposal.
     *
     * @param creationDate The creation date to set
     */
    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Gets the status of this proposal.
     *
     * @return The proposal status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the status of this proposal.
     *
     * @param status The proposal status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets the ID of the creator of this proposal.
     *
     * @return The creator ID
     */
    public String getCreatorId() {
        return creatorId;
    }

    /**
     * Sets the ID of the creator of this proposal.
     *
     * @param creatorId The creator ID to set
     */
    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    /**
     * Gets the path to the video file for this proposal.
     *
     * @return The video path
     */
    public String getVideoPath() {
        return videoPath;
    }

    /**
     * Sets the path to the video file for this proposal.
     *
     * @param videoPath The video path to set
     */
    public void setVideoPath(String videoPath) {
        this.videoPath = videoPath;
    }

    /**
     * Gets the description of the video for this proposal.
     *
     * @return The video description
     */
    public String getVideoDescription() {
        return videoDescription;
    }

    /**
     * Sets the description of the video for this proposal.
     *
     * @param videoDescription The video description to set
     */
    public void setVideoDescription(String videoDescription) {
        this.videoDescription = videoDescription;
    }
}

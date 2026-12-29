package api.dto;

import java.io.Serializable;

/**
 * Data Transfer Object for video upload responses.
 */
public class VideoUploadResponseDTO implements Serializable {
    private String proposalId;
    private String videoPath;
    private String videoDescription;
    private String uploadDate;

    /**
     * Default constructor.
     */
    public VideoUploadResponseDTO() {
        // Empty constructor required for Jackson
    }

    /**
     * Gets the ID of the proposal that the video was added to.
     *
     * @return The proposal ID
     */
    public String getProposalId() {
        return proposalId;
    }

    /**
     * Sets the ID of the proposal that the video was added to.
     *
     * @param proposalId The proposal ID to set
     */
    public void setProposalId(String proposalId) {
        this.proposalId = proposalId;
    }

    /**
     * Gets the path to the uploaded video file.
     *
     * @return The video path
     */
    public String getVideoPath() {
        return videoPath;
    }

    /**
     * Sets the path to the uploaded video file.
     *
     * @param videoPath The video path to set
     */
    public void setVideoPath(String videoPath) {
        this.videoPath = videoPath;
    }

    /**
     * Gets the description of the uploaded video.
     *
     * @return The video description
     */
    public String getVideoDescription() {
        return videoDescription;
    }

    /**
     * Sets the description of the uploaded video.
     *
     * @param videoDescription The video description to set
     */
    public void setVideoDescription(String videoDescription) {
        this.videoDescription = videoDescription;
    }

    /**
     * Gets the date when the video was uploaded.
     *
     * @return The upload date as a string
     */
    public String getUploadDate() {
        return uploadDate;
    }

    /**
     * Sets the date when the video was uploaded.
     *
     * @param uploadDate The upload date to set
     */
    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
    }
}

package aggregate.controllers;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import shodrone.base.showproposal.application.controller.AddVideoToProposalController;
import shodrone.base.showproposal.domain.ShowProposal;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

/**
 * Service for managing video uploads for show proposals in the REST API.
 */
@Service
public class VideoProposalService {
    private final AddVideoToProposalController controller;
    private static final String TEMP_DIR = "temp";

    /**
     * Constructs a new VideoProposalService with the required controller.
     */
    public VideoProposalService() {
        this.controller = new AddVideoToProposalController();
        
        // Create temp directory if it doesn't exist
        try {
            Files.createDirectories(Path.of(TEMP_DIR));
        } catch (IOException e) {
            throw new RuntimeException("Could not create temp directory", e);
        }
    }

    /**
     * Gets all available proposals that are in DRAFT status.
     *
     * @return A list of available proposals
     */
    public List<ShowProposal> getAvailableProposals() {
        return controller.getAvailableProposals();
    }

    /**
     * Uploads a video file to a specific proposal.
     *
     * @param proposalId The ID of the proposal to add the video to
     * @param videoFile The video file to upload
     * @param description A description of the video
     * @return The updated proposal with the video added
     * @throws IllegalArgumentException if the proposal doesn't exist or the video is invalid
     * @throws IOException if there was an error saving the video file
     */
    public ShowProposal uploadVideo(String proposalId, MultipartFile videoFile, String description) 
            throws IllegalArgumentException, IOException {
        // Convert MultipartFile to File
        File tempFile = convertMultipartFileToFile(videoFile);
        
        try {
            // Upload the video
            return controller.uploadVideo(proposalId, tempFile, description);
        } finally {
            // Delete the temporary file
            if (tempFile != null && tempFile.exists()) {
                tempFile.delete();
            }
        }
    }
    
    /**
     * Converts a MultipartFile to a File.
     *
     * @param file The MultipartFile to convert
     * @return The converted File
     * @throws IOException if there was an error converting the file
     */
    private File convertMultipartFileToFile(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null ? 
                originalFilename.substring(originalFilename.lastIndexOf('.')) : ".tmp";
        
        String tempFilename = UUID.randomUUID().toString() + extension;
        Path targetLocation = Path.of(TEMP_DIR, tempFilename);
        
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
        return targetLocation.toFile();
    }
}

package shodrone.base.showproposal.application.services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * Service for handling video file uploads for show proposals.
 * 
 * This service provides functionality for verifying and saving video files
 * that will be attached to show proposals.
 */
public class VideoUploadService {
    
    private static final String UPLOAD_DIR = "uploads/videos";
    private static final long MAX_FILE_SIZE = 100 * 1024 * 1024; // 100MB
    private static final String[] ALLOWED_EXTENSIONS = {".mp4", ".avi", ".mov", ".wmv", ".flv"};
    
    /**
     * Uploads a video file to the server.
     *
     * @param videoFile The video file to upload
     * @return The path where the video file was saved
     * @throws IllegalArgumentException if the file is invalid
     * @throws IOException if there was an error saving the file
     */
    public String uploadVideoFile(File videoFile) throws IOException {
        // Verify the file
        verifyVideoFile(videoFile);
        
        // Save the file
        return saveVideo(videoFile);
    }
    
    /**
     * Verifies that a video file is valid.
     *
     * @param videoFile The video file to verify
     * @throws IllegalArgumentException if the file is invalid
     */
    private void verifyVideoFile(File videoFile) {
        if (videoFile == null) {
            throw new IllegalArgumentException("Video file cannot be null");
        }
        
        if (!videoFile.exists()) {
            throw new IllegalArgumentException("Video file does not exist");
        }
        
        if (videoFile.length() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException("Video file is too large. Maximum size is " + (MAX_FILE_SIZE / (1024 * 1024)) + "MB");
        }
        
        String fileName = videoFile.getName().toLowerCase();
        boolean hasValidExtension = false;
        
        for (String extension : ALLOWED_EXTENSIONS) {
            if (fileName.endsWith(extension)) {
                hasValidExtension = true;
                break;
            }
        }
        
        if (!hasValidExtension) {
            throw new IllegalArgumentException("Invalid video file format. Allowed formats are: " + String.join(", ", ALLOWED_EXTENSIONS));
        }
    }
    
    /**
     * Saves a video file to the server.
     *
     * @param videoFile The video file to save
     * @return The path where the video file was saved
     * @throws IOException if there was an error saving the file
     */
    private String saveVideo(File videoFile) throws IOException {
        // Create the upload directory if it doesn't exist
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Generate a unique filename
        String originalFileName = videoFile.getName();
        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf('.'));
        String newFileName = UUID.randomUUID().toString() + fileExtension;
        
        // Save the file
        Path targetLocation = uploadPath.resolve(newFileName);
        Files.copy(videoFile.toPath(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
        
        // Return the relative path to the saved file
        return UPLOAD_DIR + "/" + newFileName;
    }
}

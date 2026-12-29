package shodrone.capp.services;

import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Service for managing video files and URL construction.
 * Provides utilities for video file management and streaming URLs.
 * Works with VideoUploadService to handle uploaded videos.
 */
@Service
public class VideoService {
    
    // Base directory for video files - matches VideoUploadService.UPLOAD_DIR
    private static final String VIDEO_BASE_PATH = "uploads/videos/";
    
    /**
     * Constructs a streaming URL for a video file.
     * Converts a file path to a streamable URL.
     * 
     * @param videoPath The path to the video file (can be absolute or just filename)
     * @return The streaming URL for the video, or null if invalid
     */
    public String getVideoStreamingUrl(String videoPath) {
        if (videoPath == null || videoPath.trim().isEmpty()) {
            System.out.println("VideoService: Video path is null or empty");
            return null;
        }
        
        try {
            System.out.println("VideoService: Processing video path: " + videoPath);
            
            // Extract filename from path
            String filename = extractFilename(videoPath);
            System.out.println("VideoService: Extracted filename: " + filename);
            
            // Validate filename
            if (!isValidVideoFile(filename)) {
                System.err.println("VideoService: Invalid video file: " + filename);
                return null;
            }
            
            // Check if file exists
            if (!videoFileExists(filename)) {
                System.err.println("VideoService: Video file does not exist: " + filename);
                return null;
            }
            
            // Construct streaming URL
            String streamingUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/api/videos/")
                    .path(filename)
                    .build()
                    .toUriString();
            
            System.out.println("VideoService: Generated streaming URL: " + streamingUrl);
            return streamingUrl;
                    
        } catch (Exception e) {
            System.err.println("VideoService: Error generating streaming URL for " + videoPath + ": " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Extracts the filename from a full path.
     * Handles both Unix and Windows path separators.
     * 
     * @param path The full path or filename
     * @return The filename only
     */
    private String extractFilename(String path) {
        if (path == null) return null;
        
        // Handle different path separators
        String filename = path.trim();
        
        // Remove leading slash if present
        if (filename.startsWith("/")) {
            filename = filename.substring(1);
        }
        
        // Find the last occurrence of path separator
        int lastSlash = Math.max(filename.lastIndexOf('/'), filename.lastIndexOf('\\'));
        if (lastSlash >= 0) {
            filename = filename.substring(lastSlash + 1);
        }
        
        return filename;
    }
    
    /**
     * Validates that a filename is a valid video file.
     * 
     * @param filename The filename to validate
     * @return true if valid video file, false otherwise
     */
    private boolean isValidVideoFile(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            return false;
        }
        
        // Security check: prevent directory traversal
        if (filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
            return false;
        }
        
        // Check for valid video extensions (matches VideoUploadService allowed extensions)
        String lowerFilename = filename.toLowerCase();
        return lowerFilename.endsWith(".mp4") || 
               lowerFilename.endsWith(".avi") || 
               lowerFilename.endsWith(".mov") || 
               lowerFilename.endsWith(".wmv") || 
               lowerFilename.endsWith(".flv");
    }
    
    /**
     * Checks if a video file exists in the video directory.
     * 
     * @param filename The filename to check
     * @return true if file exists, false otherwise
     */
    private boolean videoFileExists(String filename) {
        try {
            Path videoPath = Paths.get(VIDEO_BASE_PATH, filename);
            boolean exists = Files.exists(videoPath) && Files.isReadable(videoPath);
            System.out.println("VideoService: Checking file existence: " + videoPath.toAbsolutePath() + " - exists: " + exists);
            return exists;
        } catch (Exception e) {
            System.err.println("VideoService: Error checking file existence for " + filename + ": " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Gets the physical path to a video file.
     * 
     * @param filename The video filename
     * @return The full path to the video file
     */
    public String getVideoFilePath(String filename) {
        if (!isValidVideoFile(filename)) {
            return null;
        }
        
        return Paths.get(VIDEO_BASE_PATH, filename).toString();
    }
    
    /**
     * Ensures the video directory exists.
     * Creates the directory if it doesn't exist.
     * 
     * @return true if directory exists or was created successfully
     */
    public boolean ensureVideoDirectoryExists() {
        try {
            Path videoDir = Paths.get(VIDEO_BASE_PATH);
            if (!Files.exists(videoDir)) {
                Files.createDirectories(videoDir);
                System.out.println("VideoService: Created video directory: " + videoDir.toAbsolutePath());
            }
            return true;
        } catch (Exception e) {
            System.err.println("VideoService: Error creating video directory: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Gets the base directory for video files.
     * 
     * @return The base directory path
     */
    public String getVideoBasePath() {
        return VIDEO_BASE_PATH;
    }
    
    /**
     * Validates and normalizes a video path from the database.
     * Handles paths like "/uploads/videos/video.mp4" or "uploads/videos/uuid.mp4"
     * 
     * @param databasePath The path as stored in the database
     * @return The normalized filename, or null if invalid
     */
    public String normalizeVideoPath(String databasePath) {
        if (databasePath == null || databasePath.trim().isEmpty()) {
            return null;
        }
        
        // Extract filename from database path
        String filename = extractFilename(databasePath);
        
        // Validate the filename
        if (!isValidVideoFile(filename)) {
            return null;
        }
        
        // Check if file exists
        if (!videoFileExists(filename)) {
            return null;
        }
        
        return filename;
    }
} 
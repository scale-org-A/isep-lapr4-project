package shodrone.capp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import shodrone.capp.services.VideoService;

/**
 * Configuration class for video services initialization.
 * Ensures video directory is created on application startup.
 */
@Component
public class VideoConfiguration implements CommandLineRunner {

    @Autowired
    private VideoService videoService;

    @Override
    public void run(String... args) throws Exception {
        // Ensure video directory exists on startup
        boolean directoryReady = videoService.ensureVideoDirectoryExists();
        
        if (directoryReady) {
            System.out.println("Video service initialized successfully");
            System.out.println("Video directory: " + videoService.getVideoBasePath());
        } else {
            System.err.println("Warning: Failed to initialize video directory");
        }
    }
} 
package shodrone.capp.resources;

import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * REST controller for serving video files.
 * Implements video streaming functionality for show proposal videos.
 * 
 * This controller provides endpoints for streaming video files to the frontend,
 * supporting proper HTTP range requests for video playback.
 * 
 * CORS is handled by Spring Security configuration in SecurityConfig.java
 */
@RestController
@RequestMapping("/api/videos")
public class VideoResource {

    private final ResourceLoader resourceLoader;
    
    // Base directory for video files - matches VideoUploadService.UPLOAD_DIR
    private static final String VIDEO_BASE_PATH = "uploads/videos/";
    private static final long CHUNK_SIZE = 1024 * 1024; // 1MB chunks
    
    public VideoResource(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    /**
     * Serves video files with proper streaming support.
     * Supports HTTP range requests for video playback.
     * 
     * @param filename The name of the video file to serve
     * @param range The HTTP Range header for partial content requests
     * @return ResponseEntity containing the video content with appropriate headers
     */
    @GetMapping("/{filename:.+}")
    public ResponseEntity<Resource> serveVideo(
            @PathVariable String filename,
            @RequestHeader(value = "Range", required = false) String range) {
        
        try {
            System.out.println("VideoResource: Serving video file: " + filename);
            
            // Security check: prevent directory traversal attacks
            if (filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
                System.err.println("VideoResource: Security violation - invalid filename: " + filename);
                return ResponseEntity.badRequest().build();
            }
            
            // Allow common video file extensions
            String lowerFilename = filename.toLowerCase();
            if (!lowerFilename.endsWith(".mp4") && !lowerFilename.endsWith(".avi") && 
                !lowerFilename.endsWith(".mov") && !lowerFilename.endsWith(".wmv") && 
                !lowerFilename.endsWith(".flv")) {
                System.err.println("VideoResource: Invalid file extension for: " + filename);
                return ResponseEntity.badRequest().build();
            }
            
            Path videoPath = Paths.get(VIDEO_BASE_PATH, filename);
            System.out.println("VideoResource: Looking for video at path: " + videoPath.toAbsolutePath());
            
            // Check if file exists
            if (!Files.exists(videoPath)) {
                System.err.println("VideoResource: Video file not found: " + videoPath.toAbsolutePath());
                return ResponseEntity.notFound().build();
            }
            
            Resource video = resourceLoader.getResource("file:" + videoPath.toAbsolutePath().toString());
            
            if (!video.exists() || !video.isReadable()) {
                System.err.println("VideoResource: Video file not readable: " + videoPath.toAbsolutePath());
                return ResponseEntity.notFound().build();
            }
            
            long contentLength = video.contentLength();
            System.out.println("VideoResource: Video file size: " + contentLength + " bytes");
            
            // Handle range requests for video streaming
            if (range != null && range.startsWith("bytes=")) {
                System.out.println("VideoResource: Handling range request: " + range);
                return handleRangeRequest(videoPath, range, contentLength);
            }
            
            // Return full video content
            System.out.println("VideoResource: Serving full video content");
            
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType("video/mp4"))
                    .contentLength(contentLength)
                    .header(HttpHeaders.ACCEPT_RANGES, "bytes")
                    .body(video);
                    
        } catch (IOException e) {
            System.err.println("VideoResource: IOException serving video " + filename + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        } catch (Exception e) {
            System.err.println("VideoResource: Unexpected error serving video " + filename + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Handles HTTP range requests for video streaming using RandomAccessFile.
     * This enables proper video seeking and streaming by reading only the requested byte range.
     * 
     * @param videoPath The path to the video file
     * @param range The range header value
     * @param contentLength Total content length
     * @return ResponseEntity with partial content
     */
    private ResponseEntity<Resource> handleRangeRequest(Path videoPath, String range, long contentLength) {
        try {
            // Parse range header (e.g., "bytes=0-1023" or "bytes=0-")
            String[] ranges = range.substring(6).split("-");
            long start = Long.parseLong(ranges[0]);
            long end;
            
            if (ranges.length > 1 && !ranges[1].isEmpty()) {
                end = Long.parseLong(ranges[1]);
            } else {
                // If no end specified, serve a chunk or rest of file
                end = Math.min(start + CHUNK_SIZE - 1, contentLength - 1);
            }
            
            // Ensure valid range
            if (start >= contentLength || start < 0) {
                System.err.println("VideoResource: Invalid range start: " + start);
                return ResponseEntity.status(HttpStatus.REQUESTED_RANGE_NOT_SATISFIABLE)
                        .header(HttpHeaders.CONTENT_RANGE, "bytes */" + contentLength)
                        .build();
            }
            
            // Adjust end if it exceeds content length
            if (end >= contentLength) {
                end = contentLength - 1;
            }
            
            if (start > end) {
                System.err.println("VideoResource: Invalid range: start > end");
                return ResponseEntity.status(HttpStatus.REQUESTED_RANGE_NOT_SATISFIABLE)
                        .header(HttpHeaders.CONTENT_RANGE, "bytes */" + contentLength)
                        .build();
            }
            
            long rangeLength = end - start + 1;
            System.out.println("VideoResource: Serving range " + start + "-" + end + " (" + rangeLength + " bytes) of " + contentLength + " total");
            
            // Create an InputStreamResource that reads only the requested range
            RandomAccessFile randomAccessFile = new RandomAccessFile(videoPath.toFile(), "r");
            randomAccessFile.seek(start);
            
            InputStream rangeInputStream = new InputStream() {
                private long bytesRead = 0;
                private final long maxBytes = rangeLength;
                
                @Override
                public int read() throws IOException {
                    if (bytesRead >= maxBytes) {
                        return -1;
                    }
                    bytesRead++;
                    return randomAccessFile.read();
                }
                
                @Override
                public int read(byte[] b, int off, int len) throws IOException {
                    if (bytesRead >= maxBytes) {
                        return -1;
                    }
                    
                    long remainingBytes = maxBytes - bytesRead;
                    int bytesToRead = (int) Math.min(len, remainingBytes);
                    
                    int actualRead = randomAccessFile.read(b, off, bytesToRead);
                    if (actualRead > 0) {
                        bytesRead += actualRead;
                    }
                    return actualRead;
                }
                
                @Override
                public void close() throws IOException {
                    randomAccessFile.close();
                }
            };
            
            InputStreamResource resource = new InputStreamResource(rangeInputStream);
            
            return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT)
                    .contentType(MediaType.parseMediaType("video/mp4"))
                    .contentLength(rangeLength)
                    .header(HttpHeaders.ACCEPT_RANGES, "bytes")
                    .header(HttpHeaders.CONTENT_RANGE, "bytes " + start + "-" + end + "/" + contentLength)
                    .body(resource);
                    
        } catch (NumberFormatException e) {
            System.err.println("VideoResource: Invalid range format: " + range);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            System.err.println("VideoResource: Error handling range request: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    /**
     * Gets the base URL for video streaming.
     * This can be used by the frontend to construct video URLs.
     * 
     * @return The base URL for video access
     */
    @GetMapping("/base-url")
    public ResponseEntity<String> getVideoBaseUrl() {
        String baseUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/videos/")
                .build()
                .toUriString();
        return ResponseEntity.ok(baseUrl);
    }
    
    /**
     * Health check endpoint for video service.
     * 
     * @return Success response if video service is available
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Video service is running");
    }
    
    /**
     * Debug endpoint to list available videos.
     * 
     * @return List of available video files
     */
    @GetMapping("/list")
    public ResponseEntity<String> listVideos() {
        try {
            Path videoDir = Paths.get(VIDEO_BASE_PATH);
            if (!Files.exists(videoDir)) {
                return ResponseEntity.ok("Video directory does not exist: " + videoDir.toAbsolutePath());
            }
            
            StringBuilder result = new StringBuilder();
            result.append("Video directory: ").append(videoDir.toAbsolutePath()).append("\n");
            result.append("Available videos:\n");
            
            Files.list(videoDir)
                .filter(path -> {
                    String name = path.getFileName().toString().toLowerCase();
                    return name.endsWith(".mp4") || name.endsWith(".avi") || 
                           name.endsWith(".mov") || name.endsWith(".wmv") || 
                           name.endsWith(".flv");
                })
                .forEach(path -> {
                    try {
                        long size = Files.size(path);
                        result.append("- ").append(path.getFileName())
                              .append(" (").append(size).append(" bytes)\n");
                    } catch (IOException e) {
                        result.append("- ").append(path.getFileName())
                              .append(" (size unknown)\n");
                    }
                });
                
            return ResponseEntity.ok(result.toString());
        } catch (Exception e) {
            return ResponseEntity.ok("Error listing videos: " + e.getMessage());
        }
    }
} 
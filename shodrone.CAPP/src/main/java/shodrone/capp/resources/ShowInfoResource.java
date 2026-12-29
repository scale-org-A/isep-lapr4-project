package shodrone.capp.resources;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import shodrone.capp.domain.ShowProposalDTO;
import shodrone.capp.services.ShowInfoService;

/**
 * REST controller for handling show information requests.
 * Implements US373 - Get Show Info functionality.
 * 
 * This controller provides endpoints for customers to retrieve detailed
 * information about their shows while enforcing proper access control.
 * 
 * ID Format: Always expects ID in sp.getId().toString() format from frontend.
 * Frontend uses this endpoint exclusively (no fallback to old ShowProposal endpoint).
 * 
 * CORS is handled by Spring Security configuration in SecurityConfig.java
 */
@RestController
@RequestMapping("/api/showinfo")
public class ShowInfoResource {

    @Autowired
    private ShowInfoService showInfoService;

    /**
     * Retrieves detailed information about a specific show proposal.
     * 
     * This endpoint allows authenticated customers to get comprehensive
     * details about their scheduled or past shows, including drone models,
     * figures, duration, and other specifications.
     * 
     * @param id The ID of the show proposal to retrieve
     * @return ResponseEntity containing the show details or appropriate error response
     */
    @GetMapping("/{id}")
    public ResponseEntity<ShowProposalDTO> getShowInfo(@PathVariable("id") String id) {
        try {
            // Log the received ID for debugging
            System.out.println("ShowInfoResource: Received ID: " + id);
            
            // Validate input
            if (id == null || id.trim().isEmpty()) {
                System.err.println("ShowInfoResource: Invalid ID - null or empty");
                return ResponseEntity.badRequest().build();
            }

            // Get show information from service - ID should be in sp.getId().toString() format
            Optional<ShowProposalDTO> showInfo = showInfoService.getShowInfo(id.trim());

            if (showInfo.isPresent()) {
                return ResponseEntity.ok(showInfo.get());
            } else {
                // Proposal not found or user doesn't have access
                return ResponseEntity.notFound().build();
            }

        } catch (SecurityException e) {
            // User tried to access a proposal they don't own
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        } catch (IllegalStateException e) {
            // Authentication issues
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (Exception e) {
            // Log the error and return internal server error
            System.err.println("Unexpected error in getShowInfo: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Health check endpoint to verify the service is working.
     * 
     * @return ResponseEntity with OK status if service is operational
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("ShowInfo service is operational");
    }
}

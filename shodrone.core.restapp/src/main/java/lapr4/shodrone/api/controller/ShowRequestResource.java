package lapr4.shodrone.api.controller;

import lapr4.shodrone.aggregate.controllers.ShowRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import shodrone.base.showrequest.domain.ShowRequest;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Collections;
import java.util.Map;

/**
 * REST Controller for show request operations
 */
@RestController
@RequestMapping("/api/show-requests")
@CrossOrigin(origins = "*")
public class ShowRequestResource {

    private final ShowRequestService showRequestService;

    /**
     * Constructor with dependency injection
     */
    public ShowRequestResource() {
        this.showRequestService = new ShowRequestService();
    }

    /**
     * Get all show requests
     * 
     * @return List of show requests
     */
    @GetMapping
    public ResponseEntity<List<ShowRequest>> getAllShowRequests() {
        try {
            List<ShowRequest> showRequests = showRequestService.getAllShowRequests();
            return ResponseEntity.ok(showRequests);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get show request by ID
     * 
     * @param id The ID of the show request
     * @return The show request or 404 if not found
     */
    /**
     * Get show requests by customer VAT
     * 
     * @param customerVAT The VAT of the customer
     * @return List of show requests for the customer
     */
    @GetMapping("/customer/{customerVAT}")
    public ResponseEntity<List<ShowRequest>> getShowRequestsByCustomer(@PathVariable String customerVAT) {
        try {
            List<ShowRequest> showRequests = showRequestService.getShowRequestsByCustomer(customerVAT);
            return ResponseEntity.ok(showRequests);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
        }
    }

    /**
     * Create a new show request
     * 
     * @param requestData Map containing show request data
     * @return The created show request
     */
    @PostMapping
    public ResponseEntity<?> createShowRequest(@RequestBody Map<String, Object> requestData) {
        try {
            String customerVAT = (String) requestData.get("customerVAT");
            String dateStr = (String) requestData.get("date");
            Map<String, String> location = (Map<String, String>) requestData.get("location");
            Boolean hasStage = (Boolean) requestData.get("hasStage");
            String duration = (String) requestData.get("duration");
            String extraIndications = (String) requestData.get("extraIndications");
            String description = (String) requestData.get("description");
            Integer numberOfDrones = (Integer) requestData.get("numberOfDrones");
            
            if (customerVAT == null || dateStr == null || location == null || 
                duration == null || description == null || numberOfDrones == null) {
                return ResponseEntity.badRequest().body("Missing required fields");
            }
            
            // Parse date
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            Date date;
            try {
                date = format.parse(dateStr);
            } catch (ParseException e) {
                return ResponseEntity.badRequest().body("Invalid date format. Use yyyy-MM-dd");
            }
            
            // Create Address string
            String street = location.get("street");
            String city = location.get("city");
            String zipCode = location.get("zipCode");
            String country = location.get("country");
            String state = location.get("state"); // Add state
            
            if (street == null || city == null || zipCode == null || country == null) {
                return ResponseEntity.badRequest().body("Location must include street, city, zipCode, and country");
            }
            
            // Create address string in the format expected by the controller
            String addressStr = street + "," + city + "," + (state != null ? state : "") + "," + zipCode + "," + country;
            
            // Create show request using the aggregate controller
            showRequestService.createShowRequest(
                description,
                numberOfDrones,
                date,
                addressStr,
                hasStage != null && hasStage,
                extraIndications != null ? extraIndications : "",
                duration,
                customerVAT
            );
            
            return ResponseEntity.status(HttpStatus.CREATED).body("Show request created successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating show request: " + e.getMessage());
        }
    }
    


}

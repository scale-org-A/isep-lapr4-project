package lapr4.shodrone.api.controller;

import lapr4.shodrone.aggregate.controllers.CustomerRepresentativeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import shodrone.base.customer.dto.CustomerDTO;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for customer representative operations
 */
@RestController
@RequestMapping("/api/customer-representatives")
@CrossOrigin(origins = "*")
public class CustomerRepresentativeResource {

    private final CustomerRepresentativeService representativeController;

    /**
     * Constructor with dependency injection
     */
    public CustomerRepresentativeResource() {
        this.representativeController = new CustomerRepresentativeService();
    }

    /**
     * Get all customers
     * 
     * @return List of customers
     */
    @GetMapping("/customers")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        try {
            List<CustomerDTO> customers = representativeController.getAllCustomers();
            return ResponseEntity.ok(customers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Add a new customer representative
     * 
     * @param repData Map containing representative data
     * @return The created representative
     */
    @PostMapping
    public ResponseEntity<?> addRepresentative(@RequestBody Map<String, Object> repData) {
        try {
            String name = (String) repData.get("name");
            String phoneNumber = (String) repData.get("phoneNumber");
            String email = (String) repData.get("email");
            String password = (String) repData.get("password");
            String position = (String) repData.get("position");
            String username = (String) repData.get("username");
            Map<String, Object> customerData = (Map<String, Object>) repData.get("customer");
            
            if (name == null || phoneNumber == null || email == null || 
                password == null || position == null || username == null || customerData == null) {
                return ResponseEntity.badRequest().body("Missing required fields");
            }
            
            // Find the customer
            CustomerDTO customer = null;
            List<CustomerDTO> customers = representativeController.getAllCustomers();
            String customerVat = (String) customerData.get("vat");
            
            if (customerVat == null) {
                return ResponseEntity.badRequest().body("Customer VAT is required");
            }
            
            for (CustomerDTO c : customers) {
                if (c.customerVAT().equals(customerVat)) {
                    customer = c;
                    break;
                }
            }
            
            if (customer == null) {
                return ResponseEntity.badRequest().body("Customer not found");
            }
            
            // Add representative
            shodrone.base.customer_representative.domain.CustomerRepresentative representative = representativeController.addRepresentative(
                name, phoneNumber, email, password, position, customer, username
            );
            
            return ResponseEntity.status(HttpStatus.CREATED).body(representative);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error adding customer representative: " + e.getMessage());
        }
    }

    /**
     * Edit a customer representative
     * 
     * @param id The ID of the representative to edit
     * @param repData Map containing updated representative data
     * @return The updated representative
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> editRepresentative(@PathVariable Long id, @RequestBody Map<String, String> repData) {
        try {
            String name = repData.get("name");
            String phoneNumber = repData.get("phoneNumber");
            String email = repData.get("email");
            String position = repData.get("position");
            
            if (name == null || phoneNumber == null || email == null || position == null) {
                return ResponseEntity.badRequest().body("Missing required fields");
            }
            
            // Edit representative
            shodrone.base.customer_representative.domain.CustomerRepresentative representative = representativeController.editCustomerRepresentative(
                id, name, email, phoneNumber, position
            );
            
            return ResponseEntity.ok(representative);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error editing customer representative: " + e.getMessage());
        }
    }

    /**
     * Disable a customer representative
     * 
     * @param id The ID of the representative to disable
     * @return Success or error message
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> disableRepresentative(@PathVariable Long id) {
        try {
            shodrone.base.customer_representative.domain.CustomerRepresentative disabled = representativeController.disableCustomerRepresentative(id);
            boolean success = (disabled != null);
            
            if (success) {
                return ResponseEntity.ok().body("Customer representative disabled successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer representative not found or could not be disabled");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error disabling customer representative: " + e.getMessage());
        }
    }
}

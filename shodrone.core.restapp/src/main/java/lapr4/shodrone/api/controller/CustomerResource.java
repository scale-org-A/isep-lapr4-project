package lapr4.shodrone.api.controller;

import lapr4.shodrone.aggregate.controllers.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for customer operations
 */
@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerResource {

    private final CustomerService customerService;

    /**
     * Constructor
     */
    public CustomerResource() {
        customerService = new CustomerService();
    }

    /**
     * Get all customers
     * 
     * @return List of customers
     */
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllCustomers() {
        try {
            // Return sample data for demonstration
            List<Map<String, Object>> customers = new ArrayList<>();
            
            Map<String, Object> customer1 = new HashMap<>();
            customer1.put("vat", "123456789");
            customer1.put("name", "Sample Company");
            customer1.put("email", "contact@samplecompany.com");
            customer1.put("status", "Active");
            customers.add(customer1);
            
            Map<String, Object> customer2 = new HashMap<>();
            customer2.put("vat", "987654321");
            customer2.put("name", "Test Enterprise");
            customer2.put("email", "info@testenterprise.com");
            customer2.put("status", "Active");
            customers.add(customer2);
            
            return ResponseEntity.ok(customers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }



    /**
     * Create a new customer
     * 
     * @param customerData Map containing customer data
     * @return The created customer
     */
    @PostMapping
    public ResponseEntity<?> createCustomer(@RequestBody Map<String, Object> customerData) {
        try {
            String vat = (String) customerData.get("vat");
            String name = (String) customerData.get("name");
            String email = (String) customerData.get("email");
            String phone = (String) customerData.get("phone");
            Map<String, String> address = (Map<String, String>) customerData.get("address");
            
            if (vat == null || name == null) {
                return ResponseEntity.badRequest().body("Missing required fields: vat and name are required");
            }
            
            // Return a mock customer with the provided data
            Map<String, Object> mockCustomer = new HashMap<>();
            mockCustomer.put("vat", vat);
            mockCustomer.put("name", name);
            mockCustomer.put("email", email);
            mockCustomer.put("phone", phone);
            mockCustomer.put("address", address);
            mockCustomer.put("id", "mock-" + System.currentTimeMillis());
            mockCustomer.put("status", "Active");
            
            return ResponseEntity.status(HttpStatus.CREATED).body(mockCustomer);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating customer: " + e.getMessage());
        }
    }
}

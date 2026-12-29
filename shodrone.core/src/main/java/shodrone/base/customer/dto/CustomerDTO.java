package shodrone.base.customer.dto;

import java.util.List;

/**
 * Data Transfer Object (DTO) for Customer entities.
 * 
 * This record encapsulates customer data for transfer between layers of the application,
 * particularly when communicating between the domain layer and the presentation layer.
 * It contains only the essential information needed for display and selection purposes,
 * omitting sensitive or implementation-specific details.
 * 
 * Being a Java record, this class automatically provides immutability, equals(), hashCode(),
 * and constructor methods based on the declared components.
 * 
 * @param customerID Unique identifier for the customer
 * @param customerName Name of the customer
 * @param customerVAT VAT number of the customer
 * @param customerAddress Physical address of the customer
 * @param customerType Type of the customer (e.g., CREATED, REGULAR, VIP)
 * @param representativesList List of names of customer representatives associated with this customer
 * 
 * @author SHODrone Team
 */
public record CustomerDTO(
     Long customerID,
     String customerName,
     String customerVAT,
     String customerAddress,
     String customerType,
     List<String> representativesList)
{
    @Override
    public String toString() {
        return "Customer Details:\n" +
                "- ID: " + customerID + "\n" +
                "- Name: " + customerName + "\n" +
                "- VAT Number: " + customerVAT + "\n" +
                "- Address: " + customerAddress + "\n" +
                "- Type: " + customerType + "\n" +
                "- Representatives: " + representativesList;
    }

    @Override
    public String customerVAT() {
        return customerVAT;
    }
}
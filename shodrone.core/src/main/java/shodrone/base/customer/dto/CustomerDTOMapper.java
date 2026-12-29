package shodrone.base.customer.dto;

import shodrone.base.customer.domain.Customer;
import shodrone.base.customer_representative.domain.CustomerRepresentative;

import java.util.ArrayList;
import java.util.List;

/**
 * Mapper to convert between Customer domain objects and DTOs
 */
public class CustomerDTOMapper {

    /**
     * Convert a Customer domain object to DTO
     * @param customer The customer domain object
     * @return CustomerDTO representation
     */
    public CustomerDTO toDTO(Customer customer) {
        Long id=customer.getId();
        String name=customer.getCustomerName().toString();
        String vat=customer.getCustomerVAT().toString();
        String address=customer.getCustomerAddress().toString();
        String type=customer.getCustomerType().toString();
        
        List<String> representativesStringList = new ArrayList<>();

        for (CustomerRepresentative rep : customer.getRepresentatives()) {
            representativesStringList.add(rep.getRepName().toString());
        }

        return new CustomerDTO(id, name, vat, address, type, representativesStringList);
    }
    
    /**
     * Convert a list of Customer domain objects to DTOs
     *
     * @param customers List of customer domain objects
     * @return List of CustomerDTO objects
     */
    public List<CustomerDTO> toDTOList(List<Customer> customers) {
        List<CustomerDTO> dtoList = new ArrayList<>();
        if (customers != null) {
            for (Customer customer : customers) {
                dtoList.add(toDTO(customer));
            }
        }
        return dtoList;
    }
}

package shodrone.base.customer_representative.dto;

import shodrone.base.customer_representative.domain.CustomerRepresentative;

import java.util.ArrayList;
import java.util.List;

/**
 * Mapper to convert between CustomerRepresentative domain objects and DTOs
 */
public class CustomerRepresentativeDTOMapper {

    /**
     * Convert a CustomerRepresentative domain object to DTO
     * @param representative The customer representative domain object
     * @return CustomerRepresentativeDTO representation
     */
    public CustomerRepresentativeDTO toDTO(CustomerRepresentative representative) {
        Long id = representative.getRepID();
        String name = representative.getRepName().toString();
        String email = representative.getRepEmail().toString();
        String phoneNumber = representative.getRepPhoneNumber().toString();
        String position = representative.getRepPosition().toString();
        String customerName = representative.getCustomer() != null ? 
                             representative.getCustomer().getCustomerName().toString() : null;

        return new CustomerRepresentativeDTO(
            id, 
            name, 
            email, 
            phoneNumber, 
            position, 
            representative.getRepStatus(),
            customerName
        );
    }

    /**
     * Convert a list of CustomerRepresentative domain objects to DTOs
     *
     * @param representatives List of customer representative domain objects
     * @return List of CustomerRepresentativeDTO objects
     */
    public List<CustomerRepresentativeDTO> toDTOList(Iterable<CustomerRepresentative> representatives) {
        List<CustomerRepresentativeDTO> dtoList = new ArrayList<>();
        if (representatives != null) {
            for (CustomerRepresentative representative : representatives) {
                dtoList.add(toDTO(representative));
            }
        }
        return dtoList;
    }
}

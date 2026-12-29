package shodrone.base.customer.application;

import shodrone.base.customer.dto.CustomerDTO;
import shodrone.base.customer.dto.CustomerDTOMapper;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;

import java.util.List;

public class ListCustomersController {

    private final CustomerRepository customerRepo;
    private final CustomerDTOMapper mapper = new CustomerDTOMapper();

    public ListCustomersController(){
        this.customerRepo = PersistenceContext.repositories().customers();
    }

    public List<CustomerDTO> allCustomers(){
        return mapper.toDTOList(customerRepo.findAllCustomers());
    }

}

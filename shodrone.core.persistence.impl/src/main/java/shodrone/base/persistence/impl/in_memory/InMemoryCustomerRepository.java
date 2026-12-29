package shodrone.base.persistence.impl.in_memory;

import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerVAT;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.domain.ShowRequestId;

import java.util.List;
import java.util.Optional;

public class InMemoryCustomerRepository  implements CustomerRepository {

    private List<Customer> customers;


    @Override
    public Optional<Customer> findCustomerByVAT(CustomerVAT customerVAT) {
        return null;
    }

    @Override
    public List<Customer> customerListOfManager(EmailAddress CustomerManager) {
        return List.of();
    }

    @Override
    public Customer save(Customer entity) {
        return null;
    }

    @Override
    public Customer findCustomerById(Long customerId) {
        return null;
    }

    @Override
    public List<Customer> findAllCustomers(){
        return null;
    }
}

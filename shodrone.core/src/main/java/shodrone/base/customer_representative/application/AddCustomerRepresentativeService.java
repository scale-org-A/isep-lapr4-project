package shodrone.base.customer_representative.application;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.time.util.CurrentTimeCalendars;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.dto.CustomerDTO;
import shodrone.base.customer.dto.CustomerDTOMapper;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.customer_representative.domain.*;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AddCustomerRepresentativeService {

    private final CustomerRepository customerRepository;
    private final CustomerRepresentativeRepository customerRepresentativeRepository;
    private final CustomerDTOMapper mapper;
    private final UserManagementService userService;


    public AddCustomerRepresentativeService() {
        this.customerRepository=PersistenceContext.repositories().customers();
        this.customerRepresentativeRepository=PersistenceContext.repositories().customerRepresentatives();
        this.mapper=new CustomerDTOMapper();
        this.userService= AuthzRegistry.userService();
    }

    /**
     * Lists all customers in the system
     * @return List of all customers
     */
    public List<CustomerDTO> listCustomers() {
        List<Customer> customers = customerRepository.findAllCustomers();
        return mapper.toDTOList(customers);
    }

    /**
     * Add a customer representative to the system
     *
     * @param repName The name of the representative
     * @param repPhoneNumber The phone number of the representative
     * @param repEmail The email of the representative
     * @param repPassword The password for the representative
     * @param repPosition The position of the representative
     * @param customerDTO The customer this representative belongs to
     * @return The newly created representative
     */
    public CustomerRepresentative addCustomerRepresentative(String repName, String repPhoneNumber, String repEmail,
                                                            String repPassword, String repPosition, CustomerDTO customerDTO, String username) {
        CustomerRepresentative representative=registerCustomerRepresentative(repName, repPhoneNumber, repEmail, repPassword, repPosition);
        CustomerRepresentative savedRep=customerRepresentativeRepository.save(representative);

        Customer customer=customerRepository.findCustomerById(customerDTO.customerID());
        customer.addCustomerRepresentative(savedRep);
        customerRepository.save(customer);

        registerSystemUser(savedRep, username);

        return savedRep;
    }

    /**
     * Register a new customer representative
     */
    private CustomerRepresentative registerCustomerRepresentative(String name, String phoneNumber,
                                                                  String email, String password, String position) {
        RepresentativeName repName=new RepresentativeName(name);
        RepresentativeEmail repEmail=new RepresentativeEmail(email);
        RepresentativePhoneNumber repPhoneNumber=new RepresentativePhoneNumber(phoneNumber);
        RepresentativePosition repPosition=new RepresentativePosition(position);
        RepresentativePassword repPassword=new RepresentativePassword(password);

        return new CustomerRepresentative(repName, repEmail, repPhoneNumber, repPosition, repPassword);
    }

    /**
     * Register the representative as a system user
     */
    private void registerSystemUser(CustomerRepresentative representative, String username) {
        Set<Role> rolesSet=new HashSet();
        rolesSet.add(Roles.CUSTOMER_REPRESENTATIVE);

        userService.registerNewUser(username,representative.getRepPassword().toString(), representative.getRepName().toString(), representative.getRepName().toString(), representative.getRepEmail().toString(), rolesSet, CurrentTimeCalendars.now());
    }

    /**
     * Add a customer representative directly to a customer without using DTOs
     *
     * @param repName The name of the representative
     * @param repPhoneNumber The phone number of the representative
     * @param repEmail The email of the representative
     * @param repPassword The password for the representative
     * @param repPosition The position of the representative
     * @param customer The customer entity this representative belongs to
     * @param username The username for the representative's system account
     * @return The newly created representative
     */
    public CustomerRepresentative addCustomerRepresentativeToCustomer(String repName, String repPhoneNumber, 
                                                       String repEmail, String repPassword, 
                                                       String repPosition, Customer customer, 
                                                       String username) {
        CustomerRepresentative representative = registerCustomerRepresentative(repName, repPhoneNumber, repEmail, repPassword, repPosition);
        CustomerRepresentative savedRep = customerRepresentativeRepository.save(representative);

        // Associate representative with customer
        customer.addCustomerRepresentative(savedRep);
        customerRepository.save(customer);

        // Register as system user
        registerSystemUser(savedRep, username);

        return savedRep;
    }
}
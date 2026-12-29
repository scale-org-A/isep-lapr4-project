package shodrone.base.customer.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.general.domain.model.EmailAddress;
import shodrone.base.utils.Address;

/**
 * Builder for Customer entities.
 */
public class CustomerBuilder implements DomainFactory<Customer> {
    private CustomerName name;
    private CustomerVAT vat;
    private Address address;
    private CustomerType type;
    private EmailAddress email;

    public CustomerBuilder() {
        // Empty constructor
    }

    public CustomerBuilder withName(String name) {
        this.name = new CustomerName(name);
        return this;
    }

    public CustomerBuilder withVAT(String vatNumber) {
        this.vat = new CustomerVAT(vatNumber);
        return this;
    }
    
    public CustomerBuilder withAddress(String street, String city, String state, String postalCode, String country) {
        this.address = new Address(street, city, state, postalCode, country);
        return this;
    }
    
    public CustomerBuilder withType(CustomerType type) {
        this.type = type;
        return this;
    }
    
    public CustomerBuilder withEmail(EmailAddress email) {
        this.email = email;
        return this;
    }

    @Override
    public Customer build() {
        // Create basic customer with required information
        final Customer customer = new Customer(this.name, this.vat, this.address, this.type, this.email);
        
        return customer;
    }
}

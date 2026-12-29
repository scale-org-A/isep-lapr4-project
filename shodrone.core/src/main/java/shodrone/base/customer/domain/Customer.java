package shodrone.base.customer.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;
import shodrone.base.utils.Address;

import shodrone.base.customer_representative.domain.CustomerRepresentative;

import java.util.ArrayList;
import java.util.List;

/**
 * Customer entity class which represents a client in the SHODrone system.
 * 
 * This class implements the AggregateRoot pattern for the Customer aggregate.
 * It contains essential customer information such as name, VAT number, address,
 * customer type, email, and associated representatives. The Customer entity is
 * the core domain object used throughout the customer management subsystem.
 * 
 * Customer information is persisted in the database and can be associated with
 * multiple CustomerRepresentative entities that represent the company's contacts.
 * 
 * @author SHODrone Team
 */
@Getter
@Entity
public class Customer implements AggregateRoot<Customer> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Getter
    @Embedded
    private CustomerName customerName;

    @Getter
    @Embedded
    @Column(unique = true)
    private CustomerVAT customerVAT;

    @Getter
    @Embedded
    private Address customerAddress;

    @Getter
    @Enumerated(EnumType.STRING)
    private CustomerType customerType;

    @Getter
    @Column(nullable = true)
    private EmailAddress email;

    @Getter
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private List<CustomerRepresentative> representatives;

    /**
     * Constructor for creating a customer with all required information
     * 
     * @param name The customer's name
     * @param vat The customer's VAT number
     * @param address The customer's address
     * @param type The customer's type (e.g., CREATED, REGULAR, VIP)
     */
    public Customer(CustomerName name, CustomerVAT vat, Address address, CustomerType type) {
        this.customerName = name;
        this.customerVAT = vat;
        this.customerAddress = address;
        this.customerType = type;
        this.representatives = new ArrayList<>();
    }
    /**
     * Constructor for creating a customer with all required information
     *
     * @param name The customer's name
     * @param vat The customer's VAT number
     * @param address The customer's address
     * @param type The customer's type (e.g., CREATED, REGULAR, VIP)
     */
    public Customer(CustomerName name, CustomerVAT vat, Address address, CustomerType type, EmailAddress email) {
        this.customerName = name;
        this.customerVAT = vat;
        this.customerAddress = address;
        this.customerType = type;
        this.representatives = new ArrayList<>();
        this.email = email;
    }

    public Customer() {

    }


    /**
     * Factory method: cria e associa um representante a este Customer.
     */

    
    /**
     * Set email for this customer
     * 
     * @param email The email address to set
     */
    private void setEmail(EmailAddress email) {
        this.email = email;
    }

    /**
     * Change the Email Address for the customer, first verify the business validations
     *
     * @param email The email address to set
     */
    public void changeEmail(EmailAddress email){
        if (email!=null && email.matches("[0-9a-zA-Z]+@[0-9a-zA-Z]+.[a-zA-Z]{2,3}")){
            setEmail(email);
        }
    }

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof Customer)) {
            return false;
        }
        
        final Customer that = (Customer) other;
        if (this.id != null && that.id != null) {
            return this.id.equals(that.id);
        }
        
        return this.customerVAT.equals(that.customerVAT);
    }

    @Override
    public Customer identity() {
        return this;
    }


    public void addCustomerRepresentative(CustomerRepresentative savedRep) {
        representatives.add(savedRep);
    }
}

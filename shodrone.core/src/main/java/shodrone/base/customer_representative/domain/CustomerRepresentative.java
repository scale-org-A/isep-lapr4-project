package shodrone.base.customer_representative.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import shodrone.base.customer.domain.Customer;


@Getter
@Setter
@Entity
public class CustomerRepresentative implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long repID;

    @Embedded
    @Column(nullable = false)
    private RepresentativeName repName;

    @Embedded
    @Column(nullable = false)
    private RepresentativeEmail repEmail;

    @Embedded
    @Column(nullable = false)
    private RepresentativePassword repPassword;

    @Embedded
    @Column(nullable = false)
    private RepresentativePosition repPosition;

    @Embedded
    @Column(nullable = false)
    private RepresentativePhoneNumber repPhoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RepresentativeStatus repStatus;

    @Getter
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    protected CustomerRepresentative(){}

    public CustomerRepresentative(RepresentativeName name, RepresentativeEmail email, RepresentativePhoneNumber phoneNumber, RepresentativePosition position, RepresentativePassword password){
        Preconditions.noneNull(name,email,phoneNumber,password,position);
        this.repName=name;
        this.repEmail=email;
        this.repPhoneNumber=phoneNumber;
        this.repPassword=password;
        this.repPosition=position;
        this.repStatus=RepresentativeStatus.ACTIVE;
    }

    public void editEmail(final String rawEmail) {
        this.repEmail = new RepresentativeEmail(rawEmail);
    }

    public void editPhoneNumber(final String rawPhoneNumber) {
        this.repPhoneNumber = new RepresentativePhoneNumber(rawPhoneNumber);
    }

    public boolean isActive() {
        return this.repStatus == RepresentativeStatus.ACTIVE;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other){
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        CustomerRepresentative customerRepresentative = (CustomerRepresentative) other;
        return repID != null && repID.equals(customerRepresentative.repID);
    }

    @Override
    public int compareTo(Long other) {
        return AggregateRoot.super.compareTo(other);
    }


    @Override
    public Long identity() {
        return this.repID;
    }

    @Override
    public boolean hasIdentity(Long id) {
        return AggregateRoot.super.hasIdentity(repID);
    }


    public void disable() {
        setRepStatus(RepresentativeStatus.DISABLED);
    }
}
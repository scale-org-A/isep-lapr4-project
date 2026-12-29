package shodrone.base.customer_representative.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;


@Getter
@Embeddable
public class RepresentativePhoneNumber implements ValueObject{
    private final String repPhoneNumber;

    protected RepresentativePhoneNumber(){ this.repPhoneNumber=null;}

    public RepresentativePhoneNumber(String phoneNumber){
        Preconditions.nonEmpty(phoneNumber,"The phoneNumber cannot be empty.");
        Preconditions.ensure(phoneNumber.matches("\\+?[0-9]+"), "The phoneNumber must be numeric (optionally starting with '+')");
        this.repPhoneNumber=phoneNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (RepresentativePhoneNumber) obj;
        return this.repPhoneNumber.equals(o.repPhoneNumber);
    }

    @Override
    public String toString() {
        return repPhoneNumber;
    }
}

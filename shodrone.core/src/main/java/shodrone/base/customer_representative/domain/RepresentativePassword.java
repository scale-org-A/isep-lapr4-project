package shodrone.base.customer_representative.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;


@Getter
@Embeddable
public class RepresentativePassword implements ValueObject{
    private final String repPassword;

    protected RepresentativePassword(){ this.repPassword=null;}

    public RepresentativePassword(String password){
        Preconditions.nonEmpty(password,"The password cannot be empty.");
        Preconditions.ensure(password.length() <= 50, "The password must have at maximum 50 characters.");
        this.repPassword=password;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (RepresentativePassword) obj;
        return this.repPassword.equals(o.repPassword);
    }

    @Override
    public String toString() {
        return repPassword;
    }
}

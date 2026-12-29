package shodrone.base.customer_representative.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;



@Getter
@Embeddable
public class RepresentativeEmail implements ValueObject{
    private final String repEmail;

    protected RepresentativeEmail(){ this.repEmail=null;}

    public RepresentativeEmail(String email){
        Preconditions.nonEmpty(email,"The email cannot be empty.");
        Preconditions.ensure(email.matches("^[\\w.-]+@[\\w.-]+\\.[a-z]{2,}$"), 
            "The email needs to respect the format: user.user@domain.com");
        this.repEmail=email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (RepresentativeEmail) obj;
        return this.repEmail.equals(o.repEmail);
    }

    @Override
    public String toString() {
        return repEmail;
    }
}

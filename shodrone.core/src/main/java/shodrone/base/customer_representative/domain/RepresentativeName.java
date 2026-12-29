package shodrone.base.customer_representative.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;


@Getter
@Embeddable
public class RepresentativeName implements ValueObject{
    private final String repName;

    protected RepresentativeName(){ this.repName=null;}

    public RepresentativeName(String name){
        Preconditions.nonEmpty(name,"The name cannot be empty.");
        Preconditions.ensure(name.matches("^[A-Za-z0-9 _-]{1,50}$"), "The name must have at maximum 50 characters.");
        this.repName=name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (RepresentativeName) obj;
        return this.repName.equals(o.repName);
    }

    @Override
    public String toString() {
        return repName;
    }
}

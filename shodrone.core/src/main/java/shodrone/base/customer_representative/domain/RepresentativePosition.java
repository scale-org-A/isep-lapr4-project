package shodrone.base.customer_representative.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;


@Getter
@Embeddable
public class RepresentativePosition implements ValueObject{
    private final String repPosition;

    protected RepresentativePosition(){ this.repPosition=null;}

    public RepresentativePosition(String position){
        Preconditions.nonEmpty(position,"The position cannot be empty.");
        Preconditions.ensure(position.matches("^[A-Za-z0-9 _-]{1,50}$"), "The position must have at maximum 50 characters.");
        this.repPosition=position;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (RepresentativePosition) obj;
        return this.repPosition.equals(o.repPosition);
    }

    @Override
    public String toString() {
        return repPosition;
    }
}

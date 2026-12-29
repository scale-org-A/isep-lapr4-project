package shodrone.base.drone.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;


@Getter
@Embeddable
public class DisableReason implements ValueObject{
    private final String disableReason;

    protected DisableReason(){
        this.disableReason=null;
    }

    public DisableReason(String disableReason) {
        Preconditions.nonEmpty(disableReason, "The disable reason cannot be empty.");
        Preconditions.ensure(disableReason.matches("[a-zA-Z \t]{1,100}"), "The disable reason must have at maximum 100 characters.");
        this.disableReason = disableReason;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (DisableReason) obj;
        return this.disableReason.equals(o.disableReason);
    }

    @Override
    public int hashCode() {
        return disableReason.hashCode();
    }

    @Override
    public String toString() {
        return disableReason;
    }
}

package shodrone.base.dronemodel.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
@Getter
public class DroneModelName implements ValueObject{

    @Column(nullable = false, unique = true)
    private final String droneModelName;

    protected DroneModelName(){
        this.droneModelName=null;
    }

    public DroneModelName(String droneModelName) {
        Preconditions.nonEmpty(droneModelName, "The name of the drone model cannot be empty.");
        Preconditions.nonNull(droneModelName, "The name of the drone model cannot be null.");
        Preconditions.ensure(droneModelName.matches("^[A-Za-z0-9 _-]{1,40}$"), "The name of the drone model must have at maximum 40 characters.");
        this.droneModelName = droneModelName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (DroneModelName) obj;
        return this.droneModelName.equals(o.droneModelName);
    }

    @Override
    public int hashCode() {
        return droneModelName.hashCode();
    }

    @Override
    public String toString() {
        return droneModelName;
    }
}

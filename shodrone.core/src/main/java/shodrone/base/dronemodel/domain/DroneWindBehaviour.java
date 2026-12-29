package shodrone.base.dronemodel.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;


@Getter
@Embeddable
public class DroneWindBehaviour implements ValueObject{

    private final double maxSpeed;
    private final double minSpeed;
    private final double drift;
    private final boolean safeToFly;

    protected DroneWindBehaviour(){
        this.maxSpeed=0;
        this.minSpeed=0;
        this.drift=0;
        this.safeToFly=false;
    }

    public DroneWindBehaviour(double maxSpeed, double minSpeed, double drift, boolean safeToFly){
        Preconditions.nonNull(maxSpeed, "Maximum wind speed must be specified");
        Preconditions.nonNull(minSpeed, "Minimum wind speed must be specified");
        Preconditions.nonNull(drift, "Drift tolerance must be specified");
        Preconditions.nonNull(safeToFly, "Should know if it's safe to fly given the conditions");

        Preconditions.ensure(maxSpeed >= minSpeed, "Maximum speed must be greater than or equal to minimum speed");
        Preconditions.ensure(drift > 0.0, "Drift must be positive");

        this.maxSpeed=maxSpeed;
        this.minSpeed=minSpeed;
        this.drift=drift;
        this.safeToFly=safeToFly;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (DroneWindBehaviour) obj;
        return this.maxSpeed==o.maxSpeed && this.minSpeed==o.minSpeed && this.drift==o.drift && this.safeToFly==o.safeToFly;
    }

    @Override
    public String toString() {
        return "Max Speed:" + this.maxSpeed + "\nMin Speed:" + this.minSpeed + "\nDrift:"+this.drift+ "\nSafe to fly?" +this.safeToFly;
    }
}

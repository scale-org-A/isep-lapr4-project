package shodrone.base.dronemaintenance.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class DroneMaintenanceDescription implements ValueObject {
    private final String droneMaintenanceDescription;

    protected DroneMaintenanceDescription() {
        this.droneMaintenanceDescription = null;
    }

    public DroneMaintenanceDescription(final String description) {
        Preconditions.nonEmpty(description, "Maintenance description must not be empty.");
        Preconditions.ensure(description.length() <= 100,
            "Maintenance description must be at most 100 characters long.");

        this.droneMaintenanceDescription = description;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final DroneMaintenanceDescription other = (DroneMaintenanceDescription) obj;
        return this.droneMaintenanceDescription.equals(other.droneMaintenanceDescription);
    }

    @Override
    public int hashCode() {
        return droneMaintenanceDescription.hashCode();
    }

    @Override
    public String toString() {
        return droneMaintenanceDescription;
    }
}

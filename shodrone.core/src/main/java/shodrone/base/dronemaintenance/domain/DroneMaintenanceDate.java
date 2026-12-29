package shodrone.base.dronemaintenance.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import java.time.LocalDate;

@Embeddable
@Getter
public class DroneMaintenanceDate implements ValueObject {

    private final LocalDate droneMaintenanceDate;

    protected DroneMaintenanceDate() {
        droneMaintenanceDate = null;
    }

    public DroneMaintenanceDate(final LocalDate droneMaintenanceDate) {
        Preconditions.nonNull(droneMaintenanceDate, "droneMaintenance date cannot be null.");
        Preconditions.ensure(isDroneMaintenanceDateValid(droneMaintenanceDate), "droneMaintenance date is invalid.");
        this.droneMaintenanceDate = droneMaintenanceDate;
    }

    private static boolean isDroneMaintenanceDateValid(final LocalDate droneMaintenanceDate) {
        return !droneMaintenanceDate.isAfter(LocalDate.now());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (DroneMaintenanceDate) obj;
        return this.droneMaintenanceDate.equals(o.droneMaintenanceDate);
    }

    @Override
    public int hashCode() {
        return droneMaintenanceDate.hashCode();
    }

    @Override
    public String toString() {
        return droneMaintenanceDate.toString();
    }
}

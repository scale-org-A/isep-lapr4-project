// File: shodrone/base/drone/model/domain/MaintenanceThreshold.java
package shodrone.base.dronemodel.domain;

import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Value Object representing the maintenance threshold in hours for a DroneModel.
 */
@Embeddable
public class MaintenanceThreshold {

    @Column(name = "maintenance_threshold_hours", nullable = false)
    private final int hours;

    protected MaintenanceThreshold() {
        this.hours = 0;
    }

    public MaintenanceThreshold(final int hours) {
        Preconditions.ensure(hours >= 0, "Threshold hours cannot be negative");
        this.hours = hours;
    }

    public int toValue() {
        return hours;
    }

    @Override
    public String toString() {
        return hours + "h";
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof MaintenanceThreshold)) return false;
        return hours == ((MaintenanceThreshold) o).hours;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(hours);
    }
}

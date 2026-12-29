package shodrone.base.dronemaintenance.domain;

import eapli.framework.domain.model.AggregateRoot;
import lombok.Getter;
import lombok.Setter;
import shodrone.base.drone.domain.Drone;

import jakarta.persistence.*;
import shodrone.base.maintenancetype.domain.MaintenanceType;

@Getter
@Setter
@Entity
@Table(name = "DroneMaintenanceRecord")
public class DroneMaintenanceRecord implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "droneMaintenanceId", nullable = false)
    private Long droneMaintenanceId;

    @Embedded
    @Column(nullable = false)
    private DroneMaintenanceDescription droneMaintenanceDescription;

    @Embedded
    @Column(nullable = false)
    private DroneMaintenanceDate droneMaintenanceDate;

    @ManyToOne
    @JoinColumn(name = "drone_id", nullable = false)
    private Drone drone;

    @ManyToOne
    @JoinColumn(name = "maintenanceType_Id", nullable = false)
    private MaintenanceType maintenanceType;

    protected DroneMaintenanceRecord() {
    }

    public DroneMaintenanceRecord(final DroneMaintenanceDate date,
                                  final DroneMaintenanceDescription description,
                                  final MaintenanceType maintenanceType) {
        this.droneMaintenanceDate = date;
        this.droneMaintenanceDescription = description;
        this.maintenanceType = maintenanceType;
    }

    @Override
    public Long identity() {
        return droneMaintenanceId;
    }

    @Override
    public boolean hasIdentity(final Long id) {
        return AggregateRoot.super.hasIdentity(id);
    }

    @Override
    public int compareTo(final Long other) {
        return AggregateRoot.super.compareTo(other);
    }

    @Override
    public boolean sameAs(final Object other) {
        if (this == other) return true;
        if (!(other instanceof DroneMaintenanceRecord)) return false;
        final DroneMaintenanceRecord that = (DroneMaintenanceRecord) other;
        return droneMaintenanceId != null && droneMaintenanceId.equals(that.droneMaintenanceId);
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DroneMaintenanceRecord)) return false;
        final DroneMaintenanceRecord that = (DroneMaintenanceRecord) obj;
        return droneMaintenanceId != null && droneMaintenanceId.equals(that.droneMaintenanceId);
    }

    @Override
    public int hashCode() {
        return droneMaintenanceId != null ? droneMaintenanceId.hashCode() : 0;
    }
}

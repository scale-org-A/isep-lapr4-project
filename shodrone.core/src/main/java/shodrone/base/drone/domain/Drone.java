package shodrone.base.drone.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import shodrone.base.dronemaintenance.domain.DroneMaintenanceRecord;
import shodrone.base.dronemodel.domain.DroneModel;

@Getter
@Entity
@Table(uniqueConstraints = {
    @UniqueConstraint(columnNames = {"serialNumber"})
})
public class Drone implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "drone_model_drone_modelid")
    private DroneModel droneModel;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DroneStatus droneStatus;

    @Embedded
    @Column(nullable = false)
    private AcquisitionDate acquisitionDate;

    @Embedded
    @Column(nullable = false)
    private DroneSerialNumber droneSerialNumber;

    @OneToMany(mappedBy = "drone", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DroneMaintenanceRecord> droneMaintenanceRecords = new ArrayList<>();

    @Embedded private DisableDate disableDate;
    @Embedded private DisableReason disableReason;

    @ElementCollection
    @CollectionTable(name = "Drone_usage_record",
                     joinColumns = @JoinColumn(name = "drone_id"))
    @OrderColumn(name = "usage_index")        
    private final List<UsageRecord> usageRecords = new ArrayList<>();

    private UsageTime totalUsageCounter = new UsageTime(0);

    protected Drone() {
    }

    public Drone(final DroneSerialNumber droneSerialNumber,
                 final AcquisitionDate acquisitionDate,
                 final List<DroneMaintenanceRecord> droneMaintenanceRecords,
                 final DroneModel droneModel) {
        Preconditions.noneNull(droneSerialNumber, acquisitionDate, droneMaintenanceRecords, droneModel);
        this.droneSerialNumber = droneSerialNumber;
        this.acquisitionDate = acquisitionDate;
        this.droneMaintenanceRecords = droneMaintenanceRecords;
        this.droneModel = droneModel;
        this.droneStatus = DroneStatus.AVAILABLE;
    }

    public void addMaintenanceRecord(final DroneMaintenanceRecord record) {
        Preconditions.nonNull(record, "Maintenance record cannot be null");
        record.setDrone(this);
        this.droneMaintenanceRecords.add(record);
    }


    public UsageRecord getLastUsageRecord() {
        if (usageRecords.isEmpty()) {
            return null;
        }
        return usageRecords.get(usageRecords.size() - 1);
    }


    public boolean removeDroneFromInventory(final DisableReason disableReason,
                                            final DisableDate disableDate) {
        if (this.droneStatus == DroneStatus.UNAVAILABLE) {
            return false;
        }
        Preconditions.noneNull(disableReason, disableDate);
        this.disableReason = disableReason;
        this.disableDate = disableDate;
        this.droneStatus = DroneStatus.UNAVAILABLE;
        return true;
    }


    public void registerUsage(final LocalDate date, final UsageTime usage) {
        Preconditions.nonNull(date, "Date cannot be null");
        Preconditions.nonNull(usage, "UsageTime cannot be null");

        // 1) histórico
        this.usageRecords.add(new UsageRecord(date, usage));
        
        // 2) contador incremental
        int newTotal = this.totalUsageCounter.totalMinutes() + usage.totalMinutes();
        this.totalUsageCounter = new UsageTime(newTotal);
    }

    public void resetUsageTimeCounter() {
        this.usageRecords.clear();
        this.totalUsageCounter = new UsageTime(0);
    }


    public UsageTime getUsageTimeUntil(final LocalDate date) {
        Preconditions.nonNull(date, "Date cannot be null");
        int total = 0;
        for (UsageRecord r : usageRecords) {
            if (!r.date().isAfter(date)) {
                total += r.usage().totalMinutes();
            }
        }
        return new UsageTime(total);
    }

    @Override
    public Long identity() {
        return id;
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
        if (!(other instanceof Drone)) return false;
        final Drone that = (Drone) other;
        return id != null && id.equals(that.id);
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Drone)) return false;
        final Drone that = (Drone) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}

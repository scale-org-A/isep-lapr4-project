package shodrone.base.maintenancetype.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class MaintenanceType implements AggregateRoot<Long> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "maintenanceType_Id", nullable = false)
    private Long maintenanceTypeId;

    @Embedded
    @Column(nullable = false)
    private MaintenanceTypeDescription maintenanceTypeDescription;

    @Embedded
    @Column(nullable = false)
    private MaintenanceTypeName maintenanceTypeName;

    @Embedded
    @Column(nullable = false)
    private ResetUsageTime resetUsageTime;

    protected MaintenanceType() {}


    public MaintenanceType(MaintenanceTypeName name, MaintenanceTypeDescription description, ResetUsageTime resetUsageTime) {
        Preconditions.nonNull(name, "The name of the maintenance type cannot be null.");
        Preconditions.nonNull(description, "The description of the maintenance type cannot be null.");
        Preconditions.nonNull(resetUsageTime, "There must be a condition to whether this maintenance type requires to reset the usage of the dron");
        this.maintenanceTypeName = name;
        this.maintenanceTypeDescription = description;
        this.resetUsageTime=resetUsageTime;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        MaintenanceType other = (MaintenanceType) obj;
        return maintenanceTypeId != null && maintenanceTypeId.equals(other.maintenanceTypeId);
    }

    @Override
    public int hashCode() {
        return maintenanceTypeId != null ? maintenanceTypeId.hashCode() : 0;
    }

    @Override
    public boolean sameAs(Object other) {
        return false;
    }

    @Override
    public int compareTo(Long other) {
        return AggregateRoot.super.compareTo(other);
    }


    @Override
    public Long identity() {
        return this.maintenanceTypeId;
    }

    @Override
    public boolean hasIdentity(Long id) {
        return AggregateRoot.super.hasIdentity(id);
    }

    public void editMaintenanceTypeDescription(String newDescription) {
        this.maintenanceTypeDescription=new MaintenanceTypeDescription(newDescription);
    }

    public void editResetUsageTime(boolean newReset) {
        this.resetUsageTime=new ResetUsageTime(newReset);
    }
}

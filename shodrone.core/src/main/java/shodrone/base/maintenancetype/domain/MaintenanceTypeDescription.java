package shodrone.base.maintenancetype.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class MaintenanceTypeDescription implements ValueObject {
    private final String maintenanceTypeDescription;

    protected MaintenanceTypeDescription(){
        this.maintenanceTypeDescription=null;
    }

    public MaintenanceTypeDescription(String maintenanceTypeDescription) {
        Preconditions.nonNull(maintenanceTypeDescription, "The description of the maintenance type cannot be null.");
        Preconditions.nonEmpty(maintenanceTypeDescription, "The description of the maintenance type cannot be empty.");
        Preconditions.ensure(maintenanceTypeDescription.matches("^[\\p{L}\\p{N} .,'()\\-/]{1,100}$"), "The description of the maintenance type must have at maximum 100 characters.");
        this.maintenanceTypeDescription = maintenanceTypeDescription;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (MaintenanceTypeDescription) obj;
        return this. maintenanceTypeDescription.equals(o. maintenanceTypeDescription);
    }

    @Override
    public int hashCode() {
        return  maintenanceTypeDescription.hashCode();
    }

    @Override
    public String toString() {
        return  maintenanceTypeDescription;
    }
}

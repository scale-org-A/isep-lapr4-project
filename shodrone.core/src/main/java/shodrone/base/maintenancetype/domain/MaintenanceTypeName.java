package shodrone.base.maintenancetype.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class MaintenanceTypeName implements ValueObject {
    private final String maintenanceTypeName;

    protected MaintenanceTypeName(){
        this.maintenanceTypeName=null;
    }

    public MaintenanceTypeName(String maintenanceTypeName) {
        Preconditions.nonNull(maintenanceTypeName, "The name of the maintenance type cannot be null.");
        Preconditions.nonEmpty(maintenanceTypeName, "The name of the maintenance type cannot be empty.");
        Preconditions.ensure(maintenanceTypeName.matches("[a-zA-Z \t]{1,40}"), "The name of the maintenance type must have at maximum 40 characters.");
        this.maintenanceTypeName = maintenanceTypeName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (MaintenanceTypeName) obj;
        return this. maintenanceTypeName.equals(o. maintenanceTypeName);
    }

    @Override
    public int hashCode() {
        return  maintenanceTypeName.hashCode();
    }

    @Override
    public String toString() {
        return  maintenanceTypeName;
    }
}

package shodrone.base.drone.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;



@Getter
@Embeddable
public class DroneSerialNumber implements ValueObject {

    @Column(name = "serialNumber", nullable = false)
    private final String serialNumber;

    protected DroneSerialNumber() {
        this.serialNumber = null;
    }

    public DroneSerialNumber(String serialNumber) {
        Preconditions.nonEmpty(serialNumber, "The serial number cannot be empty.");
        Preconditions.ensure(serialNumber.matches("^[A-Z0-9 _-]{1,50}$"), "The serial number must have at maximum 50 characters and all letters should be in uppercase.");
        this.serialNumber = serialNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (DroneSerialNumber) obj;
        return this.serialNumber.equals(o.serialNumber);
    }

    @Override
    public String toString() {
        return serialNumber;
    }
}

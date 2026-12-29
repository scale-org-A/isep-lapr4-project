package shodrone.base.drone.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import java.time.LocalDate;

@Embeddable
@Getter
public class AcquisitionDate implements ValueObject {

    private final LocalDate acquisitionDate;

    protected AcquisitionDate() {
        //for ORM
        acquisitionDate = null;
    }

    public AcquisitionDate(final LocalDate acquisitionDate) {
        Preconditions.nonNull(acquisitionDate, "acquisition date cannot be null.");
        Preconditions.ensure(isAcquisitionDateValid(acquisitionDate), "acquisition date is invalid.");
        this.acquisitionDate = acquisitionDate;
    }

    private static boolean isAcquisitionDateValid(final LocalDate acquisitionDate) {
        return !acquisitionDate.isAfter(LocalDate.now());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (AcquisitionDate) obj;
        return this.acquisitionDate.equals(o.acquisitionDate);
    }

    @Override
    public int hashCode() {
        return acquisitionDate.hashCode();
    }

    @Override
    public String toString() {
        return acquisitionDate.toString();
    }
}

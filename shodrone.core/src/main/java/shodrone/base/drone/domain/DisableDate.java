package shodrone.base.drone.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import java.time.LocalDate;

@Embeddable
@Getter
public class DisableDate implements ValueObject {

    private final LocalDate disableDate;

    protected DisableDate() {
        //for ORM
        disableDate = null;
    }

    public DisableDate(final LocalDate disableDate) {
        Preconditions.nonNull(disableDate, "disable date cannot be null.");
        Preconditions.ensure(isDisableDateValid(disableDate), "disable date is invalid.");
        this.disableDate = disableDate;
    }

    private static boolean isDisableDateValid(final LocalDate disableDate) {
        return !disableDate.isAfter(LocalDate.now());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (DisableDate) obj;
        return this.disableDate.equals(o.disableDate);
    }

    @Override
    public int hashCode() {
        return disableDate.hashCode();
    }

    @Override
    public String toString() {
        return disableDate.toString();
    }
}

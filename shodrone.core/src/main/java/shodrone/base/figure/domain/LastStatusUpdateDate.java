package shodrone.base.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import lombok.Getter;
import jakarta.persistence.Embeddable;
import java.time.LocalDate;

@Embeddable
@Getter
public class LastStatusUpdateDate implements ValueObject {

    private final LocalDate lastStatusUpdateDate;

    protected LastStatusUpdateDate() {
        //for ORM
        lastStatusUpdateDate = null;
    }

    public LastStatusUpdateDate(final LocalDate lastStatusUpdateDate) {
        Preconditions.nonNull(lastStatusUpdateDate, "date cannot be null.");
        Preconditions.ensure(isDateValid(lastStatusUpdateDate), "date is invalid.");
        this.lastStatusUpdateDate = lastStatusUpdateDate;
    }

    private static boolean isDateValid(final LocalDate lastStatusUpdateDate) {
        return !lastStatusUpdateDate.isAfter(LocalDate.now());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (LastStatusUpdateDate) obj;
        return this.lastStatusUpdateDate.equals(o.lastStatusUpdateDate);
    }

    @Override
    public int hashCode() {
        return lastStatusUpdateDate.hashCode();
    }

    @Override
    public String toString() {
        return lastStatusUpdateDate.toString();
    }
}

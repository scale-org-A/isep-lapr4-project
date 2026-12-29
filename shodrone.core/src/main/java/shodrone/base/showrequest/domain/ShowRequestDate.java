package shodrone.base.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.util.Date;

@Embeddable
public class ShowRequestDate implements ValueObject {
    @Getter
    private Date date = new Date();

    public ShowRequestDate(Date date) throws IllegalArgumentException {
        Preconditions.nonNull(date,"Date cannot be null");
        if (date.before(new Date())) {
            throw new IllegalArgumentException("Date cannot be in the past");
        }
        this.date = date;
    }

    protected ShowRequestDate() {}

    @Override
    public String toString() {
        return date.toString();
    }
}

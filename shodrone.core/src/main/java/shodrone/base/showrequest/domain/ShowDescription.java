package shodrone.base.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.general.domain.model.Description;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
public class ShowDescription implements ValueObject {
    @Getter
    private Description description;
    @Getter
    private NumberOfDrones numberOfDrones;

    public ShowDescription(String description, int numberOfDrones) throws IllegalArgumentException {
        this.description = Description.valueOf(description);
        this.numberOfDrones = new NumberOfDrones(numberOfDrones);
    }

    protected ShowDescription() {}

    @Override
    public String toString() {
        return "ShowDescription{" +
                "description=" + description.toString() +
                ", numberOfDrones=" + numberOfDrones.getNumberOfDrones() +
                '}';
    }
}

package shodrone.base.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
public class NumberOfDrones implements ValueObject {
    @Getter
    private int numberOfDrones = 1;

    public NumberOfDrones(int numberOfDrones) throws IllegalArgumentException {
        Preconditions.isPositive(numberOfDrones, "Number of drones cannot be less than 1");
        this.numberOfDrones = numberOfDrones;
    }

    protected NumberOfDrones() {}

    @Override
    public String toString() {
        return "NumberOfDrones{" +
                "numberOfDrones=" + numberOfDrones +
                '}';
    }
}

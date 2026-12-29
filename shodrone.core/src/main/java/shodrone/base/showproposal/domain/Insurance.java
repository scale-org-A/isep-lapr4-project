package shodrone.base.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.io.Serializable;
@Embeddable
@Getter
public class Insurance implements ValueObject{

    @Column(nullable = false)
    private final double insuranceAmount;

    public Insurance(double insuranceAmount) {
        this.insuranceAmount = insuranceAmount;
    }

    protected Insurance() {
        this.insuranceAmount = 0.0;
    }
}

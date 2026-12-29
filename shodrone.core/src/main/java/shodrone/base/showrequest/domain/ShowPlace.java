package shodrone.base.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.Getter;
import shodrone.base.utils.Address;

@Embeddable
public class ShowPlace implements ValueObject {
    @Getter
    @Embedded
    private Address place;
    private boolean hasStage = false;
    @Getter
    private String extraIndications = "";

    protected ShowPlace() {}

    public ShowPlace(Address place, boolean hasStage, String extraIndications) {
        Preconditions.nonNull(place, "Address cannot be null");
        this.place = place;
        this.hasStage = hasStage;
        this.extraIndications = extraIndications;
    }

    public boolean hasStage() {
        return hasStage;
    }

    @Override
    public String toString() {
        return place.toString() + "\n" + extraIndications;
    }

}

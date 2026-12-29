package shodrone.base.utils;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class Address implements ValueObject {
    @Getter
    private final String street;
    @Getter
    private final String city;
    @Getter
    private final String state;
    @Getter
    private final String postalCode;
    @Getter
    private final String country;

    protected Address() {
        // for ORM
        this.street = null;
        this.city = null;
        this.state = null;
        this.postalCode = null;
        this.country = null;
    }

    public Address(String street, String city, String state, String postalCode, String country) {
        Preconditions.nonEmpty(street, "Street cannot be empty");
        Preconditions.nonEmpty(city, "City cannot be empty");
        Preconditions.nonEmpty(state, "State cannot be empty");
        Preconditions.nonEmpty(postalCode, "Postal code cannot be empty");
        Preconditions.nonEmpty(country, "Country cannot be empty");

        Preconditions.ensure(street.length() <= 100, "Street must have at most 100 characters");
        Preconditions.ensure(city.length() <= 50, "City must have at most 50 characters");
        Preconditions.ensure(state.length() <= 50, "State must have at most 50 characters");
        Preconditions.ensure(postalCode.length() <= 20, "Postal code must have at most 20 characters");
        Preconditions.ensure(country.length() <= 50, "Country must have at most 50 characters");

        this.street = street;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
        this.country = country;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (Address) obj;
        return this.street.equals(o.street) &&
                this.city.equals(o.city) &&
                this.state.equals(o.state) &&
                this.postalCode.equals(o.postalCode) &&
                this.country.equals(o.country);
    }

    @Override
    public String toString() {
        return street + ", " + city + ", " + state + ", " + postalCode + ", " + country;
    }
}
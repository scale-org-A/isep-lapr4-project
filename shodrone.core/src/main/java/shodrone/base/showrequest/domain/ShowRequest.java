package shodrone.base.showrequest.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;
import lombok.Getter;
import shodrone.base.customer.domain.Customer;
import shodrone.base.utils.Address;

import java.util.Date;
@Entity
public class ShowRequest implements AggregateRoot<ShowRequestId> {
    @Version
    private Long version;
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Getter
    @Id
    private Long id;
    @Embedded
    @Getter
    private ShowRequestId requestId;
    @Embedded
    @Getter
    private ShowDescription description;
    @Getter
    private ShowRequestDate date;
    @Getter
    private ShowPlace place;
    @Getter
    private ShowDuration duration;
    @ManyToOne

    @JoinColumns({
            @JoinColumn(name = "customer_id", referencedColumnName = "id"),
    })
    @Getter
    private Customer customer;

    public ShowRequest(String description, int numberOfDrones, Date date, Address location, boolean hasStage, String extraIndications, String duration, Customer customer) {
        this.requestId = new ShowRequestId();
        this.description = new ShowDescription(description, numberOfDrones);
        this.date = new ShowRequestDate(date);
        this.place = new ShowPlace(location, hasStage, extraIndications);
        this.duration = new ShowDuration(duration);
        this.customer = customer;
    }

    public ShowRequest(ShowDescription description, ShowRequestDate date, ShowPlace place, ShowDuration duration, Customer customer) {
        this.requestId = new ShowRequestId();
        this.description = description;
        this.date = date;
        this.place = place;
        this.duration = duration;
        this.customer = customer;
    }

    protected ShowRequest() {}


    public void changeDescription(ShowDescription description) {
        this.description = description;
    }

    public void changeDate(ShowRequestDate date) {
        this.date = date;
    }

    public void changePlace(ShowPlace place) {
        this.place = place;
    }

    public void changeDuration(ShowDuration duration) {
        this.duration = duration;
    }

    @Override
    public boolean sameAs(Object other) {
        return false;
    }

    @Override
    public ShowRequestId identity() {
        return this.requestId;
    }

    @Override
    public String toString() {
        return "ShowRequest{" +
                "id=" + identity() + " " +
                "date=" + date +
                ", place=" + place +
                ", description=" + description +
                ", duration=" + duration +
                '}';
    }
}

package shodrone.base.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.identities.impl.PrefixedNumberSequenceGenerator;
import eapli.framework.identities.impl.UUIDGenerator;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;

import java.util.Objects;
import java.util.UUID;

@Embeddable
public class ShowRequestId implements ValueObject, Comparable<ShowRequestId> {
    @Getter
    @Column(unique = true)
    private UUID requestId;

    public ShowRequestId() {
        UUIDGenerator uuidGenerator = new UUIDGenerator();
        requestId = uuidGenerator.newId();
    }

    public ShowRequestId(String id){
        requestId=UUID.fromString(id);
    }


    @Override
    public int compareTo(ShowRequestId o) {
        if (o == null) {
            return 1;
        }
        return this.requestId.compareTo(o.requestId);
    }

    @Override
    public String toString() {
        return requestId.toString();
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof ShowRequestId that)) return false;

        return Objects.equals(requestId, that.requestId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(requestId);
    }
}

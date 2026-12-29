package shodrone.base.maintenancetype.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class ResetUsageTime implements ValueObject {
    private final boolean resetUsageTime;

    protected ResetUsageTime(){
        this.resetUsageTime=false;
    }

    public ResetUsageTime(boolean resetUsageTime) {
        this.resetUsageTime = resetUsageTime;
    }

    @Override
    public String toString() {
        return  String.valueOf(resetUsageTime);
    }
}

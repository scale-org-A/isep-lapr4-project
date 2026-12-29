package shodrone.base.showproposal.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import shodrone.base.dronemodel.domain.DroneModel;

/**
 * Value Object que associa um droneType a um DroneModel e quantidade.
 */
@Embeddable
@Getter
public class DroneMapping {

    @Column(nullable = false)
    private String droneType;

    @Column(nullable = false)
    private int quantity;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "drone_model_id")
    private DroneModel droneModel;

    protected DroneMapping() {
        // para JPA
    }

    public DroneMapping(final String droneType, final int quantity, final DroneModel droneModel) {
        this.droneType  = droneType;
        this.quantity   = quantity;
        this.droneModel = droneModel;
    }
}
    
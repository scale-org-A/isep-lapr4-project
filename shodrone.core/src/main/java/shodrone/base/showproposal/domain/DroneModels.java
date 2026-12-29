package shodrone.base.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.*;
import lombok.Getter;
import org.postgresql.shaded.com.ongres.scram.common.util.Preconditions;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.Quantity;

import java.util.HashMap;
import java.util.Map;

@Embeddable
public class DroneModels implements ValueObject {
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "show_proposal_drone_models",
        joinColumns = @JoinColumn(name = "show_proposal_id")
    )
    @MapKeyJoinColumn(name = "drone_model_id")
    @Column(name = "quantity")
    @Getter
    private Map<DroneModel, Integer> droneModels = new HashMap<>();

    protected DroneModels() {
        // for ORM
    }
    
    /**
     * Constructs a DroneModels object with a map of DroneModel and Quantity.
     *
     * @param droneModels A map where keys are DroneModel objects and values are the requested quantities from inventory.
     * @throws IllegalArgumentException if the map is null, contains null keys or values,
     *                                  or if the quantity exceeds the available amount in inventory for any drone model.
     */
    public DroneModels(Map<DroneModel, Quantity> droneModels) throws IllegalArgumentException {
        Preconditions.checkNotNull(droneModels, "Drone models map must not be null");
        for (Map.Entry<DroneModel, Quantity> entry : droneModels.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("Drone model and quantity must not be null");
            }
            if (entry.getKey().getAmountInInventory() < entry.getValue().getQuantity()) {
                throw new IllegalArgumentException("Not enough quantity for drone model in inventory: "
                        + entry.getKey().getDroneModelName().getDroneModelName()+ ". Required: " + entry.getValue().getQuantity()
                        + ", Available: " + entry.getKey().getAmountInInventory());
            }
        }
        this.droneModels = new HashMap<>();
        for (Map.Entry<DroneModel, Quantity> entry : droneModels.entrySet()) {
            this.droneModels.put(entry.getKey(), entry.getValue().getQuantity());
        }
    }
    
    public DroneModels addDroneModels(Map<DroneModel, Quantity> droneModels) throws IllegalArgumentException {
        for (Map.Entry<DroneModel, Quantity> entry : droneModels.entrySet()) {
            addDroneModel(entry.getKey(), entry.getValue());
        }
        return new DroneModels(droneModels);
    }
    
    public void addDroneModel(DroneModel droneModel, Quantity quantity) {
        Preconditions.checkNotNull(droneModel, "Drone model must not be null");
        Preconditions.checkNotNull(quantity, "Quantity must not be null");
        // If the droneModel already exists, increment the quantity
        if (droneModels.containsKey(droneModel)) {
            int newQuantity = droneModels.get(droneModel) + quantity.getQuantity();
            droneModels.put(droneModel, newQuantity);
        } else {
            // If the droneModel does not exist, add it to the map
            droneModels.put(droneModel, quantity.getQuantity());
        }
    }

    public int getTotalQuantity() {
        return droneModels.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    @Override
    public String toString() {
        return "DroneModels{" +
                droneModels +
                '}';
    }
}

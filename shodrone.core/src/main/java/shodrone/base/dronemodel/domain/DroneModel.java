package shodrone.base.dronemodel.domain;

import java.util.ArrayList;
import java.util.List;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import jakarta.persistence.Version;

@Getter
@Entity
public class DroneModel implements AggregateRoot<Long>{

    @Version
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long droneModelID;

    @Embedded
    @Column(nullable = false)
    private DroneModelName droneModelName;

    @ElementCollection
    private List<DroneWindBehaviour> droneWindBehaviours=new ArrayList<>();

    @Embedded
    private Quantity amountInInventory;

    @ManyToOne
    private ProgrammingLanguage language;

    @Embedded
    @AttributeOverrides({
      @AttributeOverride(name="hours", column=@Column(name="maintenance_threshold_hours"))
    })
    private MaintenanceThreshold maintenanceThreshold;

    protected DroneModel() {
    }

    public DroneModel(DroneModelName droneModelName, List<DroneWindBehaviour> droneWindBehaviours, ProgrammingLanguage language, Quantity amountInInventory, final int threshold) {
        Preconditions.nonNull(droneModelName, "The name of the drone model cannot be null.");
        Preconditions.nonEmpty(droneWindBehaviours, "There must be, at least, one pattern for wind behaviours.");
        Preconditions.nonEmpty(language.toString(), "The drone model must have a programming language");
        Preconditions.nonNull(amountInInventory, "The quantity of the drone model cannot be null.");

        this.droneModelName=droneModelName;
        this.droneWindBehaviours=droneWindBehaviours;
        this.language=language;
        this.amountInInventory = amountInInventory;
        this.maintenanceThreshold = new MaintenanceThreshold(threshold);
    }

    public int getAmountInInventory() {
        return this.amountInInventory.getQuantity();
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other){
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        DroneModel droneModel = (DroneModel) other;
        return droneModelID != null && droneModelID.equals(droneModel.droneModelID);
    }

    @Override
    public int compareTo(Long other) {
        return AggregateRoot.super.compareTo(other);
    }


    @Override
    public Long identity() {
        return this.droneModelID;
    }

    @Override
    public boolean hasIdentity(Long id) {
        return AggregateRoot.super.hasIdentity(id);
    }

    @Override
    public String toString(){
        return droneModelName.toString();
    }

}

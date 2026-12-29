package shodrone.base.dronemodel.dto;

import java.util.List;

public record DroneModelDTO(
    Long droneModelID,
    String droneModelName,
    List<String> droneWindBehaviours,
    String languageId
) {
    @Override
    public String toString() {
        return "Drone Model ID: " + droneModelID + "\n" +
               "Drone Model Name: " + droneModelName;
    }
}
package shodrone.base.dronemodel.dto;

import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneWindBehaviour;

import java.util.ArrayList;
import java.util.List;

/**
 * Mapper class for converting between DroneModel domain objects and DTOs.
 *
 */
public class DroneModelDTOMapper {
    
    /**
     * Converts a DroneModel domain entity to a DroneModelDTO.
     *
     * @param droneModel The DroneModel domain entity to convert
     * @return A new DroneModelDTO containing the drone model's data
     */
    public static DroneModelDTO toDTO(DroneModel droneModel){
        List<String> windBehaviours = droneModel.getDroneWindBehaviours()
                .stream()
                .map(DroneWindBehaviour::toString)
                .toList();
        return new DroneModelDTO(
                droneModel.getDroneModelID(),
                droneModel.getDroneModelName().toString(),
                windBehaviours,
                droneModel.getLanguage().toString()
        );
    }
    
    /**
     * Converts a list of DroneModel domain entities to a list of DroneModelDTOs.
     *
     * @param droneModelList The list of DroneModel domain entities to convert
     * @return A list of DroneModelDTO objects corresponding to the input models
     */
    public List<DroneModelDTO> toDTOList(List<DroneModel> droneModelList){
        List<DroneModelDTO> droneModelDTOList = new ArrayList<>(); 
        
        for(DroneModel model : droneModelList){
            droneModelDTOList.add(toDTO(model));
        }
        
        return droneModelDTOList; 
    }

    /**
     * Extracts the name of a drone model from its DTO.
     *
     * @param droneModelDTO The DroneModelDTO to extract the name from
     * @return The drone model's name as a string
     */
    public String getDroneModelName(DroneModelDTO droneModelDTO) {
        return droneModelDTO.droneModelName();
    }
}

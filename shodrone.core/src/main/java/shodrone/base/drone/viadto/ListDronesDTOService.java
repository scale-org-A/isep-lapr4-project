// File: shodrone/base/drone/viadto/ListDronesDTOService.java
package shodrone.base.drone.viadto;

import java.util.ArrayList;
import java.util.List;

import eapli.framework.application.ApplicationService;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.drone.dto.DroneDTOMapper;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;

/**
 * Serviço que obtém todos os drones ativos e converte para o DTO existente
 * shodrone.base.drone.dto.DroneDTO.
 */
@ApplicationService
public class ListDronesDTOService {

    private final DroneRepository droneRepo =
        PersistenceContext.repositories().drones();

    private final DroneDTOMapper mapper = new DroneDTOMapper();

    public Iterable<DroneDTO> getAllDroneDTOs() {
        List<DroneDTO> result = new ArrayList<>();
        for (Drone drone : droneRepo.findAllActiveDrones()) {
            result.add(mapper.toDTO(drone));
        }
        return result;
    }
}

package presentation.drone_management.printer;

import eapli.framework.visitor.Visitor;
import shodrone.base.dronemaintenance.dto.DroneMaintenanceRecordDTO;

import java.time.format.DateTimeFormatter;

/**
 * Printer para exibir um DroneMaintenanceRecordDTO no console.
 */
public class DroneMaintenanceRecordDTOPrinter implements Visitor<DroneMaintenanceRecordDTO> {

    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public void visit(final DroneMaintenanceRecordDTO dto) {
        System.out.printf(
            "Data: %s | Descrição: %s | Tipo: %s%n",
            dto.getDate().format(fmt),
            dto.getDescription(),
            dto.getMaintenanceType()
        );
    }
}
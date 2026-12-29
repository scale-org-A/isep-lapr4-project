package presentation.customer_management;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.customer_representative.application.DisableCustomerRepresentativeController;
import shodrone.base.customer_representative.dto.CustomerRepresentativeDTO;
import shodrone.base.customer_representative.domain.CustomerRepresentative;

import java.util.ArrayList;
import java.util.List;

public class DisableCustomerRepresentativeUI extends AbstractUI {

    private final DisableCustomerRepresentativeController controller =
        new DisableCustomerRepresentativeController();

    @Override
    protected boolean doShow() {
        System.out.println("\n=== Disable Customer Representative ===\n");

        // 1) listar apenas os ativos
        Iterable<CustomerRepresentativeDTO> reps = controller.allActiveCustomerRepresentatives();
        List<CustomerRepresentativeDTO> list = new ArrayList<>();
        int idx = 1;
        for (CustomerRepresentativeDTO dto : reps) {
            list.add(dto);
            System.out.printf("%d) %s (%s)%n", idx++, dto.getName(), dto.getStatus());
        }

        if (list.isEmpty()) {
            System.out.println("No active customer representatives available.");
            return false;
        }

        System.out.println("0) Cancel");

        // 2) ler escolha
        int choice = Console.readInteger("Choose representative number (0-" + list.size() + "): ");
        if (choice <= 0 || choice > list.size()) {
            System.out.println("Operation cancelled.");
            return false;
        }

        CustomerRepresentativeDTO selected = list.get(choice - 1);

        // 3) confirmar
        boolean confirm = Console.readBoolean(
            "Are you sure you want to disable '" + selected.getName() + "'? (y/n): "
        );
        if (!confirm) {
            System.out.println("Operation cancelled.");
            return false;
        }

        // 4) executar
        try {
            CustomerRepresentative rep = controller.disable(selected.getId());
            System.out.println("Representative '" + selected.getName() + "' has been disabled.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Disable Customer Representative";
    }
}

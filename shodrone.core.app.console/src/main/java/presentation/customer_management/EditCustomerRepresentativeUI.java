package presentation.customer_management;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.customer_representative.application.EditCustomerRepresentativeController;
import shodrone.base.customer_representative.dto.CustomerRepresentativeDTO;
import shodrone.base.customer_representative.domain.CustomerRepresentative;

import java.util.ArrayList;
import java.util.List;

public class EditCustomerRepresentativeUI extends AbstractUI {

    private final EditCustomerRepresentativeController controller =
        new EditCustomerRepresentativeController();

    @Override
    protected boolean doShow() {
        System.out.println("\n=== Edit Customer Representative ===\n");

        // 1) buscar todos os DTOs ativos
        Iterable<CustomerRepresentativeDTO> reps = 
            controller.allCustomerRepresentatives();

        // 2) colocar num List para poder indexar
        List<CustomerRepresentativeDTO> dtos = new ArrayList<>();
        for (CustomerRepresentativeDTO dto : reps) {
            dtos.add(dto);
        }

        if (dtos.isEmpty()) {
            System.out.println("No active customer representatives available.");
            return false;
        }

        // 3) construir as labels (nome | email | telefone)
        List<String> labels = new ArrayList<>();
        for (CustomerRepresentativeDTO dto : dtos) {
            String label = dto.getName()
                        + " | " + dto.getEmail()
                        + " | " + dto.getPhoneNumber();
            labels.add(label);
        }

        // 4) mostrar o menu de Strings
        SelectWidget<String> selector =
            new SelectWidget<>("Select representative to edit:", labels);
        selector.show();
        String chosenLabel = selector.selectedElement();
        if (chosenLabel == null) {
            System.out.println("Operation cancelled.");
            return false;
        }

        // 5) encontrar o índice correspondente
        int selectedIdx = -1;
        for (int i = 0; i < labels.size(); i++) {
            if (labels.get(i).equals(chosenLabel)) {
                selectedIdx = i;
                break;
            }
        }
        if (selectedIdx < 0) {
            System.out.println("Selection error.");
            return false;
        }

        CustomerRepresentativeDTO selected = dtos.get(selectedIdx);

        // 6) opções de edição
        System.out.println("\nWhat would you like to edit?");
        System.out.println("1) Email");
        System.out.println("2) Phone Number");
        System.out.println("0) Cancel");
        int option = Console.readInteger("Option (0-2): ");

        try {
            CustomerRepresentativeDTO updatedDto;
            switch (option) {
                case 1:
                    String newEmail = Console.readLine("Enter new email: ");
                    updatedDto = controller.editEmail(selected.getId(), newEmail);
                    System.out.println("Email updated to: " + updatedDto.getEmail());
                    break;
                case 2:
                    String newPhone = Console.readLine("Enter new phone number: ");
                    updatedDto = controller.editPhoneNumber(selected.getId(), newPhone);
                    System.out.println("Phone number updated to: " + updatedDto.getPhoneNumber());
                    break;
                default:
                    System.out.println("Operation cancelled.");
                    return false;
            }
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public String headline() {
        return "Edit Customer Representative";
    }
}

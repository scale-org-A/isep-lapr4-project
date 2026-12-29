package presentation;/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.ShowUiAction;
import eapli.framework.presentation.console.menu.HorizontalMenuRenderer;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import infrastructure.Application;
import presentation.authz.MyUserMenu;
import presentation.authz_management.ActivateUserAction;
import presentation.authz_management.AddUserUI;
import presentation.authz_management.DeactivateUserAction;
import presentation.authz_management.ListUsersAction;
import presentation.customer_management.ActivateCustomerAction;
import presentation.customer_management.AddCustomerAction;
import presentation.customer_management.AddCustomerRepresentativeAction;
import presentation.customer_management.DeactivateCustomerAction;
import presentation.customer_management.DisableCustomerRepresentativeAction;
import presentation.customer_management.EditCustomerRepresentativeAction;
import presentation.customer_management.ListCustomerRepresentativesUI;
import presentation.customer_management.ListCustomersAction;
import presentation.drone_management.action.AddDroneToInventoryAction;
import presentation.drone_management.action.CreateDroneModelAction;
import presentation.drone_management.action.ListDronesFromInventoryAction;
import presentation.drone_management.action.RemoveDroneFromInventoryAction;
import presentation.drone_management.ui.AddDroneMaintenanceRecordUI;
import presentation.drone_management.ui.ListDroneMaintenanceHistoryUI;
import presentation.drone_management.ui.ListPreventiveMaintenanceUI;
import presentation.drone_management.ui.RegisterUsageTimeUI;
import presentation.dsl.ValidateDSLUI;
import presentation.figure.action.CreateFigureAction;
import presentation.figure.action.DecommissionFigureAction;
import presentation.figure.action.SearchFigureAction;
import presentation.figure.ui.ListPublicFiguresUI;
import presentation.figurecategory.AddFigureCategoryAction;
import presentation.figurecategory.EditFigureCategoryAction;
import presentation.figurecategory.ListFigureCategoryAction;
import presentation.figurecategory.ToggleActivationFigureCategoryAction;
import presentation.maintenancetype.action.AddMaintenanceTypeAction;
import presentation.maintenancetype.action.EditMaintenanceTypeAction;
import presentation.maintenancetype.action.ListMaintenanceTypeAction;
import presentation.programminglanguage.RegisterProgrammingLanguageUI;
import presentation.programminglanguage.ValidateProgrammingLanguageUI;
import presentation.proposaltemplate.ConfigureTemplateAction;
import presentation.proposaltemplate.GenerateAndValidateDocumentAction;
import presentation.show_generation.GenerateShowAction;
import presentation.showproposal.*;
import presentation.showrequest.CreateShowRequestUI;
import presentation.showrequest.EditShowRequestsUI;
import presentation.showrequest.ListShowRequestsUI;
import static presentation.utils.Utils.BLUE;
import static presentation.utils.Utils.CYAN;
import static presentation.utils.Utils.GREEN;
import static presentation.utils.Utils.PURPLE;
import static presentation.utils.Utils.RED;
import static presentation.utils.Utils.RESET;
import static presentation.utils.Utils.STRONGGREEN;
import static presentation.utils.Utils.YELLOW;
import shodrone.base.user_management.domain.Roles;

/**
 * TODO split this class in more specialized classes for each menu
 *
 * @author Paulo Gandra Sousa
 */
public class MainMenu extends AbstractUI {

    private static final int EXIT_OPTION = 0;


    // ADMIN SETTINGS
    private static final int ADD_USER_OPTION = 1;
    private static final int LIST_USERS_OPTION = 2;
    private static final int DEACTIVATE_USER_OPTION = 3;
    private static final int ACTIVATE_USER_OPTION = 4;


    //CRM COLLABORATOR MENU OPTIONS
    private static final int REGISTER_CUSTOMER_OPTION = 1;
    private static final int LIST_CUSTOMERS_OPTION = 2;
    private static final int DEACTIVATE_CUSTOMER_OPTION = 3;
    private static final int ACTIVATE_CUSTOMER_OPTION = 4;

    private static final int ADD_CUSTOMER_REPRESENTATIVE = 5;
    private static final int LIST_CUSTOMER_REPRESENTATIVES = 6;
    private static final int EDIT_CUSTOMER_REPRESENTATIVE = 7;
    private static final int DISABLE_CUSTOMER_REPRESENTATIVE = 8;

    private static final int SEARCH_FIGURE_CATALOG_OPTION = 9;
    private static final int EDIT_SHOW_REQUESTS_OPTION = 10;
    private static final int LIST_SHOW_REQUESTS_OPTION = 11;
    private static final int CREATE_SHOW_REQUEST_OPTION = 12;
    private static final int LIST_PUBLIC_FIGURES = 13;
    private static final int CREATE_SHOW_PROPOSAL = 14;
    private static final int ADD_VIDEO_TO_PROPOSAL = 15;
    private static final int ADD_FIGURE_SHOW_PROPOSAL_OPTION = 16;
    private static final int SEND_PROPOSAL = 17;

    


    //CRM MANAGER MENU OPTIONS
    private static final int DECOMISSION_FIGURE_OPTION = 1;
    private static final int LIST_SHOW_REQUESTS_MANAGER_OPTION = 2;
    private static final int CONFIGURATION_SHOW_PROPOSAL_TEMPLATES = 3;
    private static final int GENERATEANDVALIDATEDOCUMENT = 4;


    //DRONE TECH
    private static final int CREATE_DRONE_MODEL_OPTION = 1;
    private static final int CREATE_DRONE_OPTION = 2;
    private static final int LIST_DRONES_OPTION = 3;
    private static final int REMOVE_DRONE_OPTION = 4;
    private static final int REGISTER_PROGRAMMING_LANGUAGE = 5;
    private static final int VALIDATE_PROGRAMMING_LANGUAGE = 6;
    private static final int VALIDATE_DSL_OPTION = 7;
    private static final int ADD_MAINTENANCE_TYPE_OPTION = 8;
    private static final int LIST_MAINTENANCE_TYPE_OPTION = 9;
    private static final int EDIT_MAINTENANCE_TYPE_OPTION = 10;
    private static final int SIMULATOR_MENU_OPTION = 11;
    private static final int LIST_MAINT_HISTORY_OPTION = 12;
    private static final int ADD_MAINT_RECORD_OPTION = 13;
    private static final int REGISTER_USAGE_OPTION = 14;
    private static final int LIST_PREVENTIVE_MAINT_OPTION = 15;
    private static final int GENERATE_SHOW=16;
    private static final int TEST_SHOW = 17;

    //SHOW DESIGNER
    private static final int CREATE_FIGURE_OPTION = 1;
    private static final int ADD_FIGURE_CATEGORY_OPTION = 2;
    private static final int EDIT_FIGURE_CATEGORY_OPTION = 3;
    private static final int LIST_FIGURE_CATEGORY_OPTION = 4;
    private static final int TOGGLE_ACTIVATION_CATEGORY_OPTION = 5;    



    // MAIN MENU
    private static final int MY_USER_OPTION = 1;


    private static final String SEPARATOR_LABEL = "--------------";

    private static final String RETURN_LABEL = BLUE + "Return " + RESET;



    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    @Override
    public boolean show() {
        drawFormTitle();
        return doShow();
    }

    /**
     * @return true if the user selected the exit option
     */
    @Override
    public boolean doShow() {
        final Menu menu = buildMainMenu();
        final MenuRenderer renderer;
        if (Application.settings().isMenuLayoutHorizontal()) {
            renderer = new HorizontalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        } else {
            renderer = new VerticalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        }
        return renderer.render();
    }

    @Override
    public String headline() {

        return authz.session().map(s -> CYAN + "Base [ @" + s.authenticatedUser().identity() + " ]" + RESET)
                .orElse(PURPLE + "Base [ ==Anonymous== ]" + RESET);
    }

    private Menu buildMainMenu() {
        final Menu mainMenu = new Menu();

        final Menu myUserMenu = new MyUserMenu(Roles.nonUserValues());
        mainMenu.addSubMenu(MY_USER_OPTION, myUserMenu);

        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
        }


        int i = 1;
        if (authz.isAuthenticatedUserAuthorizedTo(Roles.ADMIN)) {
            final Menu Admin = buildAdminSettingsMenu();
            i++;
            mainMenu.addSubMenu(i,Admin);
            mainMenu.addItem(MenuItem.separator(SEPARATOR));
        }
        if (authz.isAuthenticatedUserAuthorizedTo(Roles.CRM_COLLABORATOR)){
            final Menu Collaborator = buildCRMCollaboratorMenu();
            i++;
            mainMenu.addSubMenu(i,Collaborator);
            mainMenu.addItem(MenuItem.separator(SEPARATOR));
        }

        if (authz.isAuthenticatedUserAuthorizedTo(Roles.CRM_MANAGER)){
            final Menu Manager = buildCRMManagerMenu();
            i++;
            mainMenu.addSubMenu(i,Manager);
            mainMenu.addItem(MenuItem.separator(SEPARATOR));
        }
        if (authz.isAuthenticatedUserAuthorizedTo(Roles.DRONE_TECH)){
            final Menu DroneTech = buildDroneTechMenu();
            i++;
            mainMenu.addSubMenu(i,DroneTech);
            mainMenu.addItem(MenuItem.separator(SEPARATOR));
        }

        if (authz.isAuthenticatedUserAuthorizedTo(Roles.SHOW_DESIGNER)){
            final Menu Designer = buildDesignerMenu();
            i++;
            mainMenu.addSubMenu(i,Designer);
            mainMenu.addItem(MenuItem.separator(SEPARATOR));
        }


        if (!Application.settings().isMenuLayoutHorizontal()) {
            mainMenu.addItem(MenuItem.separator(SEPARATOR_LABEL));
        }

        mainMenu.addItem(EXIT_OPTION, RED + "Exit" + RESET, new ExitWithMessageAction(STRONGGREEN + "\nGoodbye!" + RESET));

        return mainMenu;
    }

    private Menu buildDesignerMenu() {
        final Menu menu = new Menu(YELLOW + "SHOW DESIGNER Menu >" + RESET);

        menu.addItem(CREATE_FIGURE_OPTION, YELLOW + "Create Figure" + RESET, new CreateFigureAction());
        menu.addItem(ADD_FIGURE_CATEGORY_OPTION, YELLOW + "Add Figure Category" + RESET, new AddFigureCategoryAction());
        menu.addItem(EDIT_FIGURE_CATEGORY_OPTION, YELLOW + "Edit Figure Category" + RESET, new EditFigureCategoryAction());
        menu.addItem(LIST_FIGURE_CATEGORY_OPTION, YELLOW + "List Figure Categories" + RESET, new ListFigureCategoryAction());
        menu.addItem(TOGGLE_ACTIVATION_CATEGORY_OPTION, YELLOW + "Activate or Inactivate Figure Category" + RESET, new ToggleActivationFigureCategoryAction());        
        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);

        return menu;
    }

    private Menu buildCRMManagerMenu() {
        final Menu menu = new Menu(YELLOW + "CRM MANAGER Menu >" + RESET);
        menu.addItem(DECOMISSION_FIGURE_OPTION, RED + "Decommission Figure" + RESET, new DecommissionFigureAction());
        menu.addItem(LIST_SHOW_REQUESTS_MANAGER_OPTION, RED + "List Show Requests" + RESET, new ShowUiAction(new ListShowRequestsUI()));
        menu.addItem(CONFIGURATION_SHOW_PROPOSAL_TEMPLATES, RED + "Configure Show Proposal Templates" + RESET, new ConfigureTemplateAction());
        menu.addItem(GENERATEANDVALIDATEDOCUMENT, "Generate and Validate the document", new GenerateAndValidateDocumentAction());
        menu.addItem(EXIT_OPTION,RETURN_LABEL,Actions.SUCCESS);

        return menu;
    }

    private Menu buildDroneTechMenu() {
        final Menu menu = new Menu(YELLOW + "Drone Tech Menu" + RESET);
        menu.addItem(CREATE_DRONE_MODEL_OPTION, RED + "Create drone model" + RESET, new CreateDroneModelAction());
        menu.addItem(CREATE_DRONE_OPTION, RED + "Add drone to inventory"+ RESET, new AddDroneToInventoryAction());
        menu.addItem(LIST_DRONES_OPTION, RED + "List drones from inventory"+ RESET, new ListDronesFromInventoryAction());
        menu.addItem(REMOVE_DRONE_OPTION,RED + "Remove drone from inventory"+ RESET, new RemoveDroneFromInventoryAction());
        menu.addItem(REGISTER_PROGRAMMING_LANGUAGE, YELLOW + "Register Programming Language" + RESET, new ShowUiAction(new RegisterProgrammingLanguageUI()));
        menu.addItem(VALIDATE_PROGRAMMING_LANGUAGE, YELLOW + "Validate Programming Language" + RESET, new ShowUiAction(new ValidateProgrammingLanguageUI()));
        menu.addItem(VALIDATE_DSL_OPTION, GREEN + "Validate DSL" + RESET, new ShowUiAction(new ValidateDSLUI()));
        menu.addItem(ADD_MAINTENANCE_TYPE_OPTION, GREEN + "Add Maintenance Type" + RESET, new AddMaintenanceTypeAction());
        menu.addItem(LIST_MAINTENANCE_TYPE_OPTION, GREEN + "List Maintenance Type" + RESET,  new ListMaintenanceTypeAction());
        menu.addItem(EDIT_MAINTENANCE_TYPE_OPTION, GREEN + "Edit Maintenance Type" + RESET,  new EditMaintenanceTypeAction());
        menu.addItem(SIMULATOR_MENU_OPTION, RED + "Simulator Menu" + RESET, () -> {
            System.out.println("Not implemented yet");
            return false;
        });
        menu.addItem(LIST_MAINT_HISTORY_OPTION,
                     YELLOW + "List Drone Maintenance History" + RESET,
                     new ShowUiAction(new ListDroneMaintenanceHistoryUI()));
        menu.addItem(ADD_MAINT_RECORD_OPTION,
                     YELLOW + "Add Drone Maintenance Record" + RESET,
                     new ShowUiAction(new AddDroneMaintenanceRecordUI()));
        menu.addItem(REGISTER_USAGE_OPTION,
                     YELLOW + "Register Drone Usage Time" + RESET,
                     new ShowUiAction(new RegisterUsageTimeUI()));
        menu.addItem(LIST_PREVENTIVE_MAINT_OPTION,
                     YELLOW + "List Drones Needing Preventive Maintenance" + RESET,
                     new ShowUiAction(new ListPreventiveMaintenanceUI()));
        menu.addItem(GENERATE_SHOW, GREEN + "Generate Show from DSL files" + RESET, new GenerateShowAction());
        menu.addItem(TEST_SHOW, GREEN + "Test Show Proposal "  + RESET, new TestShowProposalAction());
        menu.addItem(EXIT_OPTION,RETURN_LABEL,Actions.SUCCESS);

        return menu;
    }

    private Menu buildCRMCollaboratorMenu() {
        final Menu menu = new Menu(YELLOW + "CRM Collaborator Menu >" + RESET);
        menu.addItem(REGISTER_CUSTOMER_OPTION, YELLOW + "Add Customer" + RESET, new AddCustomerAction());
        menu.addItem(LIST_CUSTOMERS_OPTION, YELLOW + "List Customers" + RESET, new ListCustomersAction());
        menu.addItem(DEACTIVATE_CUSTOMER_OPTION, YELLOW + "Deactivate Customer" + RESET, new DeactivateCustomerAction());
        menu.addItem(ACTIVATE_CUSTOMER_OPTION, YELLOW + "Activate Customer" + RESET, new ActivateCustomerAction());
        
        menu.addItem(ADD_CUSTOMER_REPRESENTATIVE, YELLOW + "Add Customer Representative" + RESET, new AddCustomerRepresentativeAction());
        menu.addItem(LIST_CUSTOMER_REPRESENTATIVES, YELLOW + "List Customer Representatives" + RESET, new ShowUiAction(new ListCustomerRepresentativesUI()));
        menu.addItem(EDIT_CUSTOMER_REPRESENTATIVE,   YELLOW + "Edit Customer Representative" + RESET,       new EditCustomerRepresentativeAction());
        menu.addItem(DISABLE_CUSTOMER_REPRESENTATIVE,YELLOW + "Disable Customer Representative" + RESET,new DisableCustomerRepresentativeAction());

        menu.addItem(SEARCH_FIGURE_CATALOG_OPTION, YELLOW + "Search Figure Catalog" + RESET, new SearchFigureAction());
        menu.addItem(EDIT_SHOW_REQUESTS_OPTION, YELLOW + "Edit Show Requests" + RESET, new ShowUiAction(new EditShowRequestsUI()));
        menu.addItem(LIST_SHOW_REQUESTS_OPTION, YELLOW + "List Show Requests" + RESET, new ShowUiAction(new ListShowRequestsUI()));
        menu.addItem(CREATE_SHOW_REQUEST_OPTION, YELLOW + "Register Show Request"+ RESET, new ShowUiAction(new CreateShowRequestUI()));
        menu.addItem(LIST_PUBLIC_FIGURES, YELLOW + "List Public Figures"+ RESET, new ShowUiAction(new ListPublicFiguresUI()));

        //US310
        menu.addItem(CREATE_SHOW_PROPOSAL, RED + "Add Show Proposal" + RESET, new CreateShowProposalAction());
        //US315
        menu.addItem(ADD_VIDEO_TO_PROPOSAL, RED + "Add Video To Show Proposal" + RESET, new AddVideoToProposalAction());
        //US312
        menu.addItem(ADD_FIGURE_SHOW_PROPOSAL_OPTION,
                     RED + "Add Figure to Show Proposal" + RESET,
                     new ShowUiAction(new AddFigureToProposalUI()));

        menu.addItem(SEND_PROPOSAL, RED + "Send Proposal to Customer" + RESET, new SendProposalToCustomerAction());

        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }


    private Menu buildAdminSettingsMenu() {
        final Menu menu = new Menu(YELLOW + "Settings >" + RESET);
        menu.addItem(ADD_USER_OPTION, BLUE + "Add User" + RESET, new AddUserUI()::show);
        menu.addItem(LIST_USERS_OPTION, BLUE + "List Users" + RESET, new ListUsersAction());
        menu.addItem(DEACTIVATE_USER_OPTION, BLUE + "Deactivate User" + RESET, new DeactivateUserAction());
        menu.addItem(ACTIVATE_USER_OPTION,BLUE+ "Activate User"+ RESET, new ActivateUserAction());
        menu.addItem(EXIT_OPTION, RETURN_LABEL, Actions.SUCCESS);
        return menu;
    }
}

package presentation.figure.ui;

import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.figure.application.ListPublicFiguresController;
import shodrone.base.figure.dto.FigureDTO;

import static presentation.utils.Utils.*;

public class ListPublicFiguresUI extends AbstractUI {


    private final ListPublicFiguresController controller;

    public ListPublicFiguresUI() {
        this.controller = new ListPublicFiguresController();
    }

    @Override
    public boolean doShow() {

        final Iterable<FigureDTO> figures = this.controller.listPublicFigures();
        displayFigures(figures);

        if (!figures.iterator().hasNext()) {
            System.out.println("⚠️ No public figures found!");
            return false;
        }
        return true;
    }

    @Override
    public String headline() {
        return "List Public Figures";
    }

    public void displayFigures(Iterable<FigureDTO> figures) {
        System.out.println(PURPLE + "\n ─────── Public and Active Figures ─────── \n" + RESET);
        for (FigureDTO dto : figures) {
            System.out.println( "Figure " + GREEN + dto.figureCode() + RESET);
            System.out.println("Version: " + dto.version());
            System.out.println("Description: " + dto.description());
            System.out.println("Category: " + dto.category());
            System.out.println("Keywords: " + dto.keywords());
            System.out.println("Created at: " + dto.creationDate() + " by " + dto.creator());
            System.out.println("\n﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌\n");
        }
    }
}

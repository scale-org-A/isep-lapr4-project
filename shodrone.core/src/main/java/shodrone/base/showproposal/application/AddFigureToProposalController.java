// File: shodrone/base/showproposal/application/AddFigureToProposalController.java
package shodrone.base.showproposal.application;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import shodrone.base.figure.domain.DSLParsingService;
import shodrone.base.figure.domain.Figure;
import shodrone.base.showproposal.domain.DroneMapping;
import shodrone.base.showproposal.domain.ShowProposal;

public class AddFigureToProposalController {

    private final AddFigureToProposalService service = new AddFigureToProposalService();

    public Iterable<Figure> getActiveFigures() {
        return service.listActiveFigures();
    }

    public List<String> extractDroneTypes(final Figure figure) {
        return DSLParsingService.extractDroneTypes(figure.getDslCode());
    }

    public Iterable<ShowProposal> getAllShowProposals() {
        return service.listShowProposals();
    }

    /**
     * Constrói o mapping e devolve a proposta atualizada.
     */
    public ShowProposal addFigureToShowProposal(final ShowProposal proposal,
                                                final Figure figure,
                                                final Map<String,Integer> typeToQty,
                                                final Map<String,shodrone.base.dronemodel.domain.DroneModel> typeToModel,
                                                final int position) {
        Map<Figure,List<DroneMapping>> map = new HashMap<>();
        List<DroneMapping> list = new ArrayList<>();
        for (String type : typeToQty.keySet()) {
            list.add(new DroneMapping(type, typeToQty.get(type), typeToModel.get(type)));
        }
        map.put(figure, list);
        return service.addFigureToProposal(proposal, map, position);
    }
}

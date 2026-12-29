package lapr4.shodrone.figure.application;

import shodrone.base.figure.domain.Figure;

import java.util.List;

public interface FigureService {
    
    Figure createFigure(
        String name,
        String description,
        String designationCode,
        String categoryId
    );

    List<Figure> getAllFigures();

    List<Figure> getActiveFigures();

    List<Figure> getFiguresByCode(String code);

    boolean decommissionFigure(String code, int version);
}

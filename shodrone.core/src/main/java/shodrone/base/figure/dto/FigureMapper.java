package shodrone.base.figure.dto;

import shodrone.base.figure.domain.Figure;
import shodrone.base.figure.domain.Keyword;

import java.util.stream.Collectors;

public class FigureMapper {

    public static FigureDTO toDTO(Figure figure) {
        String customerName = null;
        if (figure.getExclusivityClause() != null && figure.getExclusivityClause().getCustomer() != null) {
            customerName = figure.getExclusivityClause().getCustomer().getCustomerName().toString();
        }

        return new FigureDTO(
                figure.getFigureCode().getFigureCode(),
                figure.getDescription().getDescription(),
                figure.getCategory().name().name(),
                figure.getVersion().getVersion(),
                figure.getKeywords()
                        .stream()
                        .map(Keyword::toString)
                        .collect(Collectors.toSet()),
                figure.getCreationDate().toString(),
                customerName,
                figure.getCreator().username().toString()
        );
    }
}

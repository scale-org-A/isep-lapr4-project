package shodrone.base.figure.dto;


import java.util.Set;

public record FigureDTO(
        String figureCode,
        String description,
        String category,
        Integer version,
        Set<String> keywords,
        String creationDate,
        String customerName,
        String creator
) {
}


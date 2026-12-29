package presentation.figurecategory;

import shodrone.base.figurecategory.dto.FigureCategoryDTO;
import eapli.framework.visitor.Visitor;

import java.time.format.DateTimeFormatter;

@SuppressWarnings("squid:S106")
public class FigureCategoryDTOPrinter implements Visitor<FigureCategoryDTO> {

    private static final DateTimeFormatter FMT = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Override
    public void visit(final FigureCategoryDTO dto) {
        System.out.printf(
            "%-20s  %-40s  %-6s  %-16s  %-16s%n",
            dto.name,
            dto.description,
            dto.active ? "ACTIVE" : "INACTIVE",
            FMT.format(dto.createdAt),
            FMT.format(dto.lastModified)
        );
    }
}

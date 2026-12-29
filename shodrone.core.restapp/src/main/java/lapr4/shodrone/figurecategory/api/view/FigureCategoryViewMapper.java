package lapr4.shodrone.figurecategory.api.view;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import shodrone.base.figurecategory.domain.FigureCategory;


/**
 * Mapper manual de FigureCategory para FigureCategoryView
 */
@Component
public class FigureCategoryViewMapper {

    /**
     * Converte uma única entidade FigureCategory em FigureCategoryView.
     */
    public FigureCategoryView toView(FigureCategory fc) {
        FigureCategoryView v = new FigureCategoryView();
        v.setName(fc.name().name());
        v.setDescription(fc.description().description());
        v.setActive(fc.isActive());
        v.setCreatedAt(fc.createdAt());
        v.setLastModified(fc.lastModified());
        return v;
    }

    /**
     * Converte uma coleção de entidades FigureCategory em lista de FigureCategoryView.
     */
    public List<FigureCategoryView> toView(Iterable<FigureCategory> fcs) {
        List<FigureCategoryView> list = new ArrayList<>();
        for (FigureCategory fc : fcs) {
            list.add(toView(fc));
        }
        return list;
    }
}

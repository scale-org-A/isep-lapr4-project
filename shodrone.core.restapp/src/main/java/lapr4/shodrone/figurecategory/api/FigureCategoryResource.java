package lapr4.shodrone.figurecategory.api;

import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lapr4.shodrone.figurecategory.application.AddFigureCategoryRequest;
import lapr4.shodrone.figurecategory.application.EditFigureCategoryRequest;
import lapr4.shodrone.figurecategory.application.FigureCategoryService;
import lapr4.shodrone.figurecategory.api.view.FigureCategoryView;
import lapr4.shodrone.figurecategory.api.view.FigureCategoryViewMapper;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/figurecategories")
public class FigureCategoryResource {

    private final FigureCategoryService service;
    private final FigureCategoryViewMapper viewMapper; 


    // O Spring irá injetar a implementação (FigureCategoryServiceImpl) aqui
    public FigureCategoryResource(FigureCategoryService service, FigureCategoryViewMapper viewMapper) {
        this.service = service;
        this.viewMapper = viewMapper;
    }

    /**
     * GET /api/figurecategories
     * Devolve a lista de DTOs de categorias ativas, vindos do módulo base.
     */
    @GetMapping
    public Iterable<FigureCategoryDTO> findAll() {
        return service.findAll();
    }

    /**
     * POST /api/figurecategories
     * Cria uma nova categoria a partir de AddFigureCategoryRequest.
     */
    @PostMapping
    public ResponseEntity<FigureCategoryView> create(@RequestBody AddFigureCategoryRequest req)
            throws URISyntaxException {
        FigureCategory created = service.create(req);
        URI uri = new URI(String.format("/api/figurecategories/%s", created.name().name()));
        FigureCategoryView view = viewMapper.toView(created);
        return ResponseEntity.created(uri).body(view);
    }


     /**
     * PATCH /api/figurecategories/{name}
     * Edita apenas a descrição de uma categoria existente.
     */
    @PatchMapping("/{name}")
    public ResponseEntity<FigureCategoryView> patchDescription(
            @PathVariable("name") String name,
            @RequestBody EditFigureCategoryRequest body
    ) {
        // Usa o getter exato que colocamos em EditFigureCategoryRequest:
        String newDesc = body.getNewDescription();
        // Monta um novo request para a camada de serviço:
        EditFigureCategoryRequest req = new EditFigureCategoryRequest(name, newDesc);

        FigureCategory updated = service.editDescription(req);
        FigureCategoryView view = viewMapper.toView(updated);
        return ResponseEntity.ok(view);
    }

    /**
     * PATCH /api/figurecategories/{name}/toggle
     * Alterna entre ativo e inativo.
     */
    @PatchMapping("/{name}/toggle")
    public ResponseEntity<FigureCategoryDTO> toggleStatus(@PathVariable("name") String name) {
        FigureCategoryDTO updatedDto = service.toggleActivation(name);
        return ResponseEntity.ok(updatedDto);
    }

}

package lapr4.shodrone.figurecategory.api.view;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Representação de uma FigureCategory.
 */
@Schema(description = "Representação de uma FigureCategory")
public class FigureCategoryView {

    @Schema(description = "Nome identificador (business key)")
    private String name;

    @Schema(description = "Descrição obrigatória")
    private String description;

    @Schema(description = "Se está ativa")
    private boolean active;

    @Schema(description = "Data de criação")
    private LocalDateTime createdAt;

    @Schema(description = "Última modificação")
    private LocalDateTime lastModified;

    public FigureCategoryView() {
        // Construtor vazio para frameworks
    }

    public FigureCategoryView(String name, String description, boolean active,
                              LocalDateTime createdAt, LocalDateTime lastModified) {
        this.name = name;
        this.description = description;
        this.active = active;
        this.createdAt = createdAt;
        this.lastModified = lastModified;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    public void setLastModified(LocalDateTime lastModified) {
        this.lastModified = lastModified;
    }
}

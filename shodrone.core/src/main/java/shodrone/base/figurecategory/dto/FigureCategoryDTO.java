package shodrone.base.figurecategory.dto;

import java.time.LocalDateTime;

public class FigureCategoryDTO {
    public final String name;
    public final String description;
    public final boolean active;
    public final LocalDateTime createdAt;
    public final LocalDateTime lastModified;

    public FigureCategoryDTO(String name, String description, boolean active,
                             LocalDateTime createdAt, LocalDateTime lastModified) {
        this.name = name;
        this.description = description;
        this.active = active;
        this.createdAt = createdAt;
        this.lastModified = lastModified;
    }
}

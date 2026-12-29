/*
 * Testes unitários para a classe FigureCategory.
 *
 * Estes testes verificam:
 * - os métodos de acesso (acessores) para nome e descrição;
 * - o estado ativo por omissão e a validade dos carimbos de data/hora;
 * - a ativação e desativação da categoria, assegurando que o timestamp é atualizado;
 * - a edição da descrição, garantindo atualização de timestamp.
 */
package shodrone.base.figurecategory.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class FigureCategoryTest {

    /**
     * Assegura que name() e description() devolvem os valores esperados.
     */
    @Test
    void ensureNameAndDescriptionAccessors() {
        FigureCategory cat = new FigureCategory("Animals", "Types of animals");
        assertEquals(FigureCategoryName.valueOf("Animals"), cat.name(),
            "O nome deve corresponder ao valor inserido");
        assertEquals("Types of animals", cat.description().description(),
            "A descrição deve corresponder ao valor inserido");
    }

    /**
     * Assegura que nova categoria está ativa por defeito e que createdAt e lastModified são válidos.
     */
    @Test
    void ensureDefaultActiveAndTimestamps() {
        FigureCategory cat = new FigureCategory("Plants", "Types of plants");
        assertTrue(cat.isActive(), "A nova categoria deve estar ativa por defeito");
        LocalDateTime created = cat.createdAt();
        LocalDateTime modified = cat.lastModified();
        assertNotNull(created, "createdAt não deve ser nulo");
        assertNotNull(modified, "lastModified não deve ser nulo");
        assertTrue(!modified.isBefore(created),
            "lastModified deve ser igual ou posterior a createdAt");
    }

    /**
     * Assegura que inactivate() e activate() atualizam o estado e o timestamp.
     */
    @Test
    void ensureActivateAndInactivateUpdateStateAndTimestamp() throws InterruptedException {
        FigureCategory cat = new FigureCategory("Objects", "Different objects");
        assertTrue(cat.isActive(), "Deve estar ativo inicialmente");
        LocalDateTime orig = cat.lastModified();

        Thread.sleep(1);
        cat.inactivate();
        assertFalse(cat.isActive(), "Deve estar inativo após inactivate()");
        LocalDateTime afterInactivate = cat.lastModified();
        assertTrue(afterInactivate.isAfter(orig),
            "lastModified deve ser atualizado em inactivate()");

        Thread.sleep(1);
        cat.activate();
        assertTrue(cat.isActive(), "Deve estar ativo após activate()");
        LocalDateTime afterActivate = cat.lastModified();
        assertTrue(afterActivate.isAfter(afterInactivate),
            "lastModified deve ser atualizado em activate()");
    }

    /**
     * Assegura que editDescription atualiza a descrição e o timestamp.
     */
    @Test
    void ensureEditDescriptionUpdatesDescriptionAndTimestamp() throws InterruptedException {
        FigureCategory cat = new FigureCategory("Buildings", "Static structures");
        LocalDateTime before = cat.lastModified();

        Thread.sleep(1);
        cat.editDescription("Dynamic structures");

        assertEquals("Dynamic structures", cat.description().description(),
            "Descrição deve ser atualizada");
        LocalDateTime after = cat.lastModified();
        assertTrue(after.isAfter(before),
            "lastModified deve ser atualizado em editDescription()");
    }
}
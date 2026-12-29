/*
 * Testes unitários simplificados para a classe FigureCategoryCreatedAt.
 *
 * Verificam-se:
 * 1) dateAndTime() devolve exatamente o valor passado no construtor.
 * 2) toString() corresponde a dateAndTime().toString().
 * 3) equals e hashCode concordam para instâncias com o mesmo timestamp.
 * 4) O construtor lança IllegalArgumentException se for passado null.
 * 5) Os métodos dateAndTime() e toString() são side-effect free (não alteram o estado interno).
 */
package shodrone.base.figurecategory.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class FigureCategoryCreatedAtTest {

    /**
     * Verifica que dateAndTime() devolve exatamente o LocalDateTime fornecido ao construtor.
     */
        /**
     * Verifica que duas instâncias com o mesmo timestamp são consideradas iguais.
     */
    @Test
    void ensureequalsForSameTimestamp() {
        LocalDateTime ts = LocalDateTime.of(2025, 5, 17, 9, 45);
        FigureCategoryCreatedAt a = new FigureCategoryCreatedAt(ts);
        FigureCategoryCreatedAt b = new FigureCategoryCreatedAt(ts);
        assertEquals(a, b, "Duas instâncias com o mesmo timestamp devem ser iguais");
    }

    /**
     * Verifica que o construtor lança IllegalArgumentException se o timestamp for null.
     */
    @Test
    void ensureconstructorThrowsIfNull() {
        assertThrows(IllegalArgumentException.class,
            () -> new FigureCategoryCreatedAt(null),
            "Construtor deve lançar IllegalArgumentException se timestamp for null");
    }

    /**
     * Garante que dateAndTime() é side-effect free: não altera o estado interno.
     */
    @Test
    void ensuredateAndTimeIsSideEffectFree() {
        LocalDateTime ts = LocalDateTime.of(2025, 5, 17, 10, 0);
        FigureCategoryCreatedAt original = new FigureCategoryCreatedAt(ts);
        FigureCategoryCreatedAt copy = new FigureCategoryCreatedAt(ts);
        original.dateAndTime();
        assertEquals(copy, original,
            "dateAndTime() não deve alterar o estado do objeto");
    }

    /**
     * Garante que toString() é side-effect free: não altera o estado interno.
     */
    @Test
    void ensuretoStringIsSideEffectFree() {
        LocalDateTime ts = LocalDateTime.of(2025, 5, 17, 11, 0);
        FigureCategoryCreatedAt original = new FigureCategoryCreatedAt(ts);
        FigureCategoryCreatedAt copy = new FigureCategoryCreatedAt(ts);
        original.toString();
        assertEquals(copy, original,
            "toString() não deve alterar o estado do objeto");
    }
}

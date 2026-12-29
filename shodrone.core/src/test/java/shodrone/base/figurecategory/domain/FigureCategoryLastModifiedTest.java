/*
 * Testes unitários para a classe FigureCategoryLastModified.
 *
 * Verificam-se:
 * 1) dateAndTime() devolve exatamente o valor passado no construtor.
 * 2) toString() corresponde a dateAndTime().toString().
 * 3) equals() considera igual para instâncias com o mesmo timestamp.
 * 4) O construtor lança IllegalArgumentException se for passado null.
 * 5) Os métodos dateAndTime() e toString() são side-effect free (não alteram o estado interno).
 */
package shodrone.base.figurecategory.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class FigureCategoryLastModifiedTest {

    /**
     * Verifica que dateAndTime() devolve exatamente o LocalDateTime fornecido ao construtor.
     */
    @Test
    void ensureDateAndTimeReturnsConstructorValue() {
        LocalDateTime ts = LocalDateTime.of(2025, 5, 17, 15, 0);
        FigureCategoryLastModified lm = new FigureCategoryLastModified(ts);
        assertEquals(ts, lm.dateAndTime(),
            "dateAndTime() deve devolver exatamente o timestamp fornecido");
    }

    /**
     * Verifica que toString() retorna a mesma string que dateAndTime().toString().
     */
    @Test
    void ensuretoStringMatchesDateAndTime() {
        LocalDateTime ts = LocalDateTime.of(2025, 5, 17, 16, 30, 45);
        FigureCategoryLastModified lm = new FigureCategoryLastModified(ts);
        assertEquals(ts.toString(), lm.toString(),
            "toString() deve corresponder a dateAndTime().toString()");
    }

    /**
     * Verifica que equals() devolve true para duas instâncias com o mesmo timestamp.
     */
    @Test
    void ensureEqualsForSameTimestamp() {
        LocalDateTime ts = LocalDateTime.of(2025, 5, 17, 17, 15);
        FigureCategoryLastModified a = new FigureCategoryLastModified(ts);
        FigureCategoryLastModified b = new FigureCategoryLastModified(ts);
        assertEquals(a, b,
            "Duas instâncias com o mesmo timestamp devem ser consideradas iguais");
    }

    /**
     * Verifica que o construtor lança IllegalArgumentException se o timestamp for null.
     */
    @Test
    void ensureconstructorThrowsIfNull() {
        assertThrows(IllegalArgumentException.class,
            () -> new FigureCategoryLastModified(null),
            "Construtor deve lançar IllegalArgumentException se timestamp for null");
    }

    /**
     * Garante que dateAndTime() é side-effect free: não altera o estado interno.
     */
    @Test
    void ensuredateAndTimeIsSideEffectFree() {
        LocalDateTime ts = LocalDateTime.now();
        FigureCategoryLastModified original = new FigureCategoryLastModified(ts);
        FigureCategoryLastModified copy = new FigureCategoryLastModified(ts);
        original.dateAndTime();
        assertEquals(copy, original,
            "dateAndTime() não deve alterar o estado do objeto");
    }

    /**
     * Garante que toString() é side-effect free: não altera o estado interno.
     */
    @Test
    void ensuretoStringIsSideEffectFree() {
        LocalDateTime ts = LocalDateTime.now();
        FigureCategoryLastModified original = new FigureCategoryLastModified(ts);
        FigureCategoryLastModified copy = new FigureCategoryLastModified(ts);
        original.toString();
        assertEquals(copy, original,
            "toString() não deve alterar o estado do objeto");
    }
}

/*
 * Testes unitários para a classe FigureCategoryDescription.
 *
 * Verificam-se:
 * 1) description() devolve exatamente o valor passado no construtor.
 * 2) toString() corresponde a description().
 * 3) equals e hashCode concordam para instâncias com a mesma descrição.
 * 4) O construtor lança IllegalArgumentException se for passado null ou string vazia.
 * 5) Os métodos description() e toString() são side-effect free (não alteram o estado interno).
 */
package shodrone.base.figurecategory.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class FigureCategoryDescriptionTest {

    /**
     * Verifica que description() devolve exatamente a string fornecida ao construtor.
     */
    @Test
    void ensuredescriptionReturnsConstructorValue() {
        String desc = "Descrição válida";
        FigureCategoryDescription d = new FigureCategoryDescription(desc);
        assertEquals(desc, d.description(),
            "description() deve devolver exatamente o valor fornecido");
    }

    /**
     * Verifica que toString() retorna exatamente o mesmo que description().
     */
    @Test
    void ensuretoStringMatchesDescription() {
        String desc = "Outra descrição";
        FigureCategoryDescription d = new FigureCategoryDescription(desc);
        assertEquals(d.description(), d.toString(),
            "toString() deve corresponder a description()");
    }

    /**
     * Assegura que duas instâncias com a mesma descrição são iguais e têm hashCode idêntico.
     */
    @Test
    void ensureequalsAndHashCodeForSameDescription() {
        String desc = "Categoria X";
        FigureCategoryDescription a = new FigureCategoryDescription(desc);
        FigureCategoryDescription b = new FigureCategoryDescription(desc);
        assertEquals(a, b, "Duas instâncias com a mesma descrição devem ser iguais");
        assertEquals(a.hashCode(), b.hashCode(),
            "hashCode() deve ser igual para objetos com valor igual");
    }

    /**
     * Verifica que o construtor lança IllegalArgumentException se a descrição for null.
     */
    @Test
    void ensureconstructorThrowsIfNull() {
        assertThrows(IllegalArgumentException.class,
            () -> new FigureCategoryDescription(null),
            "Construtor deve lançar IllegalArgumentException se descrição for null");
    }

    /**
     * Verifica que o construtor lança IllegalArgumentException se a descrição for vazia ou só espaços.
     */
    @Test
    void ensureconstructorThrowsIfEmpty() {
        assertThrows(IllegalArgumentException.class,
            () -> new FigureCategoryDescription("  "),
            "Construtor deve lançar IllegalArgumentException se descrição estiver vazia");
    }

    /**
     * Garante que description() é side-effect free: invocá-lo não altera o estado.
     */
    @Test
    void ensuredescriptionIsSideEffectFree() {
        String desc = "Teste side-effect";
        FigureCategoryDescription original = new FigureCategoryDescription(desc);
        FigureCategoryDescription copy = new FigureCategoryDescription(desc);
        original.description();
        assertEquals(copy, original,
            "description() não deve alterar o estado do objeto");
    }

    /**
     * Garante que toString() é side-effect free: invocá-lo não altera o estado.
     */
    @Test
    void ensuretoStringIsSideEffectFree() {
        String desc = "Teste side-effect";
        FigureCategoryDescription original = new FigureCategoryDescription(desc);
        FigureCategoryDescription copy = new FigureCategoryDescription(desc);
        original.toString();
        assertEquals(copy, original,
            "toString() não deve alterar o estado do objeto");
    }
}

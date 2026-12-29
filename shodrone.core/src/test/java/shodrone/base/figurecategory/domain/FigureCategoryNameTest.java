/*
 * Testes unitários para a classe FigureCategoryName.
 *
 * Verificam-se:
 * 1) name() devolve o valor em uppercase e sem espaços em branco nas extremidades.
 * 2) toString() corresponde ao resultado de name().
 * 3) equals() considera iguais instâncias com o mesmo nome.
 * 4) compareTo() ordena corretamente em ordem alfabética.
 * 5) O construtor lança NullPointerException se o nome for null.
 * 6) O construtor lança IllegalArgumentException se o nome for vazio ou apenas espaços.
 * 7) O construtor lança IllegalArgumentException se o nome contiver caracteres inválidos.
 * 8) O construtor lança IllegalArgumentException se o nome exceder 100 caracteres.
 * 9) name() é side-effect free: invocar não altera o estado interno.
 */
package shodrone.base.figurecategory.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FigureCategoryNameTest {

    /**
     * Assegura que name() devolve uppercase e sem espaços nas extremidades.
     */
    @Test
    void ensureNameIsUpperCaseAndTrimmed() {
        FigureCategoryName fc = new FigureCategoryName("  exemploDeNome  ");
        assertEquals("EXEMPLODENOME", fc.name(),
            "name() deve devolver o texto em uppercase e trimmed");
    }

    /**
     * Assegura que toString() corresponde ao resultado de name().
     */
    @Test
    void ensureToStringMatchesName() {
        FigureCategoryName fc = new FigureCategoryName("Teste");
        assertEquals(fc.name(), fc.toString(),
            "toString() deve corresponder a name()");
    }

    /**
     * Assegura que equals() devolve true para instâncias com o mesmo nome.
     */
    @Test
    void ensureEqualsForSameName() {
        FigureCategoryName a = new FigureCategoryName("Nome");
        FigureCategoryName b = new FigureCategoryName("Nome");
        assertEquals(a, b,
            "Duas instâncias com o mesmo nome devem ser iguais");
    }

    /**
     * Assegura que compareTo() ordena alfabeticamente.
     */
    @Test
    void ensureCompareToAlphabeticalOrder() {
        FigureCategoryName a = new FigureCategoryName("Alpha");
        FigureCategoryName b = new FigureCategoryName("Beta");
        assertTrue(a.compareTo(b) < 0,
            "Alpha deve vir antes de Beta");
        assertTrue(b.compareTo(a) > 0,
            "Beta deve vir depois de Alpha");
    }

    /**
     * Assegura que o construtor lança NullPointerException se o nome for null.
     */
    @Test
    void ensureConstructorThrowsIfNull() {
        assertThrows(NullPointerException.class,
            () -> new FigureCategoryName(null),
            "Construtor deve lançar NullPointerException se o nome for null");
    }

    /**
     * Assegura que o construtor lança IllegalArgumentException se o nome for vazio ou só espaços.
     */
    @Test
    void ensureConstructorThrowsIfEmpty() {
        assertThrows(IllegalArgumentException.class,
            () -> new FigureCategoryName("   "),
            "Construtor deve lançar IllegalArgumentException se o nome for vazio");
    }

    /**
     * Assegura que o construtor lança IllegalArgumentException para caracteres inválidos.
     */
    @Test
    void ensureConstructorThrowsIfInvalidCharacters() {
        assertThrows(IllegalArgumentException.class,
            () -> new FigureCategoryName("Inv@lido123"),
            "Construtor deve lançar IllegalArgumentException para nomes com caracteres não permitidos");
    }

    /**
     * Assegura que o construtor lança IllegalArgumentException se exceder 100 caracteres.
     */
    @Test
    void ensureConstructorThrowsIfTooLong() {
        String longName = "A".repeat(101);
        assertThrows(IllegalArgumentException.class,
            () -> new FigureCategoryName(longName),
            "Construtor deve lançar IllegalArgumentException se o nome exceder 100 caracteres");
    }

    /**
     * Assegura que name() é side-effect free: chamar não altera o estado interno.
     */
    @Test
    void ensureNameIsSideEffectFree() {
        FigureCategoryName original = new FigureCategoryName("SideEffect");
        FigureCategoryName copy = new FigureCategoryName(original.name());
        original.name();
        assertEquals(copy, original,
            "Chamar name() não deve alterar o estado do objeto");
    }
}

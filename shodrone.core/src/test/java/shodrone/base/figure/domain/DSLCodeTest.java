package shodrone.base.figure.domain;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class DSLCodeTest {
    @Test
    void ensureDSLCodeIsCreatedSuccessfully() {
        String code = "DEFINE ... END";
        DSLCode dslCode = new DSLCode(code);
        assertEquals(code, dslCode.toString());
    }

    @Test
    void ensureDSLCodeEqualsWorks() {
        String code = "START ... END";
        DSLCode d1 = new DSLCode(code);
        DSLCode d2 = new DSLCode(code);
        assertEquals(d1, d2);
        assertEquals(d1.hashCode(), d2.hashCode());
    }

    @Test
    void ensureDSLCodeNotEqualsForDifferentCodes() {
        DSLCode d1 = new DSLCode("CODE A");
        DSLCode d2 = new DSLCode("CODE B");
        assertNotEquals(d1, d2);
    }

    @Test
    void ensureDSLCodeNotEqualsNull() {
        DSLCode dslCode = new DSLCode("Some DSL");
        assertNotEquals(null, dslCode);
    }

    @Test
    void ensureDSLCodeNotEqualsDifferentClass() {
        DSLCode dslCode = new DSLCode("Some DSL");
        assertNotEquals("Some DSL", dslCode);
    }

    @Test
    void ensureToStringReturnsDSLContent() {
        String code = "INSTRUCTION";
        DSLCode dslCode = new DSLCode(code);
        assertEquals(code, dslCode.toString());
    }
}

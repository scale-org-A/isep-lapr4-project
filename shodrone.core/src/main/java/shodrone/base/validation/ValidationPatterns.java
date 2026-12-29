package shodrone.base.validation;

import java.util.regex.Pattern;

/**  
 * Coleção de expressões regulares usadas no domínio.  
 */
public final class ValidationPatterns {
    
    private ValidationPatterns() {
        // evita instanciação
    }

    /** Apenas letras Unicode, sem espaços nem dígitos */
    public static final Pattern LETTERS_ONLY = 
        Pattern.compile("^\\p{L}+$");
    
    /** Letras e dígitos, sem espaços */
    public static final Pattern ALPHANUMERIC = 
        Pattern.compile("^\\p{L}\\p{L}0-9]+$");
        
    // ... outras expressões que façam sentido compartilhar
}

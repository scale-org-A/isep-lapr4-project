package lapr4.shodrone.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;

@Configuration
public class AuthzConfig {

    /**
     * Encoder que o Spring irá injetar no UserManagementService do EAPLI.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        // Teste rápido de funcionamento: encriptar a string "Test1234"
        String hashed = encoder.encode("Test1234");
        return encoder;
    }

    /**
     * Uma implementação simples de PasswordPolicy: exige, por exemplo,
     * senha com pelo menos 8 caracteres e ao menos um dígito.
     */
    @Bean
    public PasswordPolicy passwordPolicy() {

        return new PasswordPolicy() {
            @Override
            public boolean isSatisfiedBy(final String rawPassword) {

                if (rawPassword == null) {
                    return false;
                }
                if (rawPassword.length() < 8) {
                    return false;
                }
                boolean hasDigit = rawPassword.chars().anyMatch(Character::isDigit);
                if (!hasDigit) {
                    return false;
                }

                return true;
            }
        };
    }
}

package shodrone.capp;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.capp.utils.CustomersPasswordPolicy;

/**
 * Customer Application main class.
 * <p>
 * This is the entry point for the Customer Application (CAPP) module of the ShoDrone system.
 * It configures the authentication registry with appropriate password policies and
 * initializes the Spring Boot application with custom configuration excluding certain
 * auto-configurations that are handled manually by the application.
 * </p>
 *
 * @author ShoDrone Team
 */
@SpringBootApplication(
        scanBasePackages = {
            "shodrone.capp",       // CAPP module
            "shodrone.base"        // Base module (entities, repositories, etc.)
        },
        exclude = {
        DataSourceAutoConfiguration.class,
        DataSourceTransactionManagerAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class,
        SecurityAutoConfiguration.class,
        }
)
@EntityScan({
    // EAPLI framework entities
    "eapli.framework.infrastructure.authz.domain.model",
    // Base domain entities
    "shodrone.base.user_management.domain",
    "shodrone.base.customer_representative.domain",
    "shodrone.base.showproposal.domain",
    "shodrone.base.showrequest.domain",
    "shodrone.base.customer.domain"
})
public class CustomerApplication {

    /**
     * @param args the command line arguments
     */
    public static void main(final String[] args) {
        // Configure EAPLI AuthzRegistry with proper dependencies
        AuthzRegistry.configure(
                PersistenceContext.repositories().users(),
                new CustomersPasswordPolicy(),
                new PlainTextEncoder());

        SpringApplication.run(CustomerApplication.class, args);
    }

    /**
     * Configure web server to run on port 8080 for customer application
     */
    @Bean
    public WebServerFactoryCustomizer<ConfigurableServletWebServerFactory>
        webServerFactoryCustomizer() {
        return factory -> factory.setPort(8080);
    }
}

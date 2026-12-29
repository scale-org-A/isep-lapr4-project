package lapr4.shodrone;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;

import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;

@SpringBootApplication(
  scanBasePackages = {
    "lapr4.shodrone",          // Spring Boot
    "shodrone.base"            // o módulo base (Figura, UserRepository, etc.)
  }
)
@EntityScan({
  // ainda apontamos para as entidades do EAPLI
  "eapli.framework.infrastructure.authz.domain.model",
  "shodrone.base.user_management.domain",
  "shodrone.base.figurecategory.domain"
})
public class ShodroneApplication {

    public static void main(String[] args) {
        // configura o AuthzRegistry
        AuthzRegistry.configure(
          PersistenceContext.repositories().users(),
          new NonCustomersPasswordPolicy(),
          new PlainTextEncoder()
        );
        SpringApplication.run(ShodroneApplication.class, args);
    }

    @Bean
    public WebServerFactoryCustomizer<ConfigurableServletWebServerFactory>
        webServerFactoryCustomizer() {
      return factory -> factory.setPort(3002);
    }
}

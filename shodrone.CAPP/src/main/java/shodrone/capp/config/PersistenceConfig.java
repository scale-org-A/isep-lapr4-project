package shodrone.capp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

/**
 * Configuration class to integrate EAPLI's JPA persistence with Spring's transaction management.
 * This bridges the gap between EAPLI's RESOURCE_LOCAL transactions and Spring's @Transactional.
 */
@Configuration
@EnableTransactionManagement
public class PersistenceConfig {

    /**
     * Creates an EntityManagerFactory using EAPLI's persistence unit configuration
     */
    @Bean
    public LocalEntityManagerFactoryBean entityManagerFactory() {
        LocalEntityManagerFactoryBean em = new LocalEntityManagerFactoryBean();
        em.setPersistenceUnitName("backoffice");
        return em;
    }

    /**
     * Creates a JPA transaction manager for Spring's @Transactional support
     */
    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactory);
        return transactionManager;
    }
} 
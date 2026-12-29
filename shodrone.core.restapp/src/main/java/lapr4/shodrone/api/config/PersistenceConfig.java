package lapr4.shodrone.api.config;

import infrastructure.Application;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.infrastructure.persistence.RepositoryFactory;


import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import java.util.Properties;

/**
 * Configuration class for persistence-related beans.
 */
@Configuration
public class PersistenceConfig {

    /**
     * Creates a bean for the application's persistence unit.
     * This ensures that the persistence unit is properly initialized.
     *
     * @return The persistence unit name
     */
    @Bean
    public String persistenceUnitName() {
        return Application.settings().getPersistenceUnitName();
    }
    
    /**
     * Creates a DataSource bean for the application.
     * This ensures that the DataSource is properly configured.
     *
     * @return The configured DataSource
     */
    @Bean
    @Primary
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.postgresql.Driver");
        dataSource.setUrl("jdbc:postgresql://localhost:5432/database");
        // Default PostgreSQL credentials - adjust as needed
        dataSource.setUsername("user");
        dataSource.setPassword("password");
        return dataSource;
    }

    
    /**
     * Creates and configures the EntityManagerFactory for JPA.
     *
     * @param dataSource The data source to use
     * 
     * @return The configured EntityManagerFactory
     */
    @Bean
    @Primary
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(dataSource);
        factory.setPersistenceUnitName(persistenceUnitName());
        factory.setPackagesToScan("shodrone.base", "eapli.framework.infrastructure.authz.domain.model");
        
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        vendorAdapter.setGenerateDdl(true);
        factory.setJpaVendorAdapter(vendorAdapter);
        
        Properties jpaProperties = new Properties();
        jpaProperties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        jpaProperties.put("hibernate.show_sql", "true");
        jpaProperties.put("hibernate.format_sql", "true");
        jpaProperties.put("hibernate.hbm2ddl.auto", "update");
        factory.setJpaProperties(jpaProperties);
        
        return factory;
    }
    
    /**
     * Creates a RepositoryFactory bean for the application.
     * This ensures that the repositories are properly initialized.
     *
     * @return The configured RepositoryFactory
     */
    @Bean
    public RepositoryFactory repositoryFactory() {
        return PersistenceContext.repositories();
    }
    
    /**
     * Creates and configures the JPA transaction manager.
     *
     * @param emf The EntityManagerFactory to use
     * @return The configured transaction manager
     */
    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory emf) {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(emf);
        return transactionManager;
    }
}

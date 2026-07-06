package nl.fhir.server;

import ca.uhn.fhir.jpa.config.BaseJavaConfigDstu3;
import ca.uhn.fhir.jpa.dao.DaoConfig;
import ca.uhn.fhir.jpa.model.entity.ModelConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class FhirServerConfigDstu3 extends BaseJavaConfigDstu3 {


    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("org.postgresql.Driver");

        // Haal database naam uit environment variable
        String dbName = System.getenv("FHIR_DB_NAME");
        if (dbName == null || dbName.isEmpty()) {
            dbName = "fhir_server"; // fallback zodat de server altijd start
        }

        ds.setUrl("jdbc:postgresql://postgres:5432/" + dbName);

        // Username/password ook dynamisch maken (optioneel)
        String user = System.getenv("FHIR_DB_USER");
        if (user == null || user.isEmpty()) {
            user = "fhir";
        }

        String pass = System.getenv("FHIR_DB_PASS");
        if (pass == null || pass.isEmpty()) {
            pass = "fhir";
        }

        ds.setUsername(user);
        ds.setPassword(pass);

        return ds;
    }


    @Bean(name = "entityManagerFactory")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(dataSource());

        // Cruciaal: scan ALLE HAPI JPA packages
        factory.setPackagesToScan("ca.uhn.fhir.jpa");

        factory.setPersistenceUnitName("HAPI_PU");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQL95Dialect");
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.show_sql", "false");

        // Disable Hibernate Search (anders exactAnalyzer error)
        props.put("hibernate.search.autoregister_listeners", "false");
        props.put("hibernate.search.enabled", "false");

        factory.setJpaProperties(props);

        return factory;
    }

    @Bean
    public DaoConfig daoConfig() {
        DaoConfig config = new DaoConfig();
        config.setAutoCreatePlaceholderReferenceTargets(true);
        return config;
    }

    @Bean
    public ModelConfig modelConfig() {
        ModelConfig config = new ModelConfig();
        config.setDefaultSearchParamsCanBeOverridden(true);
        return config;
    }

    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }
}

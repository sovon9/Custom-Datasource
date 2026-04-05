package com.sovon9.Custom_Datasource.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableJpaRepositories(basePackages = "com.sovon9.Custom_Datasource.repository",
        entityManagerFactoryRef = "entityManagerFactoryBean",
        transactionManagerRef = "transactionManager")
@EnableTransactionManagement
public class FullyCustomDatasourceConfig {

    @Bean
    @ConfigurationProperties("spring.datasource")
    public DataSourceProperties dataSourceProperties() {
        return new DataSourceProperties();
    }

    // 1. Explicitly define the DataSource Bean
    @Bean
    public DataSource customDataSource() {
        return dataSourceProperties().initializeDataSourceBuilder().build();
    }

    // 2. Use the custom DataSource in your EntityManager
    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryBean()
    {
        HibernateJpaVendorAdapter jpaVendorAdapter = new HibernateJpaVendorAdapter();
        jpaVendorAdapter.setGenerateDdl(true);
        jpaVendorAdapter.setShowSql(true);

        LocalContainerEntityManagerFactoryBean factoryBean = new LocalContainerEntityManagerFactoryBean();
        // Set the explicitly created DataSource
        factoryBean.setDataSource(customDataSource());
        factoryBean.setPackagesToScan("com.sovon9.Custom_Datasource.entity.graphql"); // entity packages
        factoryBean.setJpaVendorAdapter(jpaVendorAdapter); // JPA vendor Hibernate
        factoryBean.setPersistenceUnitName("default");

        Map<String,Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "none");

        factoryBean.setJpaPropertyMap(properties);
        return factoryBean;
    }

    @Bean
    public JpaTransactionManager transactionManager(EntityManagerFactory factory)
    {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(factory);
        return transactionManager;
    }
}

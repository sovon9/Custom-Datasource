//package com.sovon9.Custom_Datasource.config;
//
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.transaction.TransactionManager;
//import org.hibernate.internal.TransactionManagement;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.env.Environment;
//import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
//import org.springframework.orm.jpa.JpaTransactionManager;
//import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
//import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
//import org.springframework.transaction.annotation.EnableTransactionManagement;
//
//import javax.sql.DataSource;
//import java.util.HashMap;
//import java.util.Map;
//
//@Configuration
//@EnableJpaRepositories(basePackages = "com.sovon9.Custom_Datasource.repository",
//        entityManagerFactoryRef = "entityManagerFactoryBean",
//        transactionManagerRef = "transactionManager")
//@EnableTransactionManagement
//public class DatasourceConfig {
//
//    private Environment env;
//    private DataSource dataSource;
//
//    public DatasourceConfig(Environment env, DataSource dataSource)
//    {
//        this.dataSource=dataSource;
//        this.env=env;
//    }
//
//    @Bean
//    public LocalContainerEntityManagerFactoryBean entityManagerFactoryBean()
//    {
//        HibernateJpaVendorAdapter jpaVendorAdapter = new HibernateJpaVendorAdapter();
//        jpaVendorAdapter.setGenerateDdl(true);
//        jpaVendorAdapter.setShowSql(true);
//
//        LocalContainerEntityManagerFactoryBean factoryBean = new LocalContainerEntityManagerFactoryBean();
//        factoryBean.setDataSource(dataSource);
//        factoryBean.setPackagesToScan("com.sovon9.Custom_Datasource.entity"); // entity packages
//        factoryBean.setJpaVendorAdapter(jpaVendorAdapter); // JPA vendor Hibernate
//        factoryBean.setPersistenceUnitName("default");
//
//        Map<String,Object> properties = new HashMap<>();
//        properties.put("hibernate.hbm2ddl.auto", "none");
//
//        factoryBean.setJpaPropertyMap(properties);
//        return factoryBean;
//    }
//
//    @Bean
//    public JpaTransactionManager transactionManager(EntityManagerFactory factory)
//    {
//        JpaTransactionManager transactionManager = new JpaTransactionManager();
//        transactionManager.setEntityManagerFactory(factory);
//        return transactionManager;
//    }
//
//}

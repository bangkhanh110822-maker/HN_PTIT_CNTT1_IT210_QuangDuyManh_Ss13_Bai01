package com.example.bai01_ss13.config;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;

import javax.sql.DataSource;
import java.util.Locale;
import java.util.Properties;

@Configuration
public class HiberbateConfig {

    @Value("${spring.datasource.url:}")
    private String dataSourceUrl;

    @Value("${app.hibernate.dialect:}")
    private String customDialect;

    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);
        sessionFactory.setPackagesToScan("com.example.bai01_ss13.model");

        Properties properties = new Properties();
        properties.put("hibernate.dialect", resolveDialect());
        properties.put("hibernate.hbm2ddl.auto", "update");
        properties.put("hibernate.show_sql", "true");
        properties.put("hibernate.format_sql", "true");
        properties.put("hibernate.jdbc.time_zone", "UTC");

        sessionFactory.setHibernateProperties(properties);
        return sessionFactory;
    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
        return new HibernateTransactionManager(sessionFactory);
    }

    private String resolveDialect() {
        if (customDialect != null && !customDialect.isBlank()) {
            return customDialect;
        }

        String normalizedUrl = dataSourceUrl == null ? "" : dataSourceUrl.toLowerCase(Locale.ROOT);
        if (normalizedUrl.startsWith("jdbc:postgresql:")) {
            return "org.hibernate.dialect.PostgreSQLDialect";
        }

        return "org.hibernate.dialect.MySQLDialect";
    }
}

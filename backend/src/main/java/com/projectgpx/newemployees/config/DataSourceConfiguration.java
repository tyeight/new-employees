package com.projectgpx.newemployees.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;

import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSourceConfiguration {

    @Bean
    HikariDataSource dataSource(ConfigLoader loader) {
        DatabaseConfigProps c = loader.getDatabaseConfig();
        String url = c.getDatabaseConnectionString()
                .replace("<DATABASE_HOST>", c.getDatabaseHost())
                .replace("<DATABASE_PORT>", String.valueOf(c.getDatabasePort()))
                .replace("<DATABASE_NAME>", c.getDatabaseName());
        HikariDataSource ds = new HikariDataSource();
        ds.setDriverClassName(c.getDatabaseDriverName());
        ds.setJdbcUrl(url);
        ds.setUsername(c.getDatabaseUserName());
        ds.setPassword(c.getDatabasePassword());
        return ds;
    }

    @Bean
    HibernatePropertiesCustomizer hibernatePropertiesCustomizer(ConfigLoader loader) {
        return props -> {
            String dialect = loader.getDatabaseConfig().getDatabaseDialect();
            if (dialect != null && !dialect.isEmpty()) {
                try {
                    Class.forName(dialect);
                    props.put("hibernate.dialect", dialect);
                } catch (ClassNotFoundException ignored) {
                }
            }
        };
    }

    @Bean
    WebServerFactoryCustomizer<ConfigurableServletWebServerFactory> serverCustomizer(ConfigLoader loader) {
        return factory -> {
            ApplicationConfigProps app = loader.getApplicationConfig();
            if (app != null && app.getServerPort() != null && app.getServerPort() > 0) {
                factory.setPort(app.getServerPort());
            }
            factory.setContextPath("");
        };
    }
}
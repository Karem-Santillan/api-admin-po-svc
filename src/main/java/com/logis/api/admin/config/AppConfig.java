package com.logis.api.admin.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import javax.sql.DataSource;


@Configuration
@PropertySource("classpath:db.properties")
@ComponentScan
@Log4j2
public class AppConfig {

    @Value("${api.db.maxsize}")
    private String maxPoolSize;

    @Value("${api.db.connection.timeout}")
    private String connectionTimeOut;


    /**
     *
     * @param env
     * @return
     */
    @Bean(destroyMethod = "close")
    DataSource dataSource(Environment env){
        log.info("MaxPoolSize: {}", maxPoolSize);
        log.info("ConnectionTimeOut: {}", connectionTimeOut);
        HikariConfig config = new HikariConfig();
        config.setDriverClassName(env.getRequiredProperty("jdbc.driverClassName"));
        config.setJdbcUrl(env.getRequiredProperty("jdbc.url"));
        config.setUsername(env.getRequiredProperty("jdbc.username"));
        config.setPassword(env.getRequiredProperty("jdbc.password"));
        config.setMaximumPoolSize(maxPoolSize != null ? Integer.parseInt(maxPoolSize) : Integer.parseInt("10"));
        config.setMinimumIdle(5);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);
        config.setLeakDetectionThreshold(250000);
        config.setValidationTimeout(5000);
        config.setConnectionTestQuery("SELECT 1 FROM DUAL");
        config.addDataSourceProperty("oracle.jdbc.defaultConnectionValidation", "LOCAL");
        config.addDataSourceProperty("oracle.jdbc.implicitStatementCacheSize", "20");
        config.setPoolName("OracleHikariPool");
        config.setRegisterMbeans(true);
        config.setConnectionTimeout(connectionTimeOut != null ? Long.parseLong(connectionTimeOut) : Integer.parseInt("60000"));
        return new HikariDataSource(config);
    }


    /**
     *
     * @param dataSource
     * @return
     */
    @Bean
    JdbcTemplate jdbcTemplate(DataSource dataSource){
        return new JdbcTemplate(dataSource);
    }

    /**
     *
     * @param dataSource
     * @return
     */
    @Bean
    DataSourceTransactionManager dataSourceTransactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }
}

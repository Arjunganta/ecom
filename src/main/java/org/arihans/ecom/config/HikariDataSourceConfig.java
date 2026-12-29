package org.arihans.ecom.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;


@Configuration
public class HikariDataSourceConfig {


    @Bean
    @Lazy
    public DataSource createDataSource() {
        HikariDataSource hikariDataSource = new HikariDataSource();
        hikariDataSource.setJdbcUrl("jdbc:h2:C:/Users/arjun/ecom;INIT=RUNSCRIPT FROM 'classpath:schema.sql'");
        hikariDataSource.setUsername("arjun");
        hikariDataSource.setPassword("Arjun1234");
        return hikariDataSource;
    }

    @Bean
    @Lazy
    public JdbcTemplate getJdbcTemplate(DataSource dataSource){
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        return jdbcTemplate;
    }
}
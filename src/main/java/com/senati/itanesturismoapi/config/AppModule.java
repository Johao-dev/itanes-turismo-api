package com.senati.itanesturismoapi.config;

import javax.sql.DataSource;

import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;
import org.flywaydb.core.Flyway;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.senati.itanesturismoapi.repository.mapper.FavoriteMapper;
import com.senati.itanesturismoapi.repository.mapper.TouristPointMapper;
import com.senati.itanesturismoapi.repository.mapper.UserMapper;
import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class AppModule extends AbstractModule {

    @Override
    protected void configure() {
        Config config = ConfigFactory.load().resolve();
        bind(Config.class).toInstance(config);
    }

    @Provides
    @Singleton
    DataSource provideDataSource(Config config) {
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(config.getString("database.jdbcUrl"));
        hikariConfig.setUsername(config.getString("database.user"));
        hikariConfig.setPassword(config.getString("database.password"));
        hikariConfig.setMaximumPoolSize(config.getInt("database.pool.maximumPoolSize"));
        hikariConfig.setMinimumIdle(config.getInt("database.pool.minimumIdle"));
        
        return new HikariDataSource(hikariConfig);
    }

    @Provides
    @Singleton
    SqlSessionFactory provideSqlSessionFactory(DataSource dataSource) {
        Flyway flyway = Flyway.configure().dataSource(dataSource).load();
        flyway.migrate();
        
        JdbcTransactionFactory transactionFactory = new JdbcTransactionFactory();
        Environment environment = new Environment("development", transactionFactory, dataSource);
        Configuration configuration = new Configuration(environment);
        
        configuration.setMapUnderscoreToCamelCase(true);
        configuration.addMapper(UserMapper.class);
        configuration.addMapper(TouristPointMapper.class);
        configuration.addMapper(FavoriteMapper.class);
        
        return new SqlSessionFactoryBuilder().build(configuration);
    }
}
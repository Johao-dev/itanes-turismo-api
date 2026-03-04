package com.senati.itanesturismoapi;

import org.apache.ibatis.session.SqlSessionFactory;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.senati.itanesturismoapi.config.ApiRouter;
import com.senati.itanesturismoapi.config.AppModule;
import com.typesafe.config.Config;

import io.javalin.Javalin;
import io.javalin.json.JavalinJackson;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Main {

    public static void main(String[] args) {
        // Init Guice (this trigger BD config, flyway etc.)
        Injector injector = Guice.createInjector(new AppModule());
        
        // Extract key dependencies
        Config config = injector.getInstance(Config.class);
        ApiRouter apiRouter = injector.getInstance(ApiRouter.class);

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // Init MyBatis
        injector.getInstance(SqlSessionFactory.class);

        // Init Javalin
        Javalin.create(javalinConfig -> {
            log.info("Configurando API");

            javalinConfig.requestLogger.http((ctx, executionTimeMs) -> {
                log.info("{} {} - Status: {} - Tiempo: {}ms",
                    ctx.method(),
                    ctx.path(),
                    ctx.status(),
                    executionTimeMs
                );
            });
            javalinConfig.jsonMapper(new JavalinJackson(mapper, false));
            
            // Delegates all routes config
            apiRouter.registerRoutes(javalinConfig);
            log.info("API configured");
            
        }).start(config.getInt("server.port"));
    }
}
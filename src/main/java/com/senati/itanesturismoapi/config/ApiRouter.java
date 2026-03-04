package com.senati.itanesturismoapi.config;

import io.javalin.config.JavalinConfig;
import io.javalin.http.UnauthorizedResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import zuzz.projects.jsend4j.JSend;

import static io.javalin.apibuilder.ApiBuilder.*;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.google.inject.Inject;
import com.senati.itanesturismoapi.controller.FavoriteController;
import com.senati.itanesturismoapi.controller.TouristPointController;
import com.senati.itanesturismoapi.controller.UserController;
import com.senati.itanesturismoapi.controller.util.JwtProvider;

@Slf4j
@RequiredArgsConstructor(onConstructor = @__(@Inject))
public class ApiRouter {

    private final UserController userController;
    private final TouristPointController touristPointController;
    private final FavoriteController favoriteController;

    private final GlobalExceptionHandler exceptionHandler;
    private final JwtProvider jwtProvider;

    public void registerRoutes(JavalinConfig config) {
        // CORS Config
        config.bundledPlugins.enableCors(cors -> {
            cors.addRule(rule -> rule.anyHost());
        });

        // Exception Handler config
        config.routes.exception(NumberFormatException.class, exceptionHandler::handleNumberFormat);
        config.routes.exception(InvalidFormatException.class, exceptionHandler::handleInvalidFormatException);
        config.routes.exception(Exception.class, exceptionHandler::handleUnexpectedError);

        // REST API config
        config.routes.apiBuilder(() -> {

            // authentication middleware
            before("/api/v1/*", ctx -> {
                String path = ctx.path();

                // Excludes the login path from token validation
                if (!path.equals("/api/v1/users/login")) {
                    String authHeader = ctx.header("Authorization");
                    
                    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                        ctx.status(401).json(JSend.error("Token no proporcionado", 401));
                        throw new UnauthorizedResponse(); 
                    }
                    
                    String token = authHeader.substring(7);
                    Integer userId = jwtProvider.validateTokenAndGetUserId(token);
                    
                    if (userId == null) {
                        log.warn("Intento de acceso denegado: Token invalido o expirado en la ruta {}", ctx.path());
                        ctx.status(401).json(JSend.error("Token inválido o expirado", 401));
                        throw new UnauthorizedResponse();
                    }
                    
                    // Save the user ID in the Javalin context
                    ctx.attribute("userId", userId);
                }
            });

            // routes
            path("/api/v1", () -> {

                // user endpoints
                path("/users", () -> {
                    post("/login", userController::login);
                    get("/{id}", userController::getById);
                });

                // tourist points endpoints
                path("/tourist-points", () -> {
                    get(touristPointController::getAll);
                    get("/{id}", touristPointController::getById);
                });

                // favorites endpoints
                path("/favorites", () -> {
                    get(favoriteController::getUserFavorites);
                    post(favoriteController::addFavorite);
                    delete("/{touristPointId}", favoriteController::removeFavorite);
                });
            });
        });
    }
}

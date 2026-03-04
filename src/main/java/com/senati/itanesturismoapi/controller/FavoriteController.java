package com.senati.itanesturismoapi.controller;

import java.util.List;
import java.util.Map;

import com.google.inject.Inject;
import com.senati.itanesturismoapi.controller.dto.FavoriteRequest;
import com.senati.itanesturismoapi.model.dto.TouristPointResponse;
import com.senati.itanesturismoapi.repository.FavoriteRepository;
import com.senati.itanesturismoapi.repository.TouristPointRepository;

import io.javalin.http.Context;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import zuzz.projects.jsend4j.JSend;

@Slf4j
@RequiredArgsConstructor(onConstructor = @__(@Inject))
public class FavoriteController {

    private final FavoriteRepository favoriteRepository;
    private final TouristPointRepository touristPointRepository;

    public void getUserFavorites(Context ctx) {
        Integer userId = ctx.attribute("userId");

        List<TouristPointResponse> favorites = favoriteRepository.findFavoritesByUserId(userId);
        ctx.json(JSend.success(Map.of("favorites", favorites)));
    }

    public void addFavorite(Context ctx) {
        Integer userId = ctx.attribute("userId");
        FavoriteRequest request = ctx.bodyAsClass(FavoriteRequest.class);

        if (touristPointRepository.findById(request.touristPointId()) == null) {
            log.warn("Usuario ID {} intentó agregar un lugar inexistente (ID: {}) a favoritos", userId,
                request.touristPointId());
            ctx.status(404).json(JSend.fail(Map.of("touristPointId", "El punto turístico especificado no existe.")));
            return;
        }

        boolean added = favoriteRepository.addFavorite(userId, request.touristPointId());
        if (!added) {
            log.info("Usuario ID {} intentó agregar lugar ID {}, pero ya estaba en favoritos", userId, request.touristPointId());
            ctx.status(200).json(JSend.success(Map.of("message", "El lugar ya se encontraba en tu lista de favoritos.")));
            return;
        } else {
            log.info("Usuario ID {} agregó el lugar ID {} a favoritos", userId, request.touristPointId());
        }

        ctx.status(201).json(JSend.success(Map.of("message", "Añadido a favoritos exitosamente.")));
    }

    public void removeFavorite(Context ctx) {
        Integer userId = ctx.attribute("userId");
        int touristPointId = Integer.parseInt(ctx.pathParam("touristPointId"));

        boolean removed = favoriteRepository.removeFavorite(userId, touristPointId);
        if (!removed) {
            ctx.status(404).json(JSend.fail(Map.of("touristPointId", "El favorito no existe o ya fue eliminado.")));
            return;
        }

        ctx.json(JSend.success(Map.of("message", "Eliminado de favoritos exitosamente.")));
    }
}

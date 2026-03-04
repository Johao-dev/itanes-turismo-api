package com.senati.itanesturismoapi.controller;

import java.util.List;
import java.util.Map;

import com.google.inject.Inject;
import com.senati.itanesturismoapi.model.dto.TouristPointResponse;
import com.senati.itanesturismoapi.repository.TouristPointRepository;

import io.javalin.http.Context;
import lombok.RequiredArgsConstructor;
import zuzz.projects.jsend4j.JSend;

@RequiredArgsConstructor(onConstructor = @__(@Inject))
public class TouristPointController {

    private final TouristPointRepository touristPointRepository;

    public void getAll(Context ctx) {
        List<TouristPointResponse> points = touristPointRepository.findAll();
        ctx.json(JSend.success(Map.of("touristPoints", points)));
    }

    public void getById(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        TouristPointResponse point = touristPointRepository.findById(id);

        if (point == null) {
            ctx.status(404).json(JSend.error("Punto turístico no encontrado"));
            return;
        }

        ctx.json(JSend.success(point));
    }
}

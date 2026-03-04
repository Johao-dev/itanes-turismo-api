package com.senati.itanesturismoapi.config;

import java.util.Map;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;

import io.javalin.http.Context;
import lombok.extern.slf4j.Slf4j;
import zuzz.projects.jsend4j.JSend;

@Slf4j
public class GlobalExceptionHandler {

    public void handleUnexpectedError(Exception e, Context ctx) {
        log.error("Error no controlado capturado en la ruta: {}", ctx.path(), e);
        ctx.status(500).json(JSend.error("Error interno del servidor. Por favor, intente más tarde.", 500));
    }

    public void handleNumberFormat(NumberFormatException e, Context ctx) {
        log.warn("Intento de parseo numérico fallido en la ruta: {}", ctx.path());
        ctx.status(400).json(JSend.fail(Map.of("parametro", "El ID proporcionado debe ser un número válido")));
    }

    public void handleInvalidFormatException(InvalidFormatException e, Context ctx) {
        log.warn("Error de formato en el body (JSON) en la ruta: {}", ctx.path());
        ctx.status(400).json(JSend.fail(Map.of("body", "Formato de datos inválido. Verifique que los campos tengan el tipo de dato correcto (ej. números en lugar de texto).")));
    }
}

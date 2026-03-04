package com.senati.itanesturismoapi.controller;

import java.util.Map;

import com.google.inject.Inject;
import com.senati.itanesturismoapi.controller.dto.LoginRequest;
import com.senati.itanesturismoapi.controller.util.JwtProvider;
import com.senati.itanesturismoapi.model.User;
import com.senati.itanesturismoapi.repository.UserRepository;

import at.favre.lib.crypto.bcrypt.BCrypt;
import io.javalin.http.Context;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import zuzz.projects.jsend4j.JSend;

@Slf4j
@RequiredArgsConstructor(onConstructor = @__(@Inject))
public class UserController {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;

    public void login(Context ctx) {
        LoginRequest request = ctx.bodyAsClass(LoginRequest.class);

        log.info("Intento de login para el usuario: {}", request.username());

        User user =  userRepository.findByUsername(request.username());

        if (user == null) {
            log.warn("Login fallido: Usuario '{}' no existe", request.username());
            ctx.status(401).json(JSend.fail(Map.of("credentials", "Usuario o contraseña incorrectos")));
            return;
        }

        BCrypt.Result result = BCrypt.verifyer().verify(request.password().toCharArray(), user.getPassword());
        if (!result.verified) {
            log.warn("Login fallido: Conraseña incorrecta para el usuario '{}'", request.username());
            ctx.status(401).json(JSend.fail(Map.of("credentials", "Usuario o contraseña incorrectos")));
            return;
        }

        log.info("Usuario '{}' (ID: {}) logueado exitosamente", user.getUsername(), user.getId());
        String token = jwtProvider.generateJwt(user.getId(), user.getUsername());
        ctx.json(JSend.success(Map.of("token", token)));
    }

    public void getById(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        User user = userRepository.findById(id);

        if (user == null) {
            ctx.status(404).json(JSend.error("Usuario no encontrado", 404));
            return;
        }

        user.setPassword(null);
        ctx.json(JSend.success(user));
    }
}

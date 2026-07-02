package com.edufuturo.matricula.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@Tag(name = "1. Autenticación", description = "Endpoints para el control de acceso y login del personal")
public class AuthController {

    @PostMapping("/login")
    @Operation(summary = "Iniciar Sesión", description = "Autentica al personal de EduFuturo con sus credenciales institucionales.")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");

        if (email == null || email.trim().isEmpty()) {
            Map<String, String> err = new HashMap<>();
            err.put("message", "El correo institucional es obligatorio.");
            return ResponseEntity.badRequest().body(err);
        }

        if (password == null || password.trim().isEmpty()) {
            Map<String, String> err = new HashMap<>();
            err.put("message", "La contraseña es obligatoria.");
            return ResponseEntity.badRequest().body(err);
        }

        // Mock simple de autenticación para hackathon
        Map<String, String> user = new HashMap<>();
        user.put("email", email);
        user.put("fullName", "Administrador General");
        user.put("role", "Supervisor");
        user.put("scope", "Nacional");

        return ResponseEntity.ok(user);
    }
}

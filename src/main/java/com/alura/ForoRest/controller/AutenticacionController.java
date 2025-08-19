package com.alura.ForoRest.controller;

import com.alura.ForoRest.domain.topico.dto.DatosLogin;
import com.alura.ForoRest.domain.usuario.Usuario;
import com.alura.ForoRest.infra.seguridad.DatosTokenJWT;
import com.alura.ForoRest.infra.seguridad.ServicioToken;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    private final AuthenticationManager authManager;
    private final ServicioToken servicioToken;

    public AutenticacionController(AuthenticationManager authManager, ServicioToken servicioToken) {
        this.authManager = authManager;
        this.servicioToken = servicioToken;
    }

    @PostMapping
    public ResponseEntity<DatosTokenJWT> autenticar(@Valid @RequestBody DatosLogin dto) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.email(), dto.password())
        );
        var usuario = (Usuario) auth.getPrincipal();
        var jwt = servicioToken.generarToken(usuario);
        return ResponseEntity.ok(new DatosTokenJWT(jwt));
    }
}

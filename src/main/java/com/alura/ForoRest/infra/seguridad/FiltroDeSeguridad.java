package com.alura.ForoRest.infra.seguridad;

import com.alura.ForoRest.domain.usuario.UsuarioRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class FiltroDeSeguridad extends OncePerRequestFilter {

    private final UsuarioRepository usuarios;
    private final ServicioToken tokens;

    public FiltroDeSeguridad(UsuarioRepository usuarios, ServicioToken tokens) {
        this.usuarios = usuarios;
        this.tokens = tokens;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        var header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            var token = header.replace("Bearer ", "");
            var email = tokens.obtenerSubject(token);
            var usuario = usuarios.findByEmail(email).orElse(null);
            if (usuario != null) {
                var auth = new UsernamePasswordAuthenticationToken(
                        usuario, null, usuario.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
        chain.doFilter(request, response);
    }
}

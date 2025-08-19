package com.alura.ForoRest.infra.seguridad;

import com.alura.ForoRest.domain.usuario.Usuario;
import com.alura.ForoRest.domain.usuario.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SemillaUsuarios {

    @Bean
    CommandLineRunner crearUsuarioDemo(UsuarioRepository repo, PasswordEncoder encoder) {
        return args -> {
            var email = "demo@foro.com";
            if (repo.findByEmail(email).isEmpty()) {
                var u = new Usuario(null, email, encoder.encode("123456"), "Usuario Demo");
                repo.save(u);
            }
        };
    }
}

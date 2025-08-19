package com.alura.ForoRest.domain.topico;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;

@Entity
@Table(name= "topicos", uniqueConstraints = @UniqueConstraint(columnNames = {"titulo", "mensaje"}))
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false) private String titulo;

    @Column(nullable=false, columnDefinition = "TEXT")
    private String mensaje;

    @Column(nullable=false) private String autor;
    @Column(nullable=false) private String curso;

    @Column(name = "fecha_creacion", nullable=false)
    private LocalDateTime fechaCreacion;

    @Column(nullable=false) private String estado; // ideal: enum

    public Topico() {}

    @PrePersist void pre() {
        this.fechaCreacion = LocalDateTime.now();
        if (this.estado == null) this.estado = "ABIERTO";
    }

    public Topico(String titulo, String mensaje, String autor, String curso) {
        this.titulo = titulo; this.mensaje = mensaje; this.autor = autor; this.curso = curso;
        this.fechaCreacion = LocalDateTime.now();
        this.estado = "ABIERTO";
    }

}

package com.alura.ForoRest.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    boolean existsByTituloIgnoreCaseAndMensajeIgnoreCase(String titulo, String mensaje);
    boolean existsByTituloIgnoreCaseAndMensajeIgnoreCaseAndIdNot(String titulo, String mensaje, Long id);


    Page<Topico> findByCursoIgnoreCaseContainingOrderByFechaCreacionAsc(String curso, Pageable pageable);
    Page<Topico> findByFechaCreacionBetweenOrderByFechaCreacionAsc(LocalDateTime inicio, LocalDateTime fin, Pageable pageable);
    Page<Topico> findByCursoIgnoreCaseContainingAndFechaCreacionBetweenOrderByFechaCreacionAsc(
            String curso, LocalDateTime inicio, LocalDateTime fin, Pageable pageable);
}
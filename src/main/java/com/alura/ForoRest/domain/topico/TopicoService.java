package com.alura.ForoRest.domain.topico;

import com.alura.ForoRest.domain.topico.dto.DatosActualizacionTopico;
import com.alura.ForoRest.domain.topico.dto.DatosDetalleTopico;
import com.alura.ForoRest.domain.topico.dto.DatosRegistroTopico;
import com.alura.ForoRest.infra.RecursoDuplicadoException;
import com.alura.ForoRest.infra.RecursoNoEncontradoException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Year;

@Service
public class TopicoService {
    private final TopicoRepository repo;

    public TopicoService(TopicoRepository repo) { this.repo = repo; }

    private DatosDetalleTopico map(Topico t) {
        return new DatosDetalleTopico(
                t.getId(), t.getTitulo(), t.getMensaje(),
                t.getFechaCreacion(), t.getEstado(),
                t.getAutor(), t.getCurso()
        );
    }

    @Transactional
    public DatosDetalleTopico crear(DatosRegistroTopico dto) {
        if (repo.existsByTituloIgnoreCaseAndMensajeIgnoreCase(dto.titulo(), dto.mensaje())) {
            throw new RecursoDuplicadoException("Ya existe un tópico con el mismo título y mensaje");
        }
        var t = new Topico(dto.titulo(), dto.mensaje(), dto.autor(), dto.curso());
        return map(repo.save(t));
    }

    @Transactional(Transactional.TxType.SUPPORTS) // readOnly
    public Page<DatosDetalleTopico> listar(String curso, Integer anio, Pageable pageable) {
        Page<Topico> page;
        if (curso != null && !curso.isBlank() && anio != null) {
            var inicio = Year.of(anio).atDay(1).atStartOfDay();
            var fin    = Year.of(anio).atMonth(12).atEndOfMonth().atTime(23,59,59);
            page = repo.findByCursoIgnoreCaseContainingAndFechaCreacionBetweenOrderByFechaCreacionAsc(
                    curso, inicio, fin, pageable);
        } else if (curso != null && !curso.isBlank()) {
            page = repo.findByCursoIgnoreCaseContainingOrderByFechaCreacionAsc(curso, pageable);
        } else if (anio != null) {
            var inicio = Year.of(anio).atDay(1).atStartOfDay();
            var fin    = Year.of(anio).atMonth(12).atEndOfMonth().atTime(23,59,59);
            page = repo.findByFechaCreacionBetweenOrderByFechaCreacionAsc(inicio, fin, pageable);
        } else {
            page = repo.findAll(pageable);
        }
        return page.map(this::map);
    }

    @Transactional(Transactional.TxType.SUPPORTS) // readOnly
    public DatosDetalleTopico detalle(Long id) {
        var t = repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Tópico no encontrado"));
        return map(t);
    }

    @Transactional
    public DatosDetalleTopico actualizar(Long id, DatosActualizacionTopico dto) {
        var t = repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Tópico no encontrado"));

        if (repo.existsByTituloIgnoreCaseAndMensajeIgnoreCaseAndIdNot(dto.titulo(), dto.mensaje(), id)) {
            throw new RecursoDuplicadoException("Otro tópico ya tiene ese título y mensaje");
        }

        t.setTitulo(dto.titulo());
        t.setMensaje(dto.mensaje());
        t.setAutor(dto.autor());
        t.setCurso(dto.curso());
        t.setEstado(dto.estado());
        return map(t);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!repo.existsById(id)) throw new RecursoNoEncontradoException("Tópico no encontrado");
        repo.deleteById(id);
    }
}

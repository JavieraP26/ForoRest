package com.alura.ForoRest.controller;

import com.alura.ForoRest.domain.topico.dto.DatosActualizacionTopico;
import com.alura.ForoRest.domain.topico.dto.DatosDetalleTopico;
import com.alura.ForoRest.domain.topico.dto.DatosRegistroTopico;
import com.alura.ForoRest.domain.topico.TopicoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {


    private final TopicoService service;

    public TopicoController(TopicoService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<Page<DatosDetalleTopico>> listar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer anio,
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(service.listar(curso, anio, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> detalle(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalle(id));
    }

    @PostMapping
    public ResponseEntity<DatosDetalleTopico> crear(@Valid @RequestBody DatosRegistroTopico dto) {
        var resp = service.crear(dto);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(resp.id()).toUri();
        return ResponseEntity.created(location).body(resp);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> actualizar(@PathVariable Long id,
                                                         @Valid @RequestBody DatosActualizacionTopico dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build(); // 204
    }
}

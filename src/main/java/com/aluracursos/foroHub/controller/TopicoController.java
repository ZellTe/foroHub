package com.aluracursos.foroHub.controller;

import com.aluracursos.foroHub.domain.topico.DatosActualizarTopico;
import com.aluracursos.foroHub.domain.topico.DatosRegistroTopico;
import com.aluracursos.foroHub.domain.topico.Topico;
import com.aluracursos.foroHub.domain.topico.TopicoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class TopicoController {
    @Autowired
    private TopicoRepository repository;
    @PostMapping("/topicos")
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos){
        System.out.println(datos);
        boolean exists = repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje());
        if(exists){
            return ResponseEntity.badRequest().body("Ya existe un topico con el mismo titulo y mensaje");
        }
        Topico topico = new Topico(datos);
        repository.save(topico);
        return ResponseEntity.status(HttpStatus.CREATED).body(topico);
    }
    @GetMapping("/topicos")
    public ResponseEntity listar(){
        var topicos = repository.findAll();
        return ResponseEntity.ok(topicos);
    }
    @GetMapping("/topicos/{id}")
    public ResponseEntity detalle(@PathVariable Long id){
        var topico = repository.findById(id);
        if(topico.isPresent()){
            return ResponseEntity.ok(topico.get());
        }
        return ResponseEntity.notFound().build();
    }
    @PutMapping("/topicos/{id}")
    @Transactional
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody DatosActualizarTopico datos){
        var optionalTopico = repository.findById(id);
        if(optionalTopico.isPresent()){
            var topico = optionalTopico.get();
            topico.actualizarDatos(datos);
            return ResponseEntity.ok(topico);
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/topicos/{id}")
    @Transactional
    public ResponseEntity eliminar(@PathVariable Long id){
        var topico = repository.findById(id);
        if(topico.isPresent()){
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

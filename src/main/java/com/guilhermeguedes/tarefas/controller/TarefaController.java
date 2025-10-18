package com.guilhermeguedes.tarefas.controller;

import com.guilhermeguedes.tarefas.model.Tarefa;
import com.guilhermeguedes.tarefas.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repo;

    public TarefaController(TarefaRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Tarefa> create(@Valid @RequestBody Tarefa tarefa, UriComponentsBuilder uriBuilder) {
        Tarefa salvo = repo.save(tarefa);
        URI location = uriBuilder.path("/tarefas/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(location).body(salvo);
    }

    // READ - all
    @GetMapping
    public List<Tarefa> findAll() {
        return repo.findAll();
    }

    // READ - by id
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> findById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE - full
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> update(@PathVariable Long id, @Valid @RequestBody Tarefa update) {
        return repo.findById(id)
                .map(existente -> {
                    existente.setNome(update.getNome());
                    existente.setDataEntrega(update.getDataEntrega());
                    existente.setResponsavel(update.getResponsavel());
                    Tarefa salvo = repo.save(existente);
                    return ResponseEntity.ok(salvo);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();   
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

package com.arnoud4831113.projeto.controller;

import com.arnoud4831113.projeto.exception.RecursoNaoEncontradoException;
import com.arnoud4831113.projeto.model.Tarefa;
import com.arnoud4831113.projeto.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/projeto")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // 1. Criar tarefa
    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa, UriComponentsBuilder uriBuilder) {
        Tarefa salva = repository.save(tarefa);
        URI location = uriBuilder.path("/api/tarefas/{id}")
                                 .buildAndExpand(salva.getId())
                                 .toUri();
        return ResponseEntity.created(location).body(salva);
    }

    // 2. Consultar todas
    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    // 3. Consultar por ID
    @GetMapping("/{id}")
    public Tarefa buscar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada"));
    }

    // 4. Atualizar
    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @Valid @RequestBody Tarefa dados) {
        return repository.findById(id).map(t -> {
            t.setNome(dados.getNome());
            t.setDataEntrega(dados.getDataEntrega());
            t.setResponsavel(dados.getResponsavel());
            return repository.save(t);
        }).orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada"));
    }

    // 5. Remover
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Tarefa não encontrada");
        }
        repository.deleteById(id);
    }
}

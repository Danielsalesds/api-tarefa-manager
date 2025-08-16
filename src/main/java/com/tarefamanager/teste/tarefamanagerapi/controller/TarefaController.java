package com.tarefamanager.teste.tarefamanagerapi.controller;

import com.tarefamanager.teste.tarefamanagerapi.model.Tarefa;
import com.tarefamanager.teste.tarefamanagerapi.service.TarefaService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("tarefa")
public class TarefaController {
    private TarefaService tarefaService;
    public TarefaController(TarefaService tarefaService) {

        this.tarefaService = tarefaService;
    }
    @PostMapping("/cadastrar")
    public Tarefa save(@RequestBody Tarefa tarefa) {
        return tarefaService.save(tarefa);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable("id") String id,
                       @RequestBody Tarefa tarefa){
        tarefaService.update(id, tarefa);
    }
    @PutMapping("/{id}/concluir")
    public void concluido(@PathVariable("id") String id){
        tarefaService.tarefaConcluir(id);
    }
    @DeleteMapping("/{id}")
    public void softDelete(@PathVariable("id") String id) {
        tarefaService.softDelete(id);
    }
    @GetMapping("/{id}")
    public Tarefa findById(@PathVariable("id") String id) {
        return tarefaService.findById(id);
    }
    @GetMapping("/tarefas")
    public List<Tarefa> findAll() {

        return tarefaService.findAllAtivas();
    }
    @GetMapping("/tarefas/filtrar")
    public List<Tarefa> findAllFilter(
            @RequestParam(value = "numero", required = false) Long numero,
            @RequestParam(value = "titulo", required = false) String titulo,
            @RequestParam(value = "responsavel", required = false) String responsavel,
            @RequestParam(value = "concluido", required = false) Boolean concluido
    ) {
        return tarefaService.findAllFiltered(numero, titulo, responsavel, concluido);
    }

}

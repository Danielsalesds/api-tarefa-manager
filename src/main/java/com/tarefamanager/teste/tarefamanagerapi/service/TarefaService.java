package com.tarefamanager.teste.tarefamanagerapi.service;

import com.tarefamanager.teste.tarefamanagerapi.model.Tarefa;
import com.tarefamanager.teste.tarefamanagerapi.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class TarefaService {
    private TarefaRepository tarefaRepository;
    private long ultimoNumero = 0;
    public TarefaService(TarefaRepository tarefaRepository) {

        this.tarefaRepository = tarefaRepository;
    }
    //Salvar
    public Tarefa save(Tarefa tarefa){
        var id = UUID.randomUUID().toString();
        tarefa.setId(id);
        tarefa.setAtivo(true);
        // define o próximo número crescente
        ultimoNumero+=1;
        tarefa.setNumero(ultimoNumero);

        System.out.println(tarefa);
        tarefaRepository.save(tarefa);
        return tarefa;
    }
    //Atualizar
    public void update(String id, Tarefa tarefa){

        Tarefa exist = tarefaRepository.findById(id).orElse(null);
        if(exist == null){
            throw new RuntimeException("Tarefa não encontrada");
        }
        tarefa.setId(id);
        tarefa.setNumero(exist.getNumero());
        tarefa.setConcluido(exist.isConcluido());
        tarefa.setAtivo(exist.isAtivo());

        tarefaRepository.save(tarefa);

    }
    //Concluir tarefa
    public void tarefaConcluir(String id){

        Tarefa tarefa = tarefaRepository.findById(id).orElse(null);
        if(tarefa == null){
            throw new RuntimeException("Tarefa não encontrada");
        }

        tarefa.setConcluido(true);
        tarefaRepository.save(tarefa);
    }
    //SoftDelete
    public void softDelete(String id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        tarefa.setAtivo(false);
        tarefaRepository.save(tarefa);
    }
    //Buscar por ID
    public Tarefa findById (String id){
        return tarefaRepository.findById(id).orElse(null);
    }
    //Buscar todos as tarefas ativas
    public List<Tarefa> findAllAtivas() {
        return tarefaRepository.findByAtivoTrue();
    }
    public List<Tarefa> findAllFiltered(Long numero, String titulo, String responsavel, Boolean concluido) {
        // Usa o repository para buscar tarefas ativas e aplicar filtros dinâmicos
        return tarefaRepository.findAll((root, query, cb) -> {
            var predicates = cb.conjunction();

            predicates = cb.and(predicates, cb.isTrue(root.get("ativo"))); // só ativos

            if (numero != null) {
                predicates = cb.and(predicates, cb.equal(root.get("numero"), numero));
            }

            if (titulo != null && !titulo.isEmpty()) {
                predicates = cb.and(predicates, cb.like(cb.lower(root.get("titulo")), "%" + titulo.toLowerCase() + "%"));
            }

            if (responsavel != null && !responsavel.isEmpty()) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("responsavel")), "%" + responsavel.toLowerCase() + "%")
                );
            }

            if (concluido != null) {
                predicates = cb.and(predicates, cb.equal(root.get("concluido"), concluido));
            }

            return predicates;
        });
    }

}

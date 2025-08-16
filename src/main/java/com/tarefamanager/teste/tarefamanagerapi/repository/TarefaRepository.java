package com.tarefamanager.teste.tarefamanagerapi.repository;

import com.tarefamanager.teste.tarefamanagerapi.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface TarefaRepository extends JpaRepository<Tarefa, String>, JpaSpecificationExecutor {
    List<Tarefa> findByAtivoTrue();
}

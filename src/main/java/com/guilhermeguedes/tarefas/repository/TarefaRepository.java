package com.guilhermeguedes.tarefas.repository;

import com.guilhermeguedes.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> { }

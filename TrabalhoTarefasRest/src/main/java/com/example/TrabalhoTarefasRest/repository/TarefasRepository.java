package com.example.TrabalhoTarefasRest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TrabalhoTarefasRest.model.Tarefas;

@Repository
public interface TarefasRepository  extends JpaRepository <Tarefas, Long>{

}

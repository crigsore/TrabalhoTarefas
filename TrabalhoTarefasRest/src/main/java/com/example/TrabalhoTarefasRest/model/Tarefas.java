package com.example.TrabalhoTarefasRest.model;

import java.time.LocalDate;
import java.util.Objects;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tarefas {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String tarefa;
	
	@DateTimeFormat(iso= DateTimeFormat.ISO.DATE)
	private LocalDate entrega;
	private String responsavel;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTarefa() {
		return tarefa;
	}
	public void setTarefa(String tarefa) {
		this.tarefa = tarefa;
	}
	public LocalDate getEntrega() {
		return entrega;
	}
	public void setEntrega(LocalDate entrega) {
		this.entrega = entrega;
	}
	public String getResponsavel() {
		return responsavel;
	}
	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}
	@Override
	public String toString() {
		return "Tarefas [id=" + id + ", tarefa=" + tarefa + ", entrega=" + entrega + ", responsavel=" + responsavel + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(entrega, responsavel, id, tarefa);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tarefas other = (Tarefas) obj;
		return Objects.equals(entrega, other.entrega) && Objects.equals(responsavel, other.responsavel) && Objects.equals(id, other.id)
				&& Objects.equals(tarefa, other.tarefa);
	}
}

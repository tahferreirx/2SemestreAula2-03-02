package com.exemplo.atividade1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DisciplinaEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private int cargaHora;
	private String descricao;
	
	public DisciplinaEntity () {
		
	}
	public DisciplinaEntity (String nome, int cargaHora, String descricao) {
		this.nome = nome;
		this.cargaHora = cargaHora;
		this.descricao = descricao;
	}
	
	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public int getCargaHora() {
		return cargaHora;
	}

	public String getDescricao() {
		return descricao;
	}
}

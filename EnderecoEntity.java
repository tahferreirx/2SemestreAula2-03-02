package com.exemplo.atividade1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EnderecoEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String rua;
	private int numero;
	private String bairo;
	private String cidade;
	
	public EnderecoEntity() {
		
	}
	
	public EnderecoEntity (String rua, int numero, String bairro, String cidade) {
		this.rua = rua;
		this.numero = numero;
		this.bairo = bairro;
		this.cidade = cidade;
	}
	
	public Long getId() {
		return id;
	}

	public String getRua() {
		return rua;
	}

	public int getNumero() {
		return numero;
	}

	public String getBairo() {
		return bairo;
	}

	public String getCidade() {
		return cidade;
	}

}

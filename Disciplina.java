package javaAentity;

public class Disciplina {
	
	private String nome;
	private int cargaHora;
	private String descricao;
	
	public Disciplina (String nome, int cargaHora, String descricao) {
		this.nome = nome;
		this.cargaHora = cargaHora;
		this.descricao = descricao;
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

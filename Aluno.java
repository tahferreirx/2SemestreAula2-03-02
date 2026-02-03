package javaAentity;

public class Aluno {
	
	private String nome;
	private String email;
	private String dataNasc;
	
	public Aluno (String nome, String email, String dataNasc) {
		this.nome = nome;
		this.email = email;
		this.dataNasc = dataNasc;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}

	public String getDataNasc() {
		return dataNasc;
	}
	

}

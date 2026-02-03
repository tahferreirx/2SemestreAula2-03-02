package javaAentity;

public class Turma {
	
	private int codigo;
	private int ano;
	private String periodo;
	
	public Turma (int codigo, int ano, String periodo) {
		this.codigo = codigo;
		this.ano = ano;
		this.periodo = periodo;
	}

	public int getCodigo() {
		return codigo;
	}

	public int getAno() {
		return ano;
	}

	public String getPeriodo() {
		return periodo;
	}

}

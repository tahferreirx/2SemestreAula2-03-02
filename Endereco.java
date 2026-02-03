package javaAentity;

public class Endereco {
	
	private String rua;
	private int numero;
	private String bairo;
	private String cidade;
	
	public Endereco (String rua, int numero, String bairro, String cidade) {
		this.rua = rua;
		this.numero = numero;
		this.bairo = bairro;
		this.cidade = cidade;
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

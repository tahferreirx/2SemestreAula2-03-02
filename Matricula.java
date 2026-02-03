package javaAentity;

public class Matricula {
	
	private String data;
	private int matricula;
	private String status;
	
	public Matricula (String data, int matricula, String status) {
		this.data = data;
		this.matricula = matricula;
		this.status = status;
	}

	public String getData() {
		return data;
	}
	
	public int getMatricula() {
		return matricula;
	}

	public String getStatus() {
		return status;
	}

}

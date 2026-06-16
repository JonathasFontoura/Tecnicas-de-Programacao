package pessoas;

import interfaces.Autenticar;

public abstract class Pessoa implements Autenticar{
	
	private String nome;
	private String cpf;
	
	public String getNome() {
		
		return this.nome;
		
	}
	
	public void setNome(String nome) {
		
		this.nome = nome;
		
	}
	
	public String getCPF() {
		
		return this.cpf;
		
	}

	public void setCPF(String cpf) {
		
		this.cpf = cpf;
		
	}
	
	public abstract void MostrarDados();
	
}

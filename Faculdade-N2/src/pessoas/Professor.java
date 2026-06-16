package pessoas;

public class Professor extends Pessoa{
	
	private String disciplina;
	private String titulacao;
	
	public Professor(String nome, String cpf, String disciplina, String titulacao) {
		
		this.setNome(nome);
		this.setCPF(cpf);
		this.setDisciplina(disciplina);
		this.setTitulacao(titulacao);
		
	}
	
	public String getDisciplina() {
		
		return this.disciplina;
		
	}
	
	public void setDisciplina(String disciplina) {
		
		this.disciplina = disciplina;
		
	}
	
	public String getTitulacao() {
		
		return this.titulacao;
		
	}
	
	public void setTitulacao(String titulacao) {
		
		this.titulacao = titulacao;
		
	}
	
	public void ministrarAula() {
		
		System.out.println("O professor " + this.getNome() +  " está ministrando " + this.getDisciplina());
		
	}
	
@Override

	public void MostrarDados() {
	
	System.out.println("\n===================================================================\n");
		System.out.println("Nome: " + this.getNome());
		System.out.println("CPF: " + this.getCPF());
		System.out.println("Disciplina: " + this.getDisciplina());
		System.out.println("Titulação: " + this.getTitulacao());
		System.out.println("\n===================================================================\n");
		
	}

	public void login() {
		
		System.out.println("Professor " + this.getNome() + " acessou o sistema.");
		
	}

}

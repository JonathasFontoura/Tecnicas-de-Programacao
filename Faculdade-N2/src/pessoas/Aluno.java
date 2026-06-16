package pessoas;

public class Aluno extends Pessoa{
	
	private String curso;
	private int periodo;
	
	public Aluno(String nome, String cpf, String curso, int periodo) {
		
		this.setNome(nome);
		this.setCPF(cpf);
		this.setCurso(curso);
		this.setPerido(periodo);
		
	}
	
	public String getCurso() {
		
		return this.curso;
		
	}
	
	public void setCurso(String curso) {
		
		this.curso = curso;
		
	}
	
	public int getPeriodo() {
		
		return this.periodo;
		
	}
	
	public void setPerido(int periodo) {
		
		this.periodo = periodo;
		
	}
	
	public void estudar() {
		
		System.out.println("O aluno " + this.getNome() + " estuda " + this.getCurso() + " no " + this.getPeriodo() + "º Período.");
		
	}
	
@Override

	public void MostrarDados() {
	
	System.out.println("\n===================================================================\n");
		System.out.println("Nome: " + this.getNome());
		System.out.println("CPF: " + this.getCPF());
		System.out.println("Curso: " + this.getCurso());
		System.out.println("Período: " + this.getPeriodo());
		System.out.println("\n===================================================================\n");
	
	}

	public void login() {
		
		System.out.println("Aluno " + this.getNome() + " acessou o sistema.");
		
	}

}

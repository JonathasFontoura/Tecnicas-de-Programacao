package main;

import pessoas.Aluno;
import pessoas.Professor;
import sistema.Secretaria;

public class Main {
	
	public static void main(String args[]) {
		
		Aluno aluno = new Aluno("Jonathas", "04097771108", "Engenharia", 6);
		Professor professor = new Professor("Fulano", "1234567890", "Java", "Mestrado");
		Secretaria secretaria = new Secretaria();
		
		aluno.login();
		professor.login();
		
		aluno.MostrarDados();
		professor.MostrarDados();
		
		aluno.estudar();
		professor.ministrarAula();
		
		secretaria.cadastrarPessoa(aluno);
		secretaria.cadastrarPessoa(professor);
		
		secretaria.listarPessoas();
		
		
		
		
	}
	
}

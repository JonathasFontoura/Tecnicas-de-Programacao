package sistema;

import pessoas.Pessoa;
import java.util.List;
import java.util.ArrayList;

public class Secretaria {
	
	private List<Pessoa> pessoas = new ArrayList<>();

	public void cadastrarPessoa(Pessoa pessoa) {
		
		this.pessoas.add(pessoa);
		System.out.println(pessoa.getNome() + " Adicionado");
		
	}
	
	public void listarPessoas() {
		
		for(Pessoa pessoa: this.pessoas) {
			
			pessoa.MostrarDados();
			
		}
		
	}

}

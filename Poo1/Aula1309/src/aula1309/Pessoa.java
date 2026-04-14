package aula1309;


public class Pessoa {
	
	public String nome;
	public Contato[] contatos;
	
	public Pessoa() {
		nome = "";
		contatos = new Contato[6];
	}
	
	public void adicionarContato(Contato c) {
		for (int i = 0; i < contatos.length; i++) {
			if (contatos[i] == null) {
				contatos[i] = c;
				break;
			}
		}
	}
	
	public void imprimirPessoa() {
		System.out.println("Nome:" + nome);
		for (int i = 0; i < contatos.length; i++) {
			if (contatos[i] != null) {
				System.out.println(contatos[i].retornaDados());
			}
		}
	}
}
 
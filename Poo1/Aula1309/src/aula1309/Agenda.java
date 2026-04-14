package aula1309;

public class Agenda {

	public Pessoa[] caderneta;
	
	public Agenda() {
		caderneta = new Pessoa[50];
	}
	
	public void adicionarPessoa(Pessoa p) {
		for (int i = 0; i < caderneta.length; i++) {
			if(caderneta[i] == null) {
				caderneta[i] = p;
				break;
			}
		}
	}
	
	public void imprimirAgenda() {
		for (Pessoa p : caderneta) {
			if (p!= null ) {
				p.imprimirPessoa();
			}
		}
	}
	
}

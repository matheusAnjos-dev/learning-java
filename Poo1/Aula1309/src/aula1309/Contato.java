package aula1309;

public class Contato {
	
	public String tipoContato, informacao;

	public Contato(String tipoContato, String informacao) {
		this.tipoContato = tipoContato;
		this.informacao = informacao;
	}
	
	
	public String retornaDados() {
		
		String retorno = "Tipo contato:" + tipoContato + "\nInformação:" + informacao;
		
		return retorno;
	}
	
	
}

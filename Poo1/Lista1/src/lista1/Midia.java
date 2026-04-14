package lista1;

public class Midia {
	
	public String tipo;
	public String descricao;
	public float valor;
	public boolean status;
	
	public Midia() {
		
	}
	
	public Midia(String tipo, String descricao, float valor) {
		this.tipo = tipo;
		this.descricao = descricao;
		this.valor = valor;
	}

	
	public void alterarStatus() {
		if(status == true) {
			status = false;
			
		}
		if(status == false) {
			status = true;
		}
	}
	
	public String retornaDados() {
		String retorno = "Tipo: " + tipo
				+"\nDescrição: " + descricao
				+"\nValor: " + valor
				+"\nStatus: " + status;
		return retorno;
	}
}

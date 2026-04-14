package lista1;

public class Emprestimo {
	
	public String data;
	public String cliente;
	public Midia[] midias = new Midia[5];
	
	
	public Emprestimo() {
		
	}
	
	public void impressaoDados() {
	    System.out.println("Data: " + data + "\nCliente: " + cliente);
	    System.out.println("Mídias:");
	    for (int i = 0; i < midias.length; i++) {
	        if (midias[i] != null) {
	            System.out.println("- " + midias[i].tipo + " | " + midias[i].descricao + " | " + midias[i].valor);
	        }
	    }
	}

}

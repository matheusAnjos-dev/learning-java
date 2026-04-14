package aula2009;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList<Produto> lista = new ArrayList<>();
		Produto p = new Produto();
		p.descricao = "Batata";
		p.estoque = 15;
		p.valor = 2;
		lista.add(p);
		
		int pos = 0;
		Produto novo = new Produto("Cenouro",15,1);
		lista.set(pos, novo);
		
		
	}
		
	
}

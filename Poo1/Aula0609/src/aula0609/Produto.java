package aula0609;

public class Produto {
	
	public int codigo;
	public String descricao;
	public int estoque;
	public float preco;
	
	
	public Produto() {
		codigo = 0;
		descricao = "";
		estoque = 0;
		preco = 0;
	}


	public Produto(int codigo, String descricao, int estoque, float preco) {
		this.codigo = codigo;
		this.descricao = descricao;
		this.estoque = estoque;
		this.preco = preco;
	}
	
	public void impressao() {
		System.out.println("Produto 1:\nCodigo:" + codigo + 
				"\nDescrição:" + descricao +
				"\nEstoque:" + estoque + 
				"\nPreço: R$" + preco);

	}
}

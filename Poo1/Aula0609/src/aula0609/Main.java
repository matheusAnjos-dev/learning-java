package aula0609;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		Produto produto1 = new Produto();
		
		System.out.println("Digite o codigo do produto:");
		produto1.codigo = scan.nextInt();
		System.out.println("Digite a descrição do produto:");
		produto1.descricao = scan.next();
		System.out.println("Digite o estoque do produto:");
		produto1.estoque = scan.nextInt();
		System.out.println("Digite o preço do produto:");
		produto1.preco = scan.nextFloat();
		
		produto1.impressao();
		
		
		//OBJETO 2 COM CONSTRUTOR
		

		System.out.println("Digite o codigo do produto:");
		int codigo = scan.nextInt();
		System.out.println("Digite a descrição do produto:");
		String descricao = scan.next();
		System.out.println("Digite o estoque do produto:");
		int estoque = scan.nextInt();
		System.out.println("Digite o preço do produto:");
		Float preco = scan.nextFloat();
		Produto produto2 = new Produto(codigo,descricao,estoque,preco);
		
		/*System.out.println("Produto 1:\nCodigo:" + produto2.codigo + 
				"\nDescrição:" + produto2.descricao +
				"\nEstoque:" + produto2.estoque + 
				"\nPreço: R$" + produto2.preco);*/
		
		produto2.impressao();

		scan.close();
	}
}

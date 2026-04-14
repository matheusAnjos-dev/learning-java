package aula0609;


public class Main2 {

	public static void main(String[] args) {
		
		//Sintaxe Basica
		
		int varI = 0;
		//float varT = 2;
		//double VarD = 5;
		//boolean varB = true; //false
		//String varC = "C" ;
		String varS = "Olá, Mundo";
		
		//Saída de Dados
		
		System.out.println("Olá, mundo");
		System.out.println(varS);
		System.out.println("Olá, mundo:" + varI);
		
		//Estrutura de condição
		
		if(varI<0) {
			System.out.println("Olá, mundo");
		}
		else if (varI==0) {
			System.out.println("Igual a zero!");
		}
		else {
			System.out.println("Maior que zero!");
		}
		
		
		switch(varI) {
			case 1:{
				System.out.println("valor 1!");
			}
			case 2:{
				System.out.println("Valor 2!");
				break;
			}
		}
		
		//Estrutura de Repetição
		
		for (int i = 0; i < 10; i++) {
			System.out.println("Valor do i:" + i);
		}
		while(varI > 10) {
			System.out.println("Valor do varI:" + varI);
		}
		
		int opcao = 0;
		do {
			System.out.println("teste");
		} while (opcao!= 0
				);
		
	}

}

package aula1309;
import java.util.Scanner;


public class Main {

	public static void main(String[] args) {
		Agenda agenda = new Agenda();
		int opcao = 0;
		Scanner scan = new Scanner(System.in);
		
		do {
			System.out.println("1 - Cadastrar Pessoa"
					+"\n2 - Inserir Contato em Pessoa"
					+"\n3 - Imprimir uma Pessoa"
					+"\n4 - Imprimir Agenda"
					+"\5 - Excluir Pessoa"
					+"\n0 - Sair");
			opcao = scan.nextInt();
			
			switch (opcao){
				case 1:{
					Pessoa p = new Pessoa();
					System.out.println("Digite o nome da Pessoa: ");
					p.nome = scan.next();
					int opcao2 = 0; 
					int i = 0;
					do {
						System.out.println("Digite o tipo do Contato:");
						String tipo = scan.next();
						System.out.println("Digite o"+tipo+" do Contato:");
						String valor = scan.next();
						Contato c = new Contato(tipo,valor);
						p.adicionarContato(c);
						System.out.println("Deseja cadastrar um novo contato? 1 - SIM / 0 - NÃO.");
						opcao2 = scan.nextInt();
						i++;
						if(i == 6) {
							System.out.println("Não existem mais posições a serem cadastradas.");
						}
					}while(opcao2!=0 && i < 6);
					agenda.adicionarPessoa(p);
					break;
				}
				case 2:{
					int posicao = 0;
					int opcao2 = 0;
					int i = agenda.caderneta[posicao].contatos.length;
					System.out.println("Digite a posição do vetor de Pessoa:");
					posicao = scan.nextInt();
					do {
						System.out.println("Digite o tipo do Contato:");
						String tipo = scan.next();
						System.out.println("Digite o "+tipo+" do Contato:");
						String valor = scan.next();
						Contato c = new Contato(tipo,valor);
						agenda.caderneta[posicao].adicionarContato(c);
						System.out.println("Deseja cadastrar um novo contato? 1 - SIM / 0 - NÃO.");
						opcao2 = scan.nextInt();
						i++;
						if(i == 6) {
							System.out.println("Não existem mais posições a serem cadastradas.");
						}
					}while(opcao2 != 0 && i < 6);
					break;
				}
				case 3:{
					int posicao = 0;
					for(int i = 0; i<agenda.caderneta.length; i++) {
						if(agenda.caderneta[i] != null)
						System.out.println("Posição: " + i + " - " + agenda.caderneta[i].nome);
					}
					System.out.println("Digite uma posição do vetor:");
					posicao = scan.nextInt();
					agenda.caderneta[posicao].imprimirPessoa();
					
					break;
				}
				case 4:{
					agenda.imprimirAgenda();
					break;
				}
				case 5:{
					System.out.println("Digite o nome da pessoa a ser excluida:");
					String nome = scan.next();
					for (int i = 0; i < agenda.caderneta.length; i++) {
						if(agenda.caderneta[i] != null) {
							if(agenda.caderneta[i].nome.equals(nome)) {
								agenda.caderneta[i] = null;
							}
						}
					}
					break;
				}
		   }
		} while (opcao!=0);
		
		scan.close();
	}
	

}
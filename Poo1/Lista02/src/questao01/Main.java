package questao01;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
        System.out.println("Digite o tamanho para dicionário");
        int tamanho = scan.nextInt();
        Dicionario dicionario = new Dicionario(tamanho);
        int opcao = 0;
        do{
            System.out.println("1 - Inserir palavra no dicionário\n"
                    + "2 - Pesquisar palavra no dicionário\n"
                    + "3 - Imprimir Dicionário completo\n"
                    + "4 - Alterar 1 significado de 1 palavra\n"
                    + "5 - Excluir uma palavra do dicionário\n"
                    + "0 - Sair");
            opcao = scan.nextInt();
            switch(opcao){
                case 1:{
                    System.out.println("Digite a palavra:");
                    String termo = scan.next();
                    System.out.println("Digite a quantidade de significados dessa palavra:");
                    int quant = scan.nextInt();
                    Palavra p = new Palavra(termo,quant);
                    int opcao2 = 0, cont = 0;
                    do{
                        System.out.println("Digite o significado:");
                        String sig = scan.next();
                        p.incluiSignificado(sig);
                        cont++;
                        System.out.println("Deseja inserir mais um significado? "
                                + "\n1 - SIM 0 - NÃO");
                        opcao2 = scan.nextInt();
                    }while((opcao2!=0)&&(cont<p.getQuantSignificado()));
                    dicionario.inserePalavra(p);
                    break;
                }
                case 2:{
                    break;
                }
                case 3:{
                    break;
                }
                case 4:{
                    break;
                }
                case 5:{
                    break;
                }
            }
        }while(opcao!=0);

	}

}

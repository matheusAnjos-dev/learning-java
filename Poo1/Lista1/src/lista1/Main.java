package lista1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // midias para exibição na hora de escolher no emprestimo
        Midia midias[] = {
            new Midia("Romance", "Romance Moderno", 20),
            new Midia("Comedia", "Comedia Brasileira", 15),
            new Midia("Terror", "Terror Gótico", 10),
            new Midia("Aventura", "Aventura em equipe", 17),
            new Midia("Fantasia", "Dark Fantasy", 40),
            new Midia("Animação", "Animação Infantil", 5),
            new Midia("Anime", "Anime 2000s", 25),
            new Midia("Terror", "Terror Animado", 35),
            new Midia("Suspense", "Suspense", 12),
            new Midia("Documentário", "Documentário Criminal", 45)
        };

        System.out.println("Digite quantos empréstimos irá fazer:");
        int valor = scan.nextInt();
        Emprestimo emprestimo[] = new Emprestimo[valor];

        int opcao;
        do {
            System.out.println("\nMenu");
            System.out.println("1 - Cadastrar Empréstimo."
                    + "\n2 - Imprimir um Empréstimo."
                    + "\n3 - Imprimir Todos os Empréstimos Cadastrados."
                    + "\n0 - Sair.");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1:
                    int escolha;

                    System.out.println("\n----MENU DE CADASTRO----");
                    for (int j = 0; j < midias.length; j++) {
                        System.out.println(j + " - " + midias[j].tipo + " | " + midias[j].descricao + " | " + midias[j].valor);
                    }

                    for (int k = 0; k < valor; k++) {
                        emprestimo[k] = new Emprestimo();
                        emprestimo[k].midias = new Midia[5]; 

                        
                        System.out.println("\nDigite o nome do cliente para o empréstimo " + k + ":");
                        scan.nextLine(); 
                        emprestimo[k].cliente = scan.nextLine();

                        
                        System.out.println("Digite a data do empréstimo " + k + ":");
                        emprestimo[k].data = scan.nextLine();


                        System.out.println("\nQual mídia você deseja selecionar para o empréstimo " + k + "?");
                        escolha = scan.nextInt();
                        emprestimo[k].midias[0] = midias[escolha]; 
                    }
                    break; 

                case 2:
                    System.out.println("Digite o número do empréstimo que deseja visualizar (0 a " + (valor - 1) + "):");
                    int num = scan.nextInt();
                    if (num >= 0 && num < valor && emprestimo[num] != null) {
                        emprestimo[num].impressaoDados();
                    } else {
                        System.out.println("Número inválido ou empréstimo não cadastrado!");
                    }
                    break;

                case 3:
                    System.out.println("\n--- TODOS OS EMPRÉSTIMOS ---");
                    for (int i = 0; i < valor; i++) {
                        if (emprestimo[i] != null) {
                            System.out.println("\nEmpréstimo " + i + ":");
                            emprestimo[i].impressaoDados();
                        }
                    }
                    break;
            }

        } while (opcao != 0);

        scan.close();
    }
}

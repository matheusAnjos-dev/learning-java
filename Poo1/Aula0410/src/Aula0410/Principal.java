package Aula0410;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        ArrayList<Curso> cursos = new ArrayList<>();
        int opc;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Adicionar Curso");
            System.out.println("2 - Adicionar Turma no Curso");
            System.out.println("3 - Excluir Turma do Curso");
            System.out.println("4 - Adicionar Aluno na Turma");
            System.out.println("5 - Adicionar Modalidade na Turma");
            System.out.println("6 - Imprimir Curso");
            System.out.println("7 - Imprimir Turma");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1 -> {
                    System.out.print("Endereço do curso: ");
                    String end = sc.nextLine();
                    cursos.add(new Curso(end));
                }
                case 2 -> {
                    if (cursos.isEmpty()) { System.out.println("Nenhum curso cadastrado."); break; }
                    System.out.print("Índice do curso: ");
                    int i = sc.nextInt();
                    if (i >= 0 && i < cursos.size()) cursos.get(i).insereTurma(new Turma());
                }
                case 3 -> {
                    System.out.print("Índice do curso: ");
                    int i = sc.nextInt();
                    System.out.print("Índice da turma: ");
                    int t = sc.nextInt();
                    cursos.get(i).excluiTurma(t);
                }
                case 4 -> {
                    System.out.print("Curso: ");
                    int i = sc.nextInt();
                    System.out.print("Turma: ");
                    int t = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("CPF: "); String cpf = sc.nextLine();
                    System.out.print("Matrícula: "); int mat = sc.nextInt();
                    cursos.get(i).getTurmas().get(t).insereAluno(new Aluno());
                    
                }
                case 5 -> {
                    System.out.print("Curso: "); int i = sc.nextInt();
                    System.out.print("Turma: "); int t = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Descrição: "); String desc = sc.nextLine();
                    System.out.print("Professor: "); String nomeP = sc.nextLine();
                    System.out.print("Titulação: "); String tit = sc.nextLine();
                    System.out.print("Graduação: "); String grad = sc.nextLine();
                    System.out.print("Vagas: "); int vagas = sc.nextInt();
                    System.out.print("Início: "); int ini = sc.nextInt();
                    System.out.print("Fim: "); int fim = sc.nextInt();
                    Professor p = new Professor(nomeP, tit, grad);
                    cursos.get(i).getTurmas().get(t).insereModalidade(new Modalidade(desc, p, vagas, ini, fim));
                }
                case 6 -> {
                    System.out.print("Índice do curso: ");
                    int i = sc.nextInt();
                    cursos.get(i).imprimeCurso();
                }
                case 7 -> {
                    System.out.print("Índice do curso: "); int i = sc.nextInt();
                    System.out.print("Índice da turma: "); int t = sc.nextInt();
                    cursos.get(i).getTurmas().get(t).imprimeTurma();
                }
            }
        } while (opc != 0);
        sc.close();

		
	}

}

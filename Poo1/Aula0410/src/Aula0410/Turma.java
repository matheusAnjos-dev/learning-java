package Aula0410;
import java.util.ArrayList;

public class Turma {
	//ArrayList<NomeDaClasse> nomeDaLista = new ArrayList<>();
	ArrayList<Modalidade> modalidades = new ArrayList<>();
	ArrayList<Aluno> alunos = new ArrayList<>();
	
	//construtor
	public Turma() {
		
	}

	//Getters e Setters
	
	public ArrayList<Modalidade> getModalidades(){
		return modalidades;
	}
	
	public void setModalidade(ArrayList<Modalidade> modalidades) {
		this.modalidades = modalidades;
	}

	public ArrayList<Aluno> getAlunos() {
		return alunos;
	}

	public void setAlunos(ArrayList<Aluno> alunos) {
		this.alunos = alunos;
	}
	
	
	//Metodos
	
	public void insereModalidade(Modalidade modalidade) {
		modalidades.add(modalidade);
	}
	
	public void insereAluno(Aluno aluno) {
		alunos.add(aluno);
	}
	
	public void excluirAluno(int posicao) {
		alunos.remove(posicao);
	}
	
	
	public void imprimeTurma() {
		System.out.println("TURMA: ");
		System.out.println("Modalidades:");
		if(modalidades.isEmpty()) {
			System.out.println("Nenhuma modalidade encontrada");
		}
		else {
			for(Modalidade m : modalidades) { //variavel m tipo modalidade que vai percorrer a lista modalidades
				System.out.println("- " + m);
			}
		}
		if(alunos.isEmpty()) {
			System.out.println("Nenhum aluno encontrado");
		}
		else {
			for(Aluno a : alunos) {
				System.out.println("- " + a);
			}
		}
		
		
	}
	
	
}

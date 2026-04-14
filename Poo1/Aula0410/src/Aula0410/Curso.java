package Aula0410;
import java.util.ArrayList;

public class Curso {
	//atributos
	private String endereco;
	ArrayList<Turma> turmas = new ArrayList<>();
	
	//Construtor
	public Curso(String endereco) {
		this.endereco = endereco;
	}
	
	
	//getters e setters
	public String getEndereco() {
		return endereco;
	}
	
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	
	public ArrayList<Turma> getTurmas(){
		return turmas;
	}
	
	public void setTurmas(ArrayList<Turma> turmas) {
		this.turmas = turmas;
	}
	//metodos
	public void insereTurma(Turma turma) {
		turmas.add(turma);
	}
	
	public void excluiTurma(int posicao) {
		turmas.remove(posicao);
	}
	
	
	public void imprimeCurso() {
		System.out.println("Curso: ");
		System.out.println("Endereço: " + endereco);
		
		if(turmas.isEmpty()) {
			System.out.println("Nenhuma turma cadastrada.");
		}
		else {
			System.out.println("\nTurmas cadastradas:");
			for(int i = 0; i < turmas.size(); i++) {
				System.out.println((i+1) + "\nTurma:");
				turmas.get(i).imprimeTurma();
			}
		}
	}
	

}

package Aula0410;

public class Aluno {
	
	private int matricula;
	private String nome;
	private String cpf;
	
	//constutor
	
	public Aluno() {
		
	}
	
	public Aluno(int matricula) {
		this.matricula = matricula;
	}


	//getters e setters
	public int getMatricula() {
		return matricula;
	}


	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getCpf() {
		return cpf;
	}


	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	
	//metodos
	
	public String retornaAluno() {
		
		String retorno = "Nome: " + nome +
						"\nMatricula:" + matricula +
						"\nCPF:" + cpf;
		
		return retorno;
	}
	

}

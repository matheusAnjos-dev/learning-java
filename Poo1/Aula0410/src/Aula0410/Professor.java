package Aula0410;

public class Professor {
	
	//atributos
	private String nome;
	private String titulacaoMaxima;
	private String graduacao;
	
	//construtores
	public Professor(String nome,String titulacaoMaxima, String graduacao) {
		
		this.nome = nome;
		this.titulacaoMaxima = titulacaoMaxima;
		this.graduacao = graduacao;
		
	}
	
	public Professor() {
		
	}
	
	//getters e setters
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getTitulacaoMaxima() {
		return titulacaoMaxima;
	}
	
	public void setTitulacaoMaxima(String titulacaoMaxima) {
		this.titulacaoMaxima = titulacaoMaxima;
	}
	
	public String getGraduacao() {
		return graduacao;
	}
	
	public void setGraduacao(String graduacao) {
		this.graduacao = graduacao;
	}
	
	//metodos
	
	public String retornaProfessor() {
		return "Nome:" + nome + "\nTitulação Maxima:" + titulacaoMaxima + "\nGraduação:" + graduacao;
	}

}

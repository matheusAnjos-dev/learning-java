package Aula0410;

public class Modalidade {
	
	private String descricao;
	private Professor professor;
	private int quantVagas;
	private int horarioInicio;
	private int horarioFim;
	
	public Modalidade() {
		
	}
	
	public Modalidade(String descricao, int horarioInicio, int horarioFim) {
		this.descricao = descricao;
		this.horarioInicio = horarioInicio;
		this.horarioFim = horarioFim;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Professor getProfessor() {
		return professor;
	}

	public void setProfessor(Professor professor) {
		this.professor = professor;
	}

	public int getQuantVagas() {
		return quantVagas;
	}

	public void setQuantVagas(int quantVagas) {
		this.quantVagas = quantVagas;
	}

	public int getHorarioInicio() {
		return horarioInicio;
	}

	public void setHorarioInicio(int horarioInicio) {
		this.horarioInicio = horarioInicio;
	}

	public int getHorarioFim() {
		return horarioFim;
	}

	public void setHorarioFim(int horarioFim) {
		this.horarioFim = horarioFim;
	}
	
	public String retornaModalidade() {
		
		return "Descrição" + descricao 
				+ "\nProfessor:" + professor
				+ "\nQuantidade de vagas" + quantVagas
				+ "\nHorario de Inicio" + horarioInicio
				+"\nHorario de fim" + horarioFim;
	}
	
	
	
	
		
}

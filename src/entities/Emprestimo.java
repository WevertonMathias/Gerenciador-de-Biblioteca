package entities;

import java.time.LocalDate;


public class Emprestimo {
	private Integer id;
	private Integer idLivro;
	private Integer idUsuario;
	private LocalDate dataEmprestimo;
	private LocalDate dataDevolucao;
	
	public Emprestimo() {
	}

	public Emprestimo(Integer id, Integer idLivro, Integer idUsuario, LocalDate dataEmprestimo,
			LocalDate dataDevolucao) {
		this.id = id;
		this.idLivro = idLivro;
		this.idUsuario = idUsuario;
		this.dataEmprestimo = dataEmprestimo;
		this.dataDevolucao = dataDevolucao;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getIdLivro() {
		return idLivro;
	}

	public void setIdLivro(Integer idLivro) {
		this.idLivro = idLivro;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public LocalDate getDataEmprestimo() {
		return dataEmprestimo;
	}

	public void setDataEmprestimo(LocalDate dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}

	public LocalDate getDataDevolucao() {
		return dataDevolucao;
	}

	public void setDataDevolucao(LocalDate dataDevolucao) {
		this.dataDevolucao = dataDevolucao;
	}


	@Override
	public String toString() {
		return "Emprestimo ID= " + id 
				+ ", idLivro =" + idLivro
				+ ", idUsuario =" + idUsuario 
				+ ", dataEmprestimo =" + dataEmprestimo 
				+ ", dataDevolucao =" + dataDevolucao;
	}

	
}

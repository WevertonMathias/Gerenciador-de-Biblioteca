package entities;

public class Livro {
	private Integer id;
	private String titulo;
	private String autor;
	private Integer anoPublicacao;
	private boolean disponivel;
	
	public Livro() {
	}

	public Livro(Integer id, String titulo, String autor, Integer anoPublicacao, boolean disponivel) {
		this.id = id;
		this.titulo = titulo;
		this.autor = autor;
		this.anoPublicacao = anoPublicacao;
		this.disponivel = disponivel;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public Integer getAnoPublicacao() {
		return anoPublicacao;
	}

	public void setAnoPublicacao(Integer anoPublicacao) {
		this.anoPublicacao = anoPublicacao;
	}
	
	

	public boolean getDisponivel() {
		return disponivel;
	}

	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}

	@Override
	public String toString() {
		return "ID= " + id 
				+ ", titulo= " + titulo 
				+ ", autor= " + autor 
				+ ", anoPublicacao= " + anoPublicacao
				+ ", disponivel= " + disponivel;
	}

}

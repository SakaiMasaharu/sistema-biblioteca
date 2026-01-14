package src;

public class Titulo {

	private int id;
	private String nome;
	private int prazo;

	public Titulo(String nome, int prazo) {
		this.nome = nome;
		this.prazo = prazo;
	}

	public Titulo(int id, String nome, int prazo) {
		this.id = id;
		this.nome = nome;
		this.prazo = prazo;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public int getPrazo() {
		return prazo;
	}
}
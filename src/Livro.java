package src;

public class Livro {

	/* Código identificador do livro (chave de negócio) */
	private int codigo;

	/* Indica se o livro é exemplar único da biblioteca */
	private boolean exemplarBiblioteca;

	/* Associações */
	private Titulo titulo;
	private Autor autor;
	private Area area;

	/*
	 * Construtor usado ao CRIAR um novo livro (ex.: cadastro).
	 * O estado de exemplarBiblioteca deve ser informado explicitamente.
	 */
	public Livro(Titulo titulo, Autor autor, Area area, int codigo, boolean exemplarBiblioteca) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.autor = autor;
		this.area = area;
		this.exemplarBiblioteca = exemplarBiblioteca;
	}

	/*
	 * Getter padrão (necessário para DAO, persistência e frameworks)
	 */
	public boolean isExemplarBiblioteca() {
		return exemplarBiblioteca;
	}

	/*
	 * Regra de negócio:
	 * Retorna true se o livro PODE ser emprestado.
	 */
	public boolean verificaLivro() {
		return !exemplarBiblioteca;
	}

	public int getCodigo() {
		return codigo;
	}

	public Titulo getTitulo() {
		return titulo;
	}

	public Autor getAutor() {
		return autor;
	}

	public Area getArea() {
		return area;
	}

	public int verPrazo() {
		return titulo.getPrazo();
	}
}
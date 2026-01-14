package src;

import java.util.Calendar;
import java.util.Date;

/*
 * Entidade de domínio Item
 * Representa um livro emprestado dentro de um empréstimo.
 */
public class Item {

	/* Identificador do item (persistência) */
	private int id;

	/* Identificador do empréstimo ao qual o item pertence */
	private int emprestimoId;

	/* Livro associado ao item */
	private Livro livro;

	/* Data prevista ou efetiva de devolução */
	private Date dataDevolucao;

	/* Indica se o item já foi devolvido */
	private boolean devolvido;

	/* ===== Construtores ===== */

	/* Construtor padrão (usado pelo DAO) */
	public Item() {
		this.devolvido = false;
	}

	/* Construtor usado no empréstimo */
	public Item(Livro livro) {
		this.livro = livro;
		this.devolvido = false;
	}

	/* ===== Getters ===== */

	public int getId() {
		return id;
	}

	public int getEmprestimoId() {
		return emprestimoId;
	}

	public Livro getLivro() {
		return livro;
	}

	public Date getDataDevolucao() {
		return dataDevolucao;
	}

	public boolean isDevolvido() {
		return devolvido;
	}

	/* ===== Setters (usados pela camada DAO) ===== */

	public void setId(int id) {
		this.id = id;
	}

	public void setEmprestimoId(int emprestimoId) {
		this.emprestimoId = emprestimoId;
	}

	public void setLivro(Livro livro) {
		this.livro = livro;
	}

	public void setDataDevolucao(Date dataDevolucao) {
		this.dataDevolucao = dataDevolucao;
	}

	public void setDevolvido(boolean devolvido) {
		this.devolvido = devolvido;
	}

	/* ===== Comportamento de domínio ===== */

	/*
	 * Calcula a data prevista de devolução do item
	 * com base na data do empréstimo e no prazo do livro.
	 */
	public Date calculaDataDevolucao(Date dataEmprestimo) {

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dataEmprestimo);

		int prazo = livro.verPrazo();
		calendar.add(Calendar.DATE, prazo);

		this.dataDevolucao = calendar.getTime();
		return this.dataDevolucao;
	}

	/*
	 * Verifica se houve atraso na devolução.
	 * Usado no caso de uso Devolver Livro.
	 */
	public boolean verificaAtraso(Date dataDevolucaoReal) {
		return dataDevolucaoReal.after(this.dataDevolucao);
	}
}
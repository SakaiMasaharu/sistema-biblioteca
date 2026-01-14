package src;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/*
 * Entidade de domínio Emprestimo
 * Representa um empréstimo realizado por um aluno.
 */
public class Emprestimo {

	/* Identificador do empréstimo */
	private int id;

	/* Identificador do RA do Aluno */
	private String raAluno;

	/* Datas do empréstimo */
	private Date dataEmprestimo;
	private Date dataPrevista;

	/* Indica se o empréstimo foi finalizado */
	private boolean finalizado;

	/* Itens associados ao empréstimo */
	private List<Item> itens;

	/* Construtor padrão (novo empréstimo) */
	public Emprestimo() {
		this.dataEmprestimo = new Date();
		this.finalizado = false; // empréstimo inicia ativo
		this.itens = new ArrayList<>();
	}

	/* ===== Getters ===== */

	public int getId() {
		return id;
	}

	public String getRaAluno() {
		return raAluno;
	}

	public Date getDataEmprestimo() {
		return dataEmprestimo;
	}

	public Date getDataPrevista() {
		return dataPrevista;
	}

	public boolean isFinalizado() {
		return finalizado;
	}

	public List<Item> getItens() {
		return itens;
	}

	public int getQuantidadeItens() {
		return itens.size();
	}

	/* ===== Setters (usados pela camada DAO) ===== */

	public void setId(int id) {
		this.id = id;
	}

	public void setRaAluno(String raAluno) {
		this.raAluno = raAluno;
	}

	public void setDataEmprestimo(Date dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}

	public void setDataPrevista(Date dataPrevista) {
		this.dataPrevista = dataPrevista;
	}

	public void setFinalizado(boolean finalizado) {
		this.finalizado = finalizado;
	}

	public void setItens(List<Item> itens) {
		this.itens = itens;
	}

	/* ===== Comportamento de domínio ===== */

	/*
	 * Adiciona um item ao empréstimo.
	 * A criação do Item é responsabilidade do Controller.
	 */
	public void adicionarItem(Item item) {
		this.itens.add(item);
	}

	/*
	 * Calcula a data final de devolução do empréstimo.
	 * A maior data entre os itens é utilizada como base.
	 * Regra adicional: após o 2º livro, soma-se 2 dias por livro extra.
	 */
	public void calcularDataDevolucao() {

		Date maiorData = dataEmprestimo;

		for (Item item : itens) {
			Date dataItem = item.calculaDataDevolucao(dataEmprestimo);
			if (dataItem.after(maiorData)) {
				maiorData = dataItem;
			}
		}

		// Regra adicional: mais de 2 livros
		if (itens.size() > 2) {
			int diasExtras = (itens.size() - 2) * 2;
			Calendar cal = Calendar.getInstance();
			cal.setTime(maiorData);
			cal.add(Calendar.DATE, diasExtras);
			maiorData = cal.getTime();
		}

		this.dataPrevista = maiorData;

		// Atualiza a data prevista em todos os itens
		for (Item item : itens) {
			item.setDataDevolucao(dataPrevista);
		}
	}
}
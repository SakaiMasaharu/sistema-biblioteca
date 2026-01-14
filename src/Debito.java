package src;

import java.util.Date;

/*
 * Entidade de domínio Debito
 * Representa uma multa gerada por atraso na devolução.
 */
public class Debito {

	private int id; // gerado pelo banco
	private String raAluno; // aluno responsável
	private double valor; // valor da multa
	private Date data; // data de geração
	private boolean pago; // status do débito

	/* Construtor padrão (usado pelo DAO) */
	public Debito() {
	}

	/* Construtor usado no caso de uso Devolver Livro */
	public Debito(String raAluno, double valor) {
		this.raAluno = raAluno;
		this.valor = valor;
		this.data = new Date();
		this.pago = false;
	}

	/* ===== Getters e Setters ===== */

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getRaAluno() {
		return raAluno;
	}

	public void setRaAluno(String raAluno) {
		this.raAluno = raAluno;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public boolean isPago() {
		return pago;
	}

	public void setPago(boolean pago) {
		this.pago = pago;
	}
}
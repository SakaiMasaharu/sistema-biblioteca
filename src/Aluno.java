package src;

/*
 * Entidade de domínio Aluno.
 * Representa apenas o estado do aluno no sistema.
 * Regras de negócio e persistência são tratadas
 * pelas camadas Controller e DAO.
 */
public class Aluno {

	/* Registro Acadêmico do aluno */
	private String ra;

	public Aluno(String ra) {
		this.ra = ra;
	}

	/* Retorna o RA do aluno */
	public String getRa() {
		return ra;
	}

	/* Atualiza o RA do aluno */
	public void setRa(String ra) {
		this.ra = ra;
	}
}
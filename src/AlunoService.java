package src;

public class AlunoService {

    private AlunoDAO alunoDAO;

    public AlunoService() {
        this.alunoDAO = new AlunoDAO();
    }

    /* Verifica se o aluno existe no banco */
    public boolean verificaAluno(String ra) {
        return alunoDAO.buscarPorRA(ra) != null;
    }
}
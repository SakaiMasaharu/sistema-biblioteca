package src;

import java.util.List;

/*
 * CadastroAlunoController
 * Controlador do Caso de Uso: Cadastrar / Manter Aluno
 * Coordena as operações e delega persistência ao AlunoDAO.
 */
public class CadastroAlunoController {

    private AlunoDAO alunoDAO;

    public CadastroAlunoController() {
        this.alunoDAO = new AlunoDAO();
    }

    /*
     * Cadastra um novo aluno.
     */
    public void cadastrarAluno(Aluno aluno) {

        if (alunoDAO.buscarPorRA(aluno.getRa()) != null) {
            throw new RuntimeException("Aluno já cadastrado.");
        }

        alunoDAO.salvar(aluno);
    }

    /*
     * Atualiza os dados de um aluno existente.
     */
    public void atualizarAluno(Aluno aluno) {

        if (aluno == null || aluno.getRa() == null || aluno.getRa().isEmpty()) {
            throw new IllegalArgumentException("RA do aluno inválido.");
        }

        if (!alunoDAO.existe(aluno.getRa())) {
            System.out.println("Aluno não encontrado para atualização.");
            return;
        }

        alunoDAO.atualizar(aluno);
        System.out.println("Aluno atualizado com sucesso.");
    }

    /*
     * Remove um aluno pelo RA.
     */
    public void removerAluno(String ra) {

        if (ra == null || ra.isEmpty()) {
            throw new IllegalArgumentException("RA inválido.");
        }

        if (!alunoDAO.existe(ra)) {
            System.out.println("Aluno não encontrado para remoção.");
            return;
        }

        alunoDAO.remover(ra);
        System.out.println("Aluno removido com sucesso.");
    }

    /*
     * Lista todos os alunos cadastrados.
     */
    public List<Aluno> listarAlunos() {
        return alunoDAO.listar();
    }
}
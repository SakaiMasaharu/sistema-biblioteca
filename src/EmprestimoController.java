package src;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EmprestimoController {

    private AlunoService alunoService;
    private LivroDAO livroDAO;
    private EmprestimoDAO emprestimoDAO;
    private ItemDAO itemDAO;
    private DebitoDAO debitoDAO;

    public EmprestimoController() {
        /* Controller instancia os serviços e DAOs necessários */
        this.alunoService = new AlunoService();
        this.livroDAO = new LivroDAO();
        this.emprestimoDAO = new EmprestimoDAO();
        this.itemDAO = new ItemDAO();
        this.debitoDAO = new DebitoDAO();
    }

    /*
     * Controlador do Caso de Uso: Emprestar Livro
     * Coordena o fluxo, valida regras e delega persistência.
     */
    public Emprestimo emprestarLivros(String raAluno, List<Integer> codigosLivros) {

        /* Verifica se o aluno existe */
        if (!alunoService.verificaAluno(raAluno)) {
            System.out.println("Aluno não cadastrado.");
            return null;
        }

        /* Verifica se o aluno possui débito */
        if (debitoDAO.existeDebitoParaAluno(raAluno)) {
            System.out.println("Aluno possui débito.");
            return null;
        }

        /* Cria o empréstimo (entidade de domínio) */
        Emprestimo emprestimo = new Emprestimo();

        /* Evita adicionar o mesmo livro mais de uma vez */
        Set<Integer> codigosProcessados = new HashSet<>();

        /* Para cada código informado, busca o livro no banco */
        for (Integer codigo : codigosLivros) {

            if (codigosProcessados.contains(codigo)) {
                continue;
            }

            Livro livro = livroDAO.buscarPorCodigo(codigo);

            /* Verifica se o livro existe e NÃO é exemplar único */
            if (livro != null && !livro.isExemplarBiblioteca()) {
                Item item = new Item(livro);
                emprestimo.adicionarItem(item);
                codigosProcessados.add(codigo);
            }
        }

        /* Caso nenhum livro válido tenha sido informado */
        if (emprestimo.getItens().isEmpty()) {
            System.out.println("Nenhum livro disponível para empréstimo.");
            return null;
        }

        /* Calcula a data final de devolução */
        emprestimo.calcularDataDevolucao();

        /* Persiste o empréstimo (gera ID no banco) */
        emprestimoDAO.salvar(emprestimo, raAluno);

        /* Persiste os itens associados ao empréstimo */
        for (Item item : emprestimo.getItens()) {
            itemDAO.salvar(item, emprestimo.getId());
        }

        return emprestimo;
    }
}
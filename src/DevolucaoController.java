package src;

import java.util.Date;

/*
 * DevolucaoController
 * Controlador do Caso de Uso: Devolver Livro
 */
public class DevolucaoController {

    private ItemDAO itemDAO;
    private EmprestimoDAO emprestimoDAO;
    private DebitoDAO debitoDAO;

    public DevolucaoController() {
        this.itemDAO = new ItemDAO();
        this.emprestimoDAO = new EmprestimoDAO();
        this.debitoDAO = new DebitoDAO();
    }

    /*
     * Executa o caso de uso Devolver Livro
     */
    public void devolverLivro(int codigoLivro) {

        // (3) Localiza o item de empréstimo ativo pelo código do livro
        Item item = itemDAO.buscarItemAtivoPorCodigoLivro(codigoLivro);

        if (item == null) {
            System.out.println("Livro não encontrado ou não está emprestado.");
            return;
        }

        // Data atual (devolução real)
        Date dataDevolucaoReal = new Date();

        // (4) Registra a devolução do item
        itemDAO.registrarDevolucao(item.getId(), dataDevolucaoReal);

        // (5) Busca o empréstimo para obter data prevista e aluno
        Emprestimo emprestimo = emprestimoDAO.buscarPorId(item.getEmprestimoId());

        if (emprestimo == null) {
            System.out.println("Erro ao localizar o empréstimo.");
            return;
        }

        Date dataPrevista = emprestimo.getDataPrevista();

        // (6) Verifica atraso
        if (dataDevolucaoReal.after(dataPrevista)) {

            // (6.1) Calcula multa
            long atrasoMillis = dataDevolucaoReal.getTime() - dataPrevista.getTime();
            long diasAtraso = atrasoMillis / (1000 * 60 * 60 * 24);

            // Regra simples: R$ 2,00 por dia de atraso
            double valorMulta = diasAtraso * 2.0;

            if (valorMulta > 0) {

                // (6.2) Registra débito para o aluno
                Debito debito = new Debito(
                        emprestimo.getRaAluno(),
                        valorMulta);

                debitoDAO.salvar(debito);
            }
        }

        // (7) Verifica se ainda existem itens pendentes
        boolean existemItensPendentes = itemDAO.existeItemPendente(item.getEmprestimoId());

        // (8) Finaliza o empréstimo se todos os itens foram devolvidos
        if (!existemItensPendentes) {
            emprestimoDAO.finalizarEmprestimo(item.getEmprestimoId());
        }

        // (9) Confirmação
        System.out.println("Devolução realizada com sucesso.");
    }
}
package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmprestimoUI {

    private EmprestimoController controller;

    public EmprestimoUI() {
        /* A UI conhece apenas o Controller */
        controller = new EmprestimoController();
    }

    /* Método responsável por iniciar a interface do empréstimo */
    public void iniciar() {

        Scanner entrada = InputUtils.scanner();
        List<Integer> codigosLivros = new ArrayList<Integer>();

        System.out.print("Digite o RA do Aluno: ");
        String ra = entrada.nextLine();

        System.out.print("Digite a quantidade de livros a emprestar: ");
        int quantidade = entrada.nextInt();

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite o código do livro " + (i + 1) + ": ");
            codigosLivros.add(entrada.nextInt());
        }

        /* Chamada ao Controller */
        Emprestimo emprestimo = controller.emprestarLivros(ra, codigosLivros);

        /* Exibe o resultado apenas se o empréstimo foi realizado */
        if (emprestimo != null) {
            exibirEmprestimo(emprestimo);
        } else {
            System.out.println("Empréstimo não realizado.");
        }
    }

    /* Método responsável apenas por exibir os dados do empréstimo */
    private void exibirEmprestimo(Emprestimo emprestimo) {

        System.out.println("\n=== DADOS DO EMPRÉSTIMO ===");
        System.out.println("Quantidade de livros: " + emprestimo.getQuantidadeItens());
        System.out.println("Data de Empréstimo: " + emprestimo.getDataEmprestimo());
        System.out.println("Data de Devolução: " + emprestimo.getDataPrevista());
    }
}
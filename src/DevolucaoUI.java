package src;

import java.util.Scanner;

/*
 * DevolucaoUI
 * Classe Boundary do Caso de Uso: Devolver Livro
 * Responsável apenas pela interação com o usuário.
 */
public class DevolucaoUI {

    private Scanner scanner = InputUtils.scanner();
    private DevolucaoController controller = new DevolucaoController();

    /*
     * Inicia o fluxo do caso de uso Devolver Livro
     */
    public void iniciar() {

        System.out.println("=== DEVOLUÇÃO DE LIVRO ===");
        System.out.print("Informe o código do livro a ser devolvido: ");

        String entrada = scanner.nextLine();
        int codigoLivro = Integer.parseInt(entrada);

        controller.devolverLivro(codigoLivro);

    }
}
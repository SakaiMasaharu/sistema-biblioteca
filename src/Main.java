package src;

import java.util.Scanner;

/*
 * Main
 * Ponto de entrada do sistema.
 * Atua como menu principal (Boundary).
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = InputUtils.scanner();

        CadastroAlunoUI cadastroAlunoUI = new CadastroAlunoUI();
        CadastroLivroUI cadastroLivroUI = new CadastroLivroUI();
        EmprestimoUI emprestimoUI = new EmprestimoUI();
        DevolucaoUI devolucaoUI = new DevolucaoUI();

        while (true) {

            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Listar Alunos");
            System.out.println("3 - Cadastrar Livro");
            System.out.println("4 - Listar Livros");
            System.out.println("5 - Emprestar Livro");
            System.out.println("6 - Devolver Livro");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String entrada = scanner.nextLine();
            int opcao;

            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Digite um número.");
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastroAlunoUI.iniciarCadastro();
                    break;
                case 2:
                    cadastroAlunoUI.listarAlunos();
                    break;
                case 3:
                    cadastroLivroUI.iniciarCadastro();
                    break;
                case 4:
                    cadastroLivroUI.listarLivros();
                    break;
                case 5:
                    emprestimoUI.iniciar();
                    break;
                case 6:
                    devolucaoUI.iniciar();
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
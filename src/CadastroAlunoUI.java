package src;

import java.util.List;
import java.util.Scanner;

public class CadastroAlunoUI {

    private CadastroAlunoController controller;
    private Scanner scanner = InputUtils.scanner();

    public CadastroAlunoUI() {
        this.controller = new CadastroAlunoController();
    }

    public void iniciar() {

        int opcao = -1;

        do {
            System.out.println("\n=== CADASTRO DE ALUNO ===");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Remover aluno");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;

                case 2:
                    listarAlunos();
                    break;

                case 3:
                    removerAluno();
                    break;

                case 0:
                    System.out.println("Retornando ao menu anterior...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    /* Método público chamado pelo Main */
    public void iniciarCadastro() {
        cadastrarAluno();
    }

    private void cadastrarAluno() {
        System.out.print("\nInforme o RA do aluno: ");
        String ra = scanner.nextLine();

        try {
            Aluno aluno = new Aluno(ra);
            controller.cadastrarAluno(aluno);
            System.out.println("Aluno cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar aluno:");
            System.out.println(e.getMessage());
        }
    }

    public void listarAlunos() {
        List<Aluno> alunos = controller.listarAlunos();

        System.out.println("\n=== LISTA DE ALUNOS ===");
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (Aluno aluno : alunos) {
            System.out.println("RA: " + aluno.getRa());
        }
    }

    private void removerAluno() {
        System.out.print("\nInforme o RA do aluno a ser removido: ");
        String ra = scanner.nextLine();

        try {
            controller.removerAluno(ra);
            System.out.println("Aluno removido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao remover aluno:");
            System.out.println(e.getMessage());
        }
    }
}
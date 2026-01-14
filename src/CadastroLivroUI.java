package src;

import java.util.Scanner;

/*
 * CadastroLivroUI
 * Classe de interface (Boundary) responsável pela interação com o usuário
 * no Caso de Uso: Cadastrar Livro.
 */
public class CadastroLivroUI {

    private CadastroLivroController controller;
    private Scanner scanner = InputUtils.scanner();

    public CadastroLivroUI() {
        this.controller = new CadastroLivroController();
    }

    /* ===== Método público chamado pelo Main ===== */
    public void iniciarCadastro() {
        cadastrarLivro();
    }

    /* ===== Fluxo interno de cadastro ===== */
    private void cadastrarLivro() {

        System.out.println("\n=== CADASTRO DE LIVRO ===");

        try {
            System.out.print("Código do livro: ");
            int codigo = Integer.parseInt(scanner.nextLine());

            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            System.out.print("Prazo de devolução (dias): ");
            int prazo = Integer.parseInt(scanner.nextLine());

            System.out.print("Autor: ");
            String autor = scanner.nextLine();

            System.out.print("Área: ");
            String area = scanner.nextLine();

            System.out.print("Exemplar da biblioteca? (s/n): ");
            String resposta = scanner.nextLine().trim().toLowerCase();

            boolean exemplarBiblioteca = resposta.equals("s") || resposta.equals("sim");

            controller.cadastrarLivro(
                    codigo,
                    titulo,
                    prazo,
                    autor,
                    area,
                    exemplarBiblioteca);

            System.out.println("\nLivro cadastrado com sucesso!");

        } catch (Exception e) {
            System.out.println("\nErro ao cadastrar livro:");
            System.out.println(e.getMessage());
        }
    }

    /* ===== Método público para listagem ===== */
    public void listarLivros() {

        System.out.println("\n=== LISTA DE LIVROS ===");

        controller.listarLivros().forEach(livro -> {
            System.out.println(
                    "Código: " + livro.getCodigo() +
                            " | Título: " + livro.getTitulo().getNome() +
                            " | Autor: " + livro.getAutor().getNome() +
                            " | Área: " + livro.getArea().getDescricao() +
                            " | Exemplar Biblioteca: " +
                            (livro.isExemplarBiblioteca() ? "Sim" : "Não"));
        });
    }
}
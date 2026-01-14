package src;

import java.util.Scanner;

public final class InputUtils {

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputUtils() {
        // Classe utilitária - não instanciável
    }

    public static Scanner scanner() {
        return SCANNER;
    }

    /**
     * Método opcional para encerrar o Scanner
     * Deve ser chamado APENAS no encerramento do sistema.
     */
    public static void close() {
        // Só fecha no final do programa
        // SCANNER.close();
    }
}
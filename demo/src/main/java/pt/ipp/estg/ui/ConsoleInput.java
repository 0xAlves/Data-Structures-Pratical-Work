package pt.ipp.estg.ui;

import java.io.Console;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.Scanner;

/**
 * Leitura validada de dados da consola: repete a pergunta até a resposta ser
 * válida.
 */
public class ConsoleInput {

    private final Scanner scanner;
    private final PrintStream out;

    /**
     * Cria o leitor.
     *
     * @param in origem dos dados
     * @param out destino das mensagens
     */
    public ConsoleInput(InputStream in, PrintStream out) {
        // usa a codificação da consola (no Windows não é UTF-8), para que os
        // acentos escritos pelo utilizador sejam lidos corretamente
        Console console = System.console();
        Charset charset = console != null ? console.charset() : Charset.defaultCharset();
        this.scanner = new Scanner(in, charset);
        this.out = out;
    }

    /**
     * Lê uma linha (pode ser vazia).
     *
     * @param prompt texto a mostrar
     * @return a linha lida, sem espaços nas pontas
     */
    public String readLine(String prompt) {
        out.print(prompt);
        out.flush();
        if (!scanner.hasNextLine()) {
            throw new InputClosedException();
        }
        return scanner.nextLine().trim();
    }

    /**
     * Lê uma linha não vazia.
     *
     * @param prompt texto a mostrar
     * @return a linha lida
     */
    public String readNonEmpty(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (!s.isEmpty()) {
                return s;
            }
            out.println("  Valor obrigatório.");
        }
    }

    /**
     * Lê um inteiro entre min e max (inclusive).
     *
     * @param prompt texto a mostrar
     * @param min valor mínimo
     * @param max valor máximo
     * @return o inteiro lido
     */
    public int readInt(String prompt, int min, int max) {
        while (true) {
            String s = readLine(prompt);
            try {
                int v = Integer.parseInt(s);
                if (v >= min && v <= max) {
                    return v;
                }
            } catch (NumberFormatException ex) {
                // repete
            }
            out.println("  Introduza um número inteiro entre " + min + " e " + max + ".");
        }
    }

    /**
     * Lê um inteiro, devolvendo o valor por omissão se a linha estiver vazia.
     *
     * @param prompt texto a mostrar
     * @param min valor mínimo
     * @param max valor máximo
     * @param defaultValue valor por omissão
     * @return o inteiro lido
     */
    public int readIntOrDefault(String prompt, int min, int max, int defaultValue) {
        while (true) {
            String s = readLine(prompt);
            if (s.isEmpty()) {
                return defaultValue;
            }
            try {
                int v = Integer.parseInt(s);
                if (v >= min && v <= max) {
                    return v;
                }
            } catch (NumberFormatException ex) {
                // repete
            }
            out.println("  Introduza um número inteiro entre " + min + " e " + max + " (Enter = " + defaultValue + ").");
        }
    }

    /**
     * Pergunta sim/não.
     *
     * @param prompt texto a mostrar
     * @return true para "s"/"sim"
     */
    public boolean readYesNo(String prompt) {
        while (true) {
            String s = readLine(prompt + " (s/n): ").toLowerCase();
            if (s.equals("s") || s.equals("sim")) {
                return true;
            }
            if (s.equals("n") || s.equals("nao") || s.equals("não")) {
                return false;
            }
            out.println("  Responda 's' ou 'n'.");
        }
    }
}

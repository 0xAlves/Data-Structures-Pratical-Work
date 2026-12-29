package pt.ipp.estg.ui;

import datastructures.implementations.lists.ArrayOrderedList;
import datastructures.implementations.lists.ArrayUnorderedList;
import java.io.File;
import java.io.PrintStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import pt.ipp.estg.io.MapLoader;
import pt.ipp.estg.io.MapValidationException;
import pt.ipp.estg.model.GameMap;

/**
 * Utilitários de menus da consola.
 */
public final class Menus {

    private Menus() {
    }

    /**
     * Converte um elemento em texto para mostrar num menu.
     *
     * @param <T> tipo do elemento
     */
    @FunctionalInterface
    public interface Labeler<T> {

        /**
         * @param item o elemento
         * @return o texto a mostrar
         */
        String label(T item);
    }

    /**
     * Mostra uma lista numerada e pede ao utilizador que escolha um elemento.
     *
     * @param <T> tipo dos elementos
     * @param in leitor
     * @param out destino
     * @param title título
     * @param items elementos
     * @param labeler conversão para texto
     * @return o elemento escolhido, ou null se escolher 0 (voltar) ou a lista
     * estiver vazia
     */
    public static <T> T choose(ConsoleInput in, PrintStream out, String title,
            ArrayUnorderedList<T> items, Labeler<T> labeler) {
        if (items.isEmpty()) {
            out.println("  (nada para escolher)");
            return null;
        }
        out.println(title);
        int i = 1;
        for (T item : items) {
            out.println("  " + i++ + ". " + labeler.label(item));
        }
        out.println("  0. Voltar");
        int choice = in.readInt("> ", 0, items.size());
        if (choice == 0) {
            return null;
        }
        i = 1;
        for (T item : items) {
            if (i++ == choice) {
                return item;
            }
        }
        return null;
    }

    /**
     * Pede ao utilizador um ficheiro de mapa: lista os ficheiros .json da pasta
     * dos mapas (por ordem alfabética) ou aceita um caminho escrito.
     *
     * @param in leitor
     * @param out destino
     * @param settings configuração
     * @return o caminho escolhido, ou null se o utilizador voltar atrás
     */
    public static Path chooseMapFile(ConsoleInput in, PrintStream out, AppSettings settings) {
        ArrayOrderedList<String> names = new ArrayOrderedList<>();
        File[] files = settings.getMapsFolder().toFile().listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isFile() && f.getName().toLowerCase().endsWith(".json")) {
                    names.add(f.getName());
                }
            }
        }
        out.println("Mapas em '" + settings.getMapsFolder() + "':");
        int i = 1;
        for (String n : names) {
            out.println("  " + i++ + ". " + n);
        }
        out.println("  " + i + ". Indicar outro ficheiro...");
        out.println("  0. Voltar");
        int choice = in.readInt("> ", 0, i);
        if (choice == 0) {
            return null;
        }
        if (choice == i) {
            String path = in.readNonEmpty("Caminho do ficheiro JSON: ");
            return Paths.get(path);
        }
        i = 1;
        for (String n : names) {
            if (i++ == choice) {
                return settings.getMapsFolder().resolve(n);
            }
        }
        return null;
    }

    /**
     * Carrega um mapa, mostrando os erros de validação se for inválido.
     *
     * @param file o ficheiro
     * @param out destino das mensagens
     * @return o mapa, ou null se for inválido
     */
    public static GameMap loadMap(Path file, PrintStream out) {
        try {
            GameMap map = MapLoader.loadFile(file);
            out.println("Mapa carregado: " + map);
            return map;
        } catch (MapValidationException ex) {
            out.println("ERRO ao carregar '" + file + "':");
            out.println(ex.getMessage());
            return null;
        }
    }
}

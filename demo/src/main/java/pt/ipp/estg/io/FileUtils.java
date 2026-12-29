package pt.ipp.estg.io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Utilitários de leitura e escrita de ficheiros de texto (UTF-8).
 */
public final class FileUtils {

    private FileUtils() {
    }

    /**
     * Lê um ficheiro de texto completo.
     *
     * @param path caminho do ficheiro
     * @return o conteúdo
     * @throws IOException se não for possível ler
     */
    public static String read(Path path) throws IOException {
        return new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
    }

    /**
     * Escreve um ficheiro de forma "atómica": escreve primeiro num ficheiro
     * temporário e depois renomeia-o. Assim, quem estiver a ler a pasta (o
     * visualizador) nunca vê um ficheiro escrito a meio.
     *
     * @param path ficheiro final
     * @param content conteúdo
     * @throws IOException se não for possível escrever
     */
    public static void writeAtomic(Path path, String content) throws IOException {
        Path parent = path.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Path tmp = path.resolveSibling(path.getFileName().toString() + ".tmp");
        Files.write(tmp, content.getBytes(StandardCharsets.UTF_8));
        try {
            Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}

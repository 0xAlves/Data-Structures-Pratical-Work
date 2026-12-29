import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Reprodutor de estados do jogo "Fuga do Vulcão".
 *
 * <p>
 * Simula um jogo em execução: lê uma sequência de ficheiros de estado
 * ({@code estado-NNNN.json}) de uma pasta de origem e copia-os, um a um e com
 * um intervalo entre eles, para a pasta monitorizada pelo visualizador.
 * </p>
 *
 * <p>
 * Cada ficheiro é primeiro escrito com um nome temporário e só depois
 * renomeado, para que o visualizador nunca leia um ficheiro a meio da escrita.
 * É exatamente isto que o jogo dos alunos deve fazer em cada turno.
 * </p>
 *
 * <p>
 * Utilização:
 * </p>
 * 
 * <pre>
 *   java reprodutor/src/ReprodutorEstados.java [origem] [destino] [intervaloMs] [--repetir]
 * </pre>
 * <p>
 * Por omissão: origem = exemplos/ilha-grande, destino = estados, intervalo =
 * 1500 ms.
 * </p>
 *
 * <p>
 * Nota: este programa é material de apoio dos docentes; pode usar as
 * coleções do Java. O código entregue pelos alunos continua sujeito às regras
 * do enunciado.
 * </p>
 */
public final class ReprodutorEstados {

    private static final Pattern TURNO = Pattern.compile("\"turno\"\\s*:\\s*(\\d+)");
    private static final Pattern DESCRICAO = Pattern
            .compile("\"ultimaAcao\"\\s*:\\s*\\{[^}]*?\"descricao\"\\s*:\\s*\"([^\"]*)\"");
    private static final Pattern RESULTADO = Pattern.compile("\"resultado\"\\s*:\\s*\"(VITORIA|DERROTA)\"");

    private ReprodutorEstados() {
    }

    /**
     * Reprodutor de estados do jogo "Fuga do Vulcão".
     *
     * <p>
     * Simula um jogo em execução: lê uma sequência de ficheiros de estado
     * ({@code estado-NNNN.json}) de uma pasta de origem e copia-os, um a um e com
     * um intervalo entre eles, para a pasta monitorizada pelo visualizador.
     * </p>
     *
     * <p>
     * Cada ficheiro é primeiro escrito com um nome temporário e só depois
     * renomeado, para que o visualizador nunca leia um ficheiro a meio da escrita.
     * É exatamente isto que o jogo dos alunos deve fazer em cada turno.
     * </p>
     *
     * <p>
     * Utilização:
     * </p>
     * 
     * <pre>
     *   java reprodutor/src/ReprodutorEstados.java [origem] [destino] [intervaloMs] [--repetir]
     * </pre>
     * <p>
     * Por omissão: origem = exemplos/ilha-grande, destino = estados, intervalo =
     * 1500 ms.
     * </p>
     * 
     * Exemplos:
     * Partida maior, um estado a cada 1,5 s (valores por omissão):
     * java reprodutor/src/ReprodutorEstados.java
     * 
     * A partida do exemplo do enunciado, um estado a cada 2s:
     * java reprodutor/src/ReprodutorEstados.java exemplos/figura1-vitoria estados 2000
     * 
     * A derrota no mesmo mapa:
     * java reprodutor/src/ReprodutorEstados.java exemplos/figura1-derrota estados 2000
     * 
     * Mais rápido (0,5 s por estado):
     * java reprodutor/src/ReprodutorEstados.java exemplos/ilha-grande estados 500
     * 
     * Em ciclo, recomeça sozinho no fim (Ctrl+C para parar):
     * java reprodutor/src/ReprodutorEstados.java exemplos/ilha-grande estados 1000 --repetir
     * 
     * Ajuda:
     * java reprodutor/src/ReprodutorEstados.java --ajuda
     */
    public static void main(String[] args) throws Exception {
        boolean repetir = false;
        List<String> pos = new ArrayList<>();
        for (String a : args) {
            if (a.equals("--repetir")) {
                repetir = true;
            } else if (a.equals("-h") || a.equals("--ajuda")) {
                ajuda();
                return;
            } else {
                pos.add(a);
            }
        }
        Path origem = Paths.get(pos.size() > 0 ? pos.get(0) : "exemplos/ilha-grande");
        Path destino = Paths.get(pos.size() > 1 ? pos.get(1) : "estados");
        long intervalo = pos.size() > 2 ? Long.parseLong(pos.get(2)) : 1500L;

        if (!Files.isDirectory(origem)) {
            System.err.println("Pasta de origem não encontrada: " + origem.toAbsolutePath());
            ajuda();
            System.exit(1);
        }
        List<Path> estados = listarEstados(origem);
        if (estados.isEmpty()) {
            System.err.println("A pasta de origem não tem ficheiros .json: " + origem.toAbsolutePath());
            System.exit(1);
        }
        Files.createDirectories(destino);

        System.out.println("Origem : " + origem.toAbsolutePath() + " (" + estados.size() + " estados)");
        System.out.println("Destino: " + destino.toAbsolutePath());
        System.out.println("Intervalo: " + intervalo + " ms" + (repetir ? " (a repetir)" : ""));
        System.out.println();

        do {
            int apagados = limpar(destino);
            if (apagados > 0) {
                System.out.println("Pasta monitorizada limpa (" + apagados + " ficheiro(s) anteriores).");
            }
            Thread.sleep(Math.max(intervalo, 800L));
            for (Path p : estados) {
                String conteudo = Files.readString(p);
                escreverAtomicamente(destino.resolve(p.getFileName().toString()), conteudo);
                System.out.println(resumo(p, conteudo));
                Thread.sleep(intervalo);
            }
            System.out.println("--- fim da partida ---");
            if (repetir) {
                Thread.sleep(intervalo * 3);
                System.out.println();
            }
        } while (repetir);
    }

    /**
     * Escreve um ficheiro de forma atómica: primeiro num ficheiro temporário
     * (que o visualizador ignora, por não terminar em .json) e depois renomeia-o.
     *
     * @param alvo     ficheiro final
     * @param conteudo texto JSON a escrever
     * @throws IOException se a escrita falhar
     */
    public static void escreverAtomicamente(Path alvo, String conteudo) throws IOException {
        Path tmp = alvo.resolveSibling(alvo.getFileName().toString() + ".tmp");
        Files.writeString(tmp, conteudo);
        try {
            Files.move(tmp, alvo, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException e) {
            Files.move(tmp, alvo, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static List<Path> listarEstados(Path pasta) throws IOException {
        List<Path> lista = new ArrayList<>();
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(pasta, "*.json")) {
            for (Path p : ds) {
                lista.add(p);
            }
        }
        Collections.sort(lista);
        return lista;
    }

    private static int limpar(Path pasta) throws IOException {
        int n = 0;
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(pasta, "*.{json,tmp}")) {
            for (Path p : ds) {
                Files.deleteIfExists(p);
                n++;
            }
        }
        return n;
    }

    private static String resumo(Path p, String json) {
        StringBuilder sb = new StringBuilder();
        Matcher m = TURNO.matcher(json);
        sb.append(String.format("[turno %3s] ", m.find() ? m.group(1) : "?"));
        sb.append(p.getFileName());
        m = DESCRICAO.matcher(json);
        sb.append(m.find() ? "  |  " + m.group(1) : "  |  inicio da partida");
        m = RESULTADO.matcher(json);
        if (m.find()) {
            sb.append("  |  ").append(m.group(1));
        }
        return sb.toString();
    }

    private static void ajuda() {
        System.out.println(
                "Utilização: java reprodutor/src/ReprodutorEstados.java [origem] [destino] [intervaloMs] [--repetir]");
        System.out.println("  origem      pasta com estado-NNNN.json (por omissão: exemplos/ilha-grande)");
        System.out.println("  destino     pasta monitorizada pelo visualizador (por omissão: estados)");
        System.out.println("  intervaloMs tempo entre estados, em milissegundos (por omissão: 1500)");
        System.out.println("  --repetir   recomeça a partida no fim, indefinidamente");
    }
}

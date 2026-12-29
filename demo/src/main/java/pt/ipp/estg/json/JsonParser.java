package pt.ipp.estg.json;

/**
 * Leitor de JSON por descida recursiva (cada regra da gramática JSON é um
 * método: valor, objeto, lista, texto, número, literal).
 *
 * <p>
 * Rejeita JSON mal formado com uma {@link JsonParseException} que indica a
 * linha e a coluna do problema, e também chaves repetidas dentro do mesmo
 * objeto.</p>
 */
public final class JsonParser {

    private final String text;
    private int pos;
    private int line;
    private int column;

    private JsonParser(String text) {
        this.text = text;
        this.pos = 0;
        this.line = 1;
        this.column = 1;
    }

    /**
     * Lê um texto JSON completo.
     *
     * @param text o texto
     * @return o valor lido
     * @throws JsonParseException se o texto não for JSON válido
     */
    public static JsonValue parse(String text) throws JsonParseException {
        if (text == null) {
            throw new JsonParseException("texto vazio", 1, 1);
        }
        JsonParser parser = new JsonParser(text);
        // ignora um eventual BOM (ficheiros UTF-8 criados no Windows)
        if (parser.pos < text.length() && text.charAt(parser.pos) == '\uFEFF') {
            parser.pos++;
        }
        parser.skipWhitespace();
        JsonValue value = parser.parseValue();
        parser.skipWhitespace();
        if (parser.pos < text.length()) {
            throw parser.error("conteúdo inesperado depois do fim do JSON");
        }
        return value;
    }

    private JsonParseException error(String message) {
        return new JsonParseException(message, line, column);
    }

    private boolean atEnd() {
        return pos >= text.length();
    }

    private char peek() {
        return text.charAt(pos);
    }

    private char next() {
        char c = text.charAt(pos++);
        if (c == '\n') {
            line++;
            column = 1;
        } else {
            column++;
        }
        return c;
    }

    private void skipWhitespace() {
        while (!atEnd()) {
            char c = peek();
            if (c == ' ' || c == '\t' || c == '\n' || c == '\r') {
                next();
            } else {
                break;
            }
        }
    }

    private void expect(char expected) throws JsonParseException {
        if (atEnd()) {
            throw error("esperava '" + expected + "' mas o texto terminou");
        }
        if (peek() != expected) {
            throw error("esperava '" + expected + "' mas encontrou '" + peek() + "'");
        }
        next();
    }

    private JsonValue parseValue() throws JsonParseException {
        if (atEnd()) {
            throw error("esperava um valor mas o texto terminou");
        }
        char c = peek();
        switch (c) {
            case '{':
                return parseObject();
            case '[':
                return parseArray();
            case '"':
                return new JsonString(parseString());
            case 't':
                parseLiteral("true");
                return JsonBoolean.TRUE;
            case 'f':
                parseLiteral("false");
                return JsonBoolean.FALSE;
            case 'n':
                parseLiteral("null");
                return JsonNull.INSTANCE;
            default:
                if (c == '-' || (c >= '0' && c <= '9')) {
                    return parseNumber();
                }
                throw error("caráter inesperado '" + c + "'");
        }
    }

    private JsonObject parseObject() throws JsonParseException {
        expect('{');
        JsonObject object = new JsonObject();
        skipWhitespace();
        if (!atEnd() && peek() == '}') {
            next();
            return object;
        }
        while (true) {
            skipWhitespace();
            if (atEnd() || peek() != '"') {
                throw error("esperava o nome de um campo entre aspas");
            }
            int keyLine = line;
            int keyColumn = column;
            String key = parseString();
            if (object.has(key)) {
                throw new JsonParseException("campo repetido \"" + key + "\"", keyLine, keyColumn);
            }
            skipWhitespace();
            expect(':');
            skipWhitespace();
            object.put(key, parseValue());
            skipWhitespace();
            if (atEnd()) {
                throw error("objeto não terminado (falta '}')");
            }
            char c = next();
            if (c == '}') {
                return object;
            }
            if (c != ',') {
                throw error("esperava ',' ou '}' num objeto");
            }
        }
    }

    private JsonArray parseArray() throws JsonParseException {
        expect('[');
        JsonArray array = new JsonArray();
        skipWhitespace();
        if (!atEnd() && peek() == ']') {
            next();
            return array;
        }
        while (true) {
            skipWhitespace();
            array.add(parseValue());
            skipWhitespace();
            if (atEnd()) {
                throw error("lista não terminada (falta ']')");
            }
            char c = next();
            if (c == ']') {
                return array;
            }
            if (c != ',') {
                throw error("esperava ',' ou ']' numa lista");
            }
        }
    }

    private String parseString() throws JsonParseException {
        expect('"');
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (atEnd()) {
                throw error("texto não terminado (falta '\"')");
            }
            char c = next();
            if (c == '"') {
                return sb.toString();
            }
            if (c == '\\') {
                if (atEnd()) {
                    throw error("sequência de escape incompleta");
                }
                char e = next();
                switch (e) {
                    case '"':
                        sb.append('"');
                        break;
                    case '\\':
                        sb.append('\\');
                        break;
                    case '/':
                        sb.append('/');
                        break;
                    case 'b':
                        sb.append('\b');
                        break;
                    case 'f':
                        sb.append('\f');
                        break;
                    case 'n':
                        sb.append('\n');
                        break;
                    case 'r':
                        sb.append('\r');
                        break;
                    case 't':
                        sb.append('\t');
                        break;
                    case 'u':
                        sb.append(parseUnicodeEscape());
                        break;
                    default:
                        throw error("sequência de escape inválida '\\" + e + "'");
                }
            } else if (c < 0x20) {
                throw error("caráter de controlo não permitido dentro de texto");
            } else {
                sb.append(c);
            }
        }
    }

    private char parseUnicodeEscape() throws JsonParseException {
        if (pos + 4 > text.length()) {
            throw error("escape \\u incompleto");
        }
        int value = 0;
        for (int i = 0; i < 4; i++) {
            char h = next();
            int digit = Character.digit(h, 16);
            if (digit < 0) {
                throw error("escape \\u com dígito hexadecimal inválido '" + h + "'");
            }
            value = value * 16 + digit;
        }
        return (char) value;
    }

    private JsonNumber parseNumber() throws JsonParseException {
        int start = pos;
        boolean integral = true;
        if (peek() == '-') {
            next();
        }
        if (atEnd() || !Character.isDigit(peek())) {
            throw error("número inválido");
        }
        if (peek() == '0') {
            next();
        } else {
            readDigits();
        }
        if (!atEnd() && peek() == '.') {
            integral = false;
            next();
            if (atEnd() || !Character.isDigit(peek())) {
                throw error("número inválido: esperava dígitos depois do '.'");
            }
            readDigits();
        }
        if (!atEnd() && (peek() == 'e' || peek() == 'E')) {
            integral = false;
            next();
            if (!atEnd() && (peek() == '+' || peek() == '-')) {
                next();
            }
            if (atEnd() || !Character.isDigit(peek())) {
                throw error("número inválido: expoente sem dígitos");
            }
            readDigits();
        }
        String number = text.substring(start, pos);
        try {
            return new JsonNumber(Double.parseDouble(number), integral);
        } catch (NumberFormatException ex) {
            throw error("número inválido '" + number + "'");
        }
    }

    private void readDigits() {
        while (!atEnd() && Character.isDigit(peek())) {
            next();
        }
    }

    private void parseLiteral(String literal) throws JsonParseException {
        for (int i = 0; i < literal.length(); i++) {
            if (atEnd() || peek() != literal.charAt(i)) {
                throw error("valor inválido (esperava '" + literal + "')");
            }
            next();
        }
    }
}

package pt.ipp.estg.json;

/**
 * Número JSON. Distingue números inteiros (escritos sem casas decimais) de
 * números com parte decimal ou expoente.
 */
public class JsonNumber extends JsonValue {

    private final double value;
    private final boolean integral;

    /**
     * Cria um número inteiro.
     *
     * @param value o valor
     */
    public JsonNumber(long value) {
        this.value = value;
        this.integral = true;
    }

    /**
     * Cria um número decimal.
     *
     * @param value o valor (finito)
     */
    public JsonNumber(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("JSON numbers must be finite");
        }
        this.value = value;
        this.integral = value == Math.rint(value) && Math.abs(value) < 1e15;
    }

    /**
     * Cria um número a partir do texto lido de um ficheiro.
     *
     * @param value o valor
     * @param integral se o texto não tinha parte decimal nem expoente
     */
    JsonNumber(double value, boolean integral) {
        this.value = value;
        this.integral = integral;
    }

    /**
     * Devolve o valor.
     *
     * @return o valor como double
     */
    public double getValue() {
        return value;
    }

    /**
     * Indica se o número é inteiro (sem parte decimal).
     *
     * @return true se for inteiro
     */
    public boolean isIntegral() {
        return integral || value == Math.rint(value);
    }

    @Override
    public Type getType() {
        return Type.NUMBER;
    }

    @Override
    protected void write(StringBuilder sb, int indent) {
        if (isIntegral() && Math.abs(value) < 1e15) {
            sb.append((long) value);
        } else {
            sb.append(value);
        }
    }
}

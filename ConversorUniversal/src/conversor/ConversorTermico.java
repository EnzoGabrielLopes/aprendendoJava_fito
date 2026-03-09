package conversor;

public class ConversorTermico extends ConversorGenerico {
    
    private int tipoConversao;     
    private String descricao;
    private String formula;
    private boolean valido;

    public ConversorTermico() {
        super();
        setCategoria("TÉRMICO");   //filha mamãe
    }

    public ConversorTermico(int id, double valorEntrada, String unidadeOrigem, String unidadeDestino,
                            String usuario, int tipoConversao) {
        super(id, "TÉRMICO", valorEntrada, unidadeOrigem, unidadeDestino, usuario); //filha mamãe de novo
        this.tipoConversao = tipoConversao;
        calcularConversao();
    }

    @Override
    public void calcularConversao() {
        double entrada = getValorEntrada();
        double saida;

        switch (tipoConversao) {
            case 1: // Celsius pra Fahrenheit
                saida = (entrada * 9.0 / 5.0) + 32.0;
                descricao = "Celsius para Fahrenheit";
                formula = "F = (C * 9/5) + 32";
                valido = true;
                break;

            case 2: // Celsius pra Kelvin
                saida = entrada + 273.15;
                descricao = "Celsius para Kelvin";
                formula = "K = C + 273.15";
                valido = true;
                break;

            case 3: // Fahrenheit -> Celsius
                saida = (entrada - 32.0) * 5.0 / 9.0;
                descricao = "Fahrenheit para Celsius";
                formula = "C = (F - 32) * 5/9";
                valido = true;
                break;

            case 4: // Kelvin pra Fahrenheit
                saida = (entrada - 273.15) * 9.0 / 5.0 + 32.0;
                descricao = "Kelvin para Fahrenheit";
                formula = "F = (K - 273.15) * 9/5 + 32";
                valido = true;
                break;

            default:   //nao 
                saida = 0.0;
                descricao = "Conversão inválida";
                formula = "N/A";
                valido = false;
        }

        setValorSaida(saida);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | %s | Fórmula: %s | OK: %s",
                descricao, formula, valido);   
    }

    // Getters e Setters
    public int getTipoConversao() { return tipoConversao; }
    public void setTipoConversao(int tipoConversao) { this.tipoConversao = tipoConversao; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getFormula() { return formula; }
    public void setFormula(String formula) { this.formula = formula; }

    public boolean isValido() { return valido; }
    public void setValido(boolean valido) { this.valido = valido; }
}
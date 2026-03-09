package conversor;

public class ConversorEnergetico extends ConversorGenerico {
    
    private int tipoConversao;           
    private double cargaCoulombs;        // usada em J<->V
    private String descricao;
    private String formula;
    private boolean valido;

    public static final double J_POR_CALORIA = 4.184;

    public ConversorEnergetico() {
        super();
        setCategoria("ENERGÉTICO");
        this.cargaCoulombs = 1.0; //padrão
    }

    public ConversorEnergetico(int id, double valorEntrada, String unidadeOrigem, String unidadeDestino,  
                               String usuario, int tipoConversao, double cargaCoulombs) {
        super(id, "ENERGÉTICO", valorEntrada, unidadeOrigem, unidadeDestino, usuario);  //filha mamãe
        this.tipoConversao = tipoConversao;
        this.cargaCoulombs = cargaCoulombs;
        calcularConversao();
    }

    @Override
    public void calcularConversao() {
        double entrada = getValorEntrada();
        double saida;

        switch (tipoConversao) {
            case 1: // Joules pra Calorias
                saida = entrada / J_POR_CALORIA;
                descricao = "Joules para Calorias";
                formula = "cal = J / 4.184";
                valido = true;
                break;

            case 2: // Calorias pra Joules
                saida = entrada * J_POR_CALORIA;
                descricao = "Calorias para Joules";
                formula = "J = cal * 4.184";
                valido = true;
                break;

            case 3: // Joules pra Volts (V = J / C)
                // evita divisão por 0
                double c = (cargaCoulombs <= 0) ? 1.0 : cargaCoulombs; // ternario obrigatorio aqui
                saida = entrada / c;
                descricao = "Joules para Volts";
                formula = "V = J / C";
                valido = true;
                break;

            case 4: // Volts -> Calorias (J = V * C ; cal = J/4.184)
                double c2 = (cargaCoulombs <= 0) ? 1.0 : cargaCoulombs;
                double joules = entrada * c2;
                saida = joules / J_POR_CALORIA;
                descricao = "Volts para Calorias";
                formula = "J = V*C ; cal = J/4.184";
                valido = true;
                break;

            default:
                saida = 0.0;
                descricao = "Conversão inválida";  //nao
                formula = "N/A";
                valido = false;
        }

        setValorSaida(saida);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | %s | Carga(C): %.4f | Fórmula: %s | OK: %s",
                descricao, cargaCoulombs, formula, valido);
    }

    // Getters e Setters
    public int getTipoConversao() { return tipoConversao; }
    public void setTipoConversao(int tipoConversao) { this.tipoConversao = tipoConversao; }

    public double getCargaCoulombs() { return cargaCoulombs; }
    public void setCargaCoulombs(double cargaCoulombs) { this.cargaCoulombs = cargaCoulombs; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getFormula() { return formula; }
    public void setFormula(String formula) { this.formula = formula; }

    public boolean isValido() { return valido; }
    public void setValido(boolean valido) { this.valido = valido; }
}
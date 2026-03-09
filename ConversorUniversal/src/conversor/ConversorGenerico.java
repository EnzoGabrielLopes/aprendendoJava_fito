package conversor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class ConversorGenerico {
    private int id;
    private String categoria; // "TÉRMICO" ou "ENERGÉTICO"
    private double valorEntrada;
    private double valorSaida;
    private String unidadeOrigem;
    private String unidadeDestino;
    private LocalDateTime dataHora;
    private String usuario;

    public ConversorGenerico() {
        this.dataHora = LocalDateTime.now();
    }

    public ConversorGenerico(int id, String categoria, double valorEntrada, String unidadeOrigem,
                             String unidadeDestino, String usuario) {
        this.id = id;
        this.categoria = categoria;
        this.valorEntrada = valorEntrada;
        this.unidadeOrigem = unidadeOrigem;
        this.unidadeDestino = unidadeDestino;
        this.usuario = usuario;
        this.dataHora = LocalDateTime.now();
    }

    public abstract void calcularConversao();

    public void atualizarDataHora() {
        this.dataHora = LocalDateTime.now();
    }

    public String dataHoraFormatada() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dataHora.format(fmt);
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | %s | %s -> %s | Entrada: %.4f | Saída: %.4f | Usuário: %s | Em: %s",
                id, categoria, unidadeOrigem, unidadeDestino, valorEntrada, valorSaida,
                (usuario == null || usuario.isBlank()) ? "N/A" : usuario, // ternário
                dataHoraFormatada()
        );
    }

    // Getters e Setters (Encapsulamento)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getValorEntrada() { return valorEntrada; }
    public void setValorEntrada(double valorEntrada) { this.valorEntrada = valorEntrada; }

    public double getValorSaida() { return valorSaida; }
    public void setValorSaida(double valorSaida) { this.valorSaida = valorSaida; }

    public String getUnidadeOrigem() { return unidadeOrigem; }
    public void setUnidadeOrigem(String unidadeOrigem) { this.unidadeOrigem = unidadeOrigem; }

    public String getUnidadeDestino() { return unidadeDestino; }
    public void setUnidadeDestino(String unidadeDestino) { this.unidadeDestino = unidadeDestino; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

}
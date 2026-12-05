package modelo;

import java.time.LocalDateTime;

public class Movimentacao {

    private String tipo;
    private double quantidade;
    private LocalDateTime data;

    public Movimentacao(String tipo, double quantidade) {
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
    }

    public String getTipo() {
        return this.tipo;
    }

    public double getQuantidade() {
        return this.quantidade;
    }

    public LocalDateTime getData() {
        return this.data;
    }

    @Override
    public String toString() {
        return "Tipo: " + this.tipo +
                "\nQuantidade: " + this.quantidade +
                "\nData: " + this.data;
    }
}

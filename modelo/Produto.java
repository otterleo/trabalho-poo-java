package modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Produto {
    private String descricao;
    private double quantidade;
    private double preco;
    private List<Movimentacao> movimentacoes = new ArrayList<>();

    protected Produto(String descricao, double quantidade, double preco) {
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.preco = preco;

    }

    // Getters

    public double getQuantidade() {
        return this.quantidade;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public double getPreco() {
        return this.preco;
    }

    // Setters

    public void setDescricao(String y) {
        this.descricao = y;
    }

    public void setPreco(double val) {
        this.preco = val;
    }

    public void addItem(double val) {
        if (val <= 0) {
            System.out.println("O valor tem que ser maior que zero.");
            return;
        }

        this.quantidade += val;
        registrarMovimentacao("Entrada", val);
    }

    public void addItem(int embalagens, double quantidadePorEmbalagem) {
        if (embalagens <= 0 || quantidadePorEmbalagem <= 0) {
            System.out.println("Os valores devem ser maiores que zero.");
            return;
        }

        addItem(embalagens * quantidadePorEmbalagem);
    }

    public void removeItem(double val) {
        if (val <= 0) {
            System.out.println("O valor tem que ser maior que zero.");
            return;
        }

        if (this.quantidade < val) {
            System.out.println("Estoque insuficiente.");
            return;
        }

        this.quantidade -= val;
        registrarMovimentacao("Saída", val);
    }

    // Registrar Movimentações:
    private void registrarMovimentacao(String tipo, double quantidade) {

        Movimentacao mov = new Movimentacao(tipo, quantidade);

        movimentacoes.add(mov);
    }

    public void listarMovimentacoes() {
        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }
        for (Movimentacao mov : movimentacoes) {
            System.out.println(mov);
        }
    }

    public abstract String getUnidade();

    @Override
    public String toString() {
        return getDescricao() + " | " + getQuantidade() + " " + getUnidade() + " | R$ " + getPreco();
    }

}

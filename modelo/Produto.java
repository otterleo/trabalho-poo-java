package modelo;

public abstract class Produto {
    private String descricao;
    private double quantidade;
    private double preco;

    protected Produto(
            String descricao,
            double quantidade,
            double preco) {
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
        this.quantidade = val;

    }

    public abstract String getUnidade();

}

package modelo;

public class Area extends ProdutoMedido {

    public Area(String descricao, double quantidade, double preco) {
        super(descricao, quantidade, preco);
    }

    public Area(String descricao, double largura, double comprimento, double precoPorM2) {
        this(descricao, largura * comprimento, precoPorM2);
    }

    @Override
    public String getUnidade() {
        return "m2";
    }

    @Override
    public String toString() {
        return getDescricao() + " | " + getQuantidade() + " " + getUnidade() + " | R$ " + getPreco();
    }
}
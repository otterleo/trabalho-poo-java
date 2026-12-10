package modelo;

public class Volume extends ProdutoMedido {

    public Volume(String descricao, double quantidade, double preco) {
        super(descricao, quantidade, preco);
    }

    public Volume(String descricao, int latas, double litrosPorLata, double precoPorLitro) {
        this(descricao, latas * litrosPorLata, precoPorLitro);
    }

    @Override
    public String getUnidade() {
        return "L";
    }

    @Override
    public String toString() {
        return getDescricao() + " | " + getQuantidade() + " " + getUnidade() + " | R$ " + getPreco();
    }
}
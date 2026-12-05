public class Volume extends Produto {

    public Volume(String descricao, double quantidade, double preco, String und) {
        super(descricao, quantidade, preco, und);
    }

    public Volume(String descricao, int latas, double litrosPorLata, double precoPorLitro) {
        this(descricao, latas * litrosPorLata, precoPorLitro, "L");
    }

    @Override
    public String setUnd() {
        return "L";
    }

    @Override
    public String toString() {
        return getDescricao() + " | " + getQuantidade() + " " + getUnd() + " | R$ " + getPreco();
    }
}
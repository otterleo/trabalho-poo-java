public class Area extends Produto {

    public Area(String descricao, double quantidade, double preco, String und) {
        super(descricao, quantidade, preco, und);
    }

    public Area(String descricao, double largura, double comprimento, double precoPorM2) {
        this(descricao, largura * comprimento, precoPorM2, "m2");
    }

    @Override
    public String setUnd() {
        return "m2";
    }

    @Override
    public String toString() {
        return getDescricao() + " | " + getQuantidade() + " " + getUnd() + " | R$ " + getPreco();
    }
}
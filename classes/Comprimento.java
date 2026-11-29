public class Comprimento extends Produto {

    public Comprimento(String descricao, double quantidade, double preco, String und) {
        super(descricao, quantidade, preco, und);
    }

    public Comprimento(String descricao, double quantidade, double preco) {
        super(descricao, quantidade, preco, "m");
    }

    @Override
    public String setUnd() {
        return "m";
    }

}

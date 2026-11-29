public class Massa extends Produto {
    public Massa(String descricao, double quantidade, double preco, String und) {
        super(descricao, quantidade, preco, und);

    }

    @Override
    public String getUnidade() {
        return "kg";
    }

}
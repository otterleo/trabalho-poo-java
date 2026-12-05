public class Unidade extends Produto {

    public Unidade(String descricao, double quantidade, double preco, String und) {
        super(descricao, quantidade, preco, und);
    }

    @Override
    public String setUnd() {
        return "und";
    }

}

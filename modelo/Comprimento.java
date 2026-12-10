package modelo;

public class Comprimento extends ProdutoMedido {

    public Comprimento(String descricao, double quantidade, double preco) {
        super(descricao, quantidade, preco);
    }

    @Override
    public String getUnidade() {
        return "m";
    }

}

package modelo;

public class Comprimento extends Produto {

    public Comprimento(String descricao, double quantidade, double preco) {
        super(descricao, quantidade, preco);
    }

    @Override
    public String getUnidade() {
        return "m";
    }

}

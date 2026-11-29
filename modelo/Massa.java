package modelo;

public class Massa extends Produto {
    public Massa(String descricao, double quantidade, double preco) {
        super(descricao, quantidade, preco);

    }

    @Override
    public String getUnidade() {
        return "kg";
    }

}
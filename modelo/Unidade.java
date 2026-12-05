package modelo;

public class Unidade extends Produto {

    public Unidade(String descricao, double quantidade, double preco) {
        super(descricao, quantidade, preco);
    }

    @Override
    public String getUnidade() {
        return "und";
    }

}

package modelo;

public abstract class ProdutoMedido extends Produto {

    protected ProdutoMedido(String descricao, double quantidade, double preco) {
        super(descricao, quantidade, preco);
    }
}
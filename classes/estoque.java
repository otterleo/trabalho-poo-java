import java.util.ArrayList;
import java.util.List;

public class Estoque {

    Produto novoProduto = new Produto();

    public Estoque() {
    };

    private List<Produto> listaEstoque = new ArrayList<>();

    public boolean validarDesc(String desc) {
        for (Produto p : listaEstoque) {
            if (desc.equals(p.getDescricao())) {
                System.out.println("Produto existente");
                return false;

            }

        }
        return true;
    }

    public boolean validarQuantidade(int qtd) {
        for (Produto p : listaEstoque) {
            if (qtd > p.getQuantidade()) {
                System.out.println("Quantidade acima da existente.");
                return false;
            }

        }
        return true;

    }

    public void insDesc(String desc) {
        novoProduto.setDescricao(desc);
    }

    public void insQtd(int qtd) {
        novoProduto.addItem(qtd);
    }

    public void insPreco(double preco) {
        novoProduto.setPreco(preco);
    }

    public void cadastItem() {
        listaEstoque.add(novoProduto);
    }

    public void listarProdutos() {
        if (listaEstoque.isEmpty()) {
            System.out.println("O estoque está vazio.");
            return;
        }

        System.out.println("\n--- LISTA DE PRODUTOS ---");
        for (Produto p : listaEstoque) {
            System.out.println(
                    "Descrição: " + p.getDescricao() +
                            " | Qtd: " + p.getQuantidade() +
                            " | Preco: " + p.getPreco());
        }
    }

}

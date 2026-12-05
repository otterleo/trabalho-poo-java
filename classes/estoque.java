import java.util.ArrayList;
import java.util.List;

public class estoque {

    public estoque() {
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

    public void cadastrar(Produto prod) {
        listaEstoque.add(prod);
    }

    public Produto buscarProduto(String desc) {
        for (Produto p : listaEstoque) {
            if (desc.equals(p.getDescricao())) {
                return p;
            }
        }
        return null;
    }

    public void adicionarMercadoria(String desc, double qtd) {
        Produto p = buscarProduto(desc);
        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        p.addItem(qtd);
    }

    public void retirarMercadoria(String desc, double qtd) {
        Produto p = buscarProduto(desc);
        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        p.removeItem(qtd);
    }

    public void consultarMovimentacoes(String desc) {
        Produto p = buscarProduto(desc);

        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        p.listarMovimentacoes();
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
                            " | Preco: " + p.getPreco() +
                            " | Unidade: " + p.getUnd());
        }
    }

}

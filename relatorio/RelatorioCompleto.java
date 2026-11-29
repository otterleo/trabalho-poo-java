package relatorio;

import java.util.List;
import modelo.Produto;

public class RelatorioCompleto implements Relatorio {

    @Override
    public void gerar(List<Produto> produtos) {
        System.out.println("--- Todos os produtos ---");
        for (Produto p : produtos) {
            System.out.println(
                    "Descrição: " + p.getDescricao() +
                            " | Qtd: " + p.getQuantidade() + " " + p.getUnidade() +
                            " | Preco: " + p.getPreco());
        }
    }
}

package servico;

import java.util.ArrayList;
import java.util.List;

import relatorio.*;

import modelo.*;

public class Estoque {

    private List<Produto> listaEstoque = new ArrayList<>();

    public void gerarRelatorio(Relatorio relatorio) {
        relatorio.gerar(listaEstoque);
    }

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
                            " | Unidade: " + p.getUnidade());
        }
    }

}

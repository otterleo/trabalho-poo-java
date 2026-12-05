package servico;

import java.util.ArrayList;
import java.util.List;
import modelo.*;
import relatorio.*;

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

    public Produto buscarPorDescricao(String desc) {
        for (Produto p : listaEstoque) {
            if (p.getDescricao().equalsIgnoreCase(desc)) {
                return p;
            }
        }
        return null;
    }

    public boolean excluir(String desc) {
        Produto encontrado = buscarPorDescricao(desc);
        if (encontrado != null) {
            listaEstoque.remove(encontrado);
            return true;
        }
        return false;
    }

    public List<Produto> getLista() {
        return listaEstoque;
    }

}

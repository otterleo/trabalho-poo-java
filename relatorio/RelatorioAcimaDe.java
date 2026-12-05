package relatorio;

import java.util.List;
import modelo.Produto;

public class RelatorioAcimaDe implements Relatorio {

    private double valorMinimo;

    public RelatorioAcimaDe(double valorMinimo) {
        this.valorMinimo = valorMinimo;
    }

    @Override
    public void gerar(List<Produto> produtos) {
        System.out.println("--- Produtos acima de R$ " + valorMinimo + " ---");
        boolean encontrou = false;
        
        for (Produto p : produtos) {
            if (p.getPreco() > valorMinimo) {
                System.out.println(p);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum produto encontrado acima desse valor.");
        }
    }
}
package relatorio;

public interface Relatorio {
    void gerar(List<Produto> produtos);
}

public class RelatorioCompleto implements Relatorio {
    @Override
    public void gerar(List<Produto> produtos) {
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}
import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private Produto produto;

    private List<Produto> listaEstoque = new ArrayList<>();

    public void validarDesc(String desc) {
        for (Produto p : listaEstoque) {
            if (p.getDescricao() == "a") {

            }
        }

    }

}

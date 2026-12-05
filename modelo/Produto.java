import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public abstract class Produto {
    private String descricao;
    private double quantidade;
    private double preco;
    private String und;
    private List<Movimentacao> movimentacoes = new ArrayList<>();

    Scanner scanner = new Scanner(System.in);

    protected Produto(String descricao, double quantidade, double preco, String und) {
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.preco = preco;
        this.und = und;

    }

    // Getters

    public double getQuantidade() {
        return this.quantidade;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public double getPreco() {
        return this.preco;
    }

    public String getUnd() {
        return this.und;
    }

    // Setters

    public void setDescricao(String y) {
        this.descricao = y;
    }

    public void setPreco(double val) {
        this.preco = val;
        while (this.preco <= 0) {
            System.out.print("O valor tem que ser maior que zero: ");
            this.preco = Float.parseFloat(scanner.nextLine());
        }
    }

    public void addItem(double val) {
        if (val <= 0) {
            System.out.println("O valor tem que ser maior que zero.");
            return;
        }

        this.quantidade += val;
        registrarMovimentacao("Entrada", val);
    }

    public void removeItem(double val) {
        if (val <= 0) {
            System.out.println("O valor tem que ser maior que zero.");
            return;
        }

        if (this.quantidade < val) {
            System.out.println("Estoque insuficiente.");
            return;
        }

        this.quantidade -= val;
        registrarMovimentacao("Saída", val);
    }

    // Registrar Movimentações:
    private void registrarMovimentacao(String tipo, double quantidade) {

        Movimentacao mov = new Movimentacao(tipo, quantidade);

        movimentacoes.add(mov);
    }

    public void listarMovimentacoes() {
        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }
        for (Movimentacao mov : movimentacoes) {
            System.out.println(mov);
        }
    }

    public abstract String setUnd();

}

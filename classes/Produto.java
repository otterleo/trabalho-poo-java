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
        this.quantidade = val;
        while (this.quantidade <= 0) {
            System.out.print("O valor tem que ser maior que zero: ");
            this.quantidade = Integer.parseInt(scanner.nextLine());
        }

    }

    public abstract String setUnd();

}

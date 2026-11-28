import java.util.Scanner;

public class Produto {
    private String descricao;
    private int quantidade;
    private double preco;
    private double precoCerto;
    private int qtdCerto;
    Scanner scanner = new Scanner(System.in);

    public Produto() {
    }

    // Getters

    public int getQuantidade() {
        return this.quantidade;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public double getPreco() {
        return this.preco;
    }

    // Setters

    public void setDescricao(String y) {
        this.descricao = y;
    }

    public void setPreco(double val) {
        this.precoCerto = val;
        while (precoCerto <= 0) {
            System.out.print("O valor tem que ser maior que zero: ");
            this.precoCerto = Float.parseFloat(scanner.nextLine());
        }
        this.preco = this.precoCerto;

    }

    public void addItem(int val) {
        this.qtdCerto = val;
        while (qtdCerto <= 0) {
            System.out.print("O valor tem que ser maior que zero: ");
            this.qtdCerto = Integer.parseInt(scanner.nextLine());
        }
        this.quantidade = this.qtdCerto;

    }

}

public class Produto {
    private String descricao;
    private int quantidade;
    private double preco;

    public Produto(String descricao, int quantidade, double preco) {
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.preco = preco;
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

    public void addItem(int x) {
        if (x >= 1) {
            this.quantidade = x;
        } else {
            System.out.println("A quantidade não pode ser negativa");
        }
    }

    public void setDescricao(String y) {
        if (y.equals("")) {
            this.descricao = y;
        } else {
            System.out.println("A descrição deve conter o nome");
        }
    }

    public void setPreco(double val) {
        if (val >= 0) {
            this.preco = val;
        } else {
            System.out.println("Valor negativo ou com caracteres invalidos");
        }
    }

}

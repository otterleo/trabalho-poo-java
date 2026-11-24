public class Produto {
    private String descricao = "";
    private int quantidade;

    public produto(String descricao, Int quantidade) {
        this.descricao = descricao;
        this.quantidade = quantidade;
    }

    // Getters

    public int getQuantidade() {
        return this.quantidade;
    }

    public string getDescricao() {
        return this.descricao;
    }

    // Setters

    public void setQuantidade(int x) {
        if (x >= 1) {
            this.quantidade = x;
        } else {
            System.out.println("A quantidade não pode ser negativa");
        }
    }

    public void setDescricao(String y) {
        if (y) {
            this.descricao = y;
        } else {
            System.out.println("A descrição deve conter o nome");
        }
    }
}

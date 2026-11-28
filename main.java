import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // System.out.println("Rodando");

        Scanner scanner = new Scanner(System.in);

        String txtOp = "====Menu====" +
                "\n(1) Cadastrar novo item" +
                "\n(2) Alterar quantidade do item" +
                "\n(3) Deletar cadastro do item" +
                "\n(4) Listar todos itens em estoque" +
                "\n(5) Listar itens com quantidade acima de: " +
                "\n(6) Listar itens com quantidade abaixo de: " +
                "\n(0) Fechar" +
                "\nEscolha uma das operacoes acima: ";

        System.out.print(txtOp);
        String opcao = scanner.nextLine();

        String showMsg = "";

        while (!opcao.equals("0")) {

            System.out.print(txtOp);
            opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    System.out.print("Insira a descricao: ");
                    String desc = scanner.nextLine();

                    System.out.print("Insira a quantidade: ");
                    int qtd = Integer.parseInt(scanner.nextLine());

                    System.out.print("Insira o preco: ");
                    double preco = Float.parseFloat(scanner.nextLine());

                    Produto item = new Produto(desc, qtd, preco);

                    break;
                case "2":
                    showMsg = "";
                    break;
                case "3":
                    showMsg = "";
                    break;
                case "7":
                    showMsg = "";
                    break;
                case "0":
                    System.out.println("Finalizado!");
                default:
                    showMsg = "";
                    break;
            }
            System.out.println("\n-----" + showMsg + "\n-----");

        }
        scanner.close();
    }
}

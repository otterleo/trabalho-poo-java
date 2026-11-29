import java.util.Scanner;

public class MenuConsole {

    MenuConsole() {

    };

    Scanner scanner = new Scanner(System.in);
    Estoque estoque = new Estoque();
    Produto inserirProduto;

    public void selecionaMedida() {

        String txtOp = "====Unidade de medida====" +
                "\n(1) Area (m2)" +
                "\n(2) Comprimento (m)" +
                "\n(3) Massa (kg)" +
                "\n(4) Unidade" +
                "\n(5) Volume (L)";

        String unMed = "";

        while (!unMed.equals("0")) {

            System.out.print(txtOp);
            unMed = scanner.nextLine();

            switch (unMed) {
                case "1":

                    break;
                case "2":

                    break;
                case "3":
                    inserirProduto = new Massa(desc, qtd, preco);
                    break;
                case "4":

                    break;
                case "5":
                    break;
                default:
                    break;
            }

        }
        scanner.close();

    }

    public void runInterface() {

        String txtOp = "====Menu====" +
                "\n(1) Cadastrar novo item" +
                "\n(2) Alterar quantidade do item" +
                "\n(3) Deletar cadastro do item" +
                "\n(4) Listar todos itens em estoque" +
                "\n(5) Listar itens com quantidade acima de: " +
                "\n(6) Listar itens com quantidade abaixo de: " +
                "\n(0) Fechar" +
                "\nEscolha uma das operacoes acima: ";

        String opcao = "";
        String showMsg = "";
        while (!opcao.equals("0")) {

            System.out.print(txtOp);
            opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    System.out.print("Insira a descricao: ");
                    String desc = scanner.nextLine();
                    if (estoque.validarDesc(desc)) {

                        System.out.print("Insira a quantidade: ");
                        int qtd = Integer.parseInt(scanner.nextLine());

                        if (estoque.validarQuantidade(qtd)) {
                            System.out.print("Insira o preco: ");
                            double preco = Float.parseFloat(scanner.nextLine());
                            estoque.cadastrar(grupoMassa);
                            System.out.println("Produto cadastrado");
                        }
                    }
                    break;
                case "2":
                    showMsg = "a";
                    break;
                case "3":
                    showMsg = "a";
                    break;
                case "4":
                    estoque.listarProdutos();
                    break;
                case "0":
                    System.out.println("Finalizado!");
                    break;
                default:
                    showMsg = "a";
                    break;
            }
            System.out.println("\n-----" + showMsg + "\n-----");
        }
        scanner.close();
    }
}

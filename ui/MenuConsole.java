package ui;

import java.util.Scanner;
import modelo.*;
import relatorio.*;
import servico.*;

public class MenuConsole {

    private Scanner scanner = new Scanner(System.in);

    private Estoque estoque = Estoque.getInstance();

    public double validarPositivo(String x) {
        while (true) {
            System.out.println("Insira " + x);

            try {
                double qtd = Double.parseDouble(scanner.nextLine().trim());

                if (Double.isFinite(qtd) && qtd > 0) {
                    return qtd;
                }

                System.out.println("O valor tem que ser maior que zero e finito.");

            } catch (NumberFormatException e) {
                System.out.println("Valor invalido. Digite um numero.");
            }
        }

    }

    private String textoMenu = "====== Controle de Estoque ======" +
            "\n (1) Cadastrar produto      " +
            " | (5) Listar produtos        " +
            "\n (2) Entrada de mercadoria  " +
            " | (6) Relatorios             " +
            "\n (3) Retirada de mercadoria " +
            " | (7) Excluir produto        " +
            "\n (4) Buscar produto         " +
            " | (0) Sair                   " +
            "\nInsira uma opcao acima:";

    private String textoMenuRelatorio = "====== Relatorios ======" +
            "\n(1) Completo" +
            "\n(2) Acima de tal valor" +
            "\n(0) Sair" +
            "\nInsira uma opcao acima:";

    private String textoGrupo = "====== Grupos ======" +
            "\n | (1) Area (metros quadrados)" +
            " | (2) Comprimento (metros)" +
            " | (3) Massa (kg)" +
            " | (4) Unitaria (un)" +
            " | (5) Volume (litros)" +
            " | (0) Sair" +
            "\nInsira a unidade:";

    public void mostrarMenu() {
        System.out.print(textoMenu);
    }

    public void cadastrar() {

        System.out.println("Insira a descricao: ");
        String desc = scanner.nextLine().trim();

        if (estoque.validarDesc(desc)) {
            String grupo = setGrupo();

            if (grupo.equals("0")) {
                System.out.println("Cadastro cancelado.");
                return;
            }

            double qtd = validarPositivo("a quantidade");
            double valor = validarPositivo("o valor");
            grupoSel(desc, qtd, valor, grupo);
        }
    }

    public void registrarEntrada() {
        System.out.println("Insira a descricao do produto: ");
        String desc = scanner.nextLine().trim();

        Produto p = estoque.buscarPorDescricao(desc);

        if (p == null) {
            System.out.println("Produto nao encontrado.");
            return;
        }

        System.out.println("(1) Entrada por quantidade");
        System.out.println("(2) Entrada por embalagens");
        System.out.println("(0) Cancelar");

        String opcao = scanner.nextLine().trim();

        switch (opcao) {
            case "1":
                double qtd = validarPositivo("a quantidade de entrada");
                p.addItem(qtd);
                break;

            case "2":
                double total = validarPositivo("o numero de embalagens");

                if (total != Math.floor(total) || total > Integer.MAX_VALUE) {
                    System.out.println("Informe um numero inteiro valido.");
                    return;
                }

                int embalagens = (int) total;

                double quantidadePorEmbalagem = validarPositivo("a quantidade por embalagem");

                p.addItem(embalagens, quantidadePorEmbalagem);
                break;

            case "0":
                System.out.println("Entrada cancelada.");
                return;

            default:
                System.out.println("Opcao invalida.");
                return;
        }

        System.out.println("Entrada registrada! Nova quantidade: "
                + p.getQuantidade() + " " + p.getUnidade());
    }

    public void registrarRetirada() {
        System.out.println("Insira a descricao do produto: ");
        String desc = scanner.nextLine().trim();

        Produto p = estoque.buscarPorDescricao(desc);
        if (p == null) {
            System.out.println("\n========" + "Produto nao encontrado." + "\n=======");
            return;
        }

        double qtd = validarPositivo("a quantidade de retirada");
        p.removeItem(qtd);
        System.out.println("Quantidade atual: " + p.getQuantidade() + " " + p.getUnidade());
    }

    public void buscar() {
        System.out.println("Insira a descricao do produto: ");
        String desc = scanner.nextLine().trim();

        Produto p = estoque.buscarPorDescricao(desc);
        if (p == null) {
            System.out.println("\n========" + "Produto nao encontrado." + "\n=======");
            return;
        }

        System.out.println("\n========" + "Produto encontrado." + "\n=======");
        System.out.println(p);
        System.out.println("--- movimentacoes ---");
        p.listarMovimentacoes();

    }

    public void excluir() {
        System.out.println("Insira a descricao do produto para excluir: ");
        String desc = scanner.nextLine().trim();

        if (estoque.excluir(desc)) {
            System.out.println("Produto excluido com sucesso!");
        } else {
            System.out.println("Produto nao encontrado.");
        }

    }

    public String setGrupo() {
        while (true) {
            System.out.println(textoGrupo);
            String grupo = scanner.nextLine().trim();

            if (grupo.matches("[0-5]")) {
                return grupo;
            }

            System.out.println("Opcao invalida. Escolha de 0 a 5.");
        }
    }

    public void grupoSel(String desc, double qtd, double preco, String grupo) {

        switch (grupo) {
            case "1":

                Area novaArea = new Area(desc, qtd, preco);
                estoque.cadastrar(novaArea);
                System.out.println("Produto cadastrado com sucesso!");
                break;
            case "2":
                Comprimento novoComp = new Comprimento(desc, qtd, preco);
                estoque.cadastrar(novoComp);
                System.out.println("Produto cadastrado com sucesso!");
                break;
            case "3":
                Massa novaMassa = new Massa(desc, qtd, preco);
                estoque.cadastrar(novaMassa);
                System.out.println("Produto cadastrado com sucesso!");
                break;
            case "4":
                Unidade novaUnidade = new Unidade(desc, qtd, preco);
                estoque.cadastrar(novaUnidade);
                System.out.println("Produto cadastrado com sucesso!");
                break;
            case "5":
                Volume novoVolume = new Volume(desc, qtd, preco);
                estoque.cadastrar(novoVolume);
                System.out.println("produto cadastrado com sucesso!");
                break;
            case "0":
                System.out.println("Finalizado!");
                break;
            default:
                System.out.println("Opcao invalida.");

        }
    }

    public void relatorios() {
        String relatorio = "";
        System.out.println(textoMenuRelatorio);
        relatorio = scanner.nextLine().trim();
        switch (relatorio) {
            case "1":
                Relatorio r = new RelatorioCompleto();
                r.gerar(estoque.getLista());
                break;
            case "2":
                double valor = validarPositivo("o valor minimo");
                Relatorio rAcima = new RelatorioAcimaDe(valor);
                rAcima.gerar(estoque.getLista());
                break;
            case "0":
                System.out.println("Finalizado!");
                break;
            default:
                System.out.println("Opcao invalida.");
        }

    }

    public void executar() {
        String opcao = "";
        while (!opcao.equals("0")) {
            mostrarMenu();
            opcao = scanner.nextLine().trim();
            switch (opcao) {
                case "1":
                    cadastrar();
                    break;
                case "2":
                    registrarEntrada();
                    break;
                case "3":
                    registrarRetirada();
                    break;
                case "4":
                    buscar();
                    break;
                case "5":
                    new RelatorioCompleto().gerar(estoque.getLista());
                    break;
                case "6":
                    relatorios();
                    break;
                case "7":
                    excluir();
                    break;
                case "0":
                    System.out.println("Finalizado!");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
        scanner.close();
    }
}

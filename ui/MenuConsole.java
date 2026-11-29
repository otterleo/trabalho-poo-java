package ui;

import java.util.Scanner;

import servico.*;
import modelo.*;
import relatorio.Relatorio;
import relatorio.RelatorioCompleto;

public class MenuConsole {

    private Scanner scanner = new Scanner(System.in);
    // private Estoque estoque = Estoque.cadastrar(Produto);

    private Estoque estoque = new Estoque();

    public double validarPositivo(String x) {
        System.out.println("Insira " + x);
        double qtd = Double.parseDouble(scanner.nextLine().trim());
        while (qtd <= 0) {
            System.out.print("O valor tem que ser maior que zero: ");
            qtd = Double.parseDouble(scanner.nextLine().trim());
        }
        return qtd;
    }

    private String textoMenu = "====== Controle de Estoque ======" +
            "\n(1) Cadastrar produto" +
            "\n(2) Entrada de mercadoria" +
            "\n(3) Retirada de mercadoria" +
            "\n(4) Buscar produto" +
            "\n(5) Listar produtos" +
            "\n(6) Relatórios" +
            "\n(7) Excluir produto" +
            "\n(0) Sair" +
            "\nInsira uma opcao acima:";

    private String textoMenuRelatorio = "====== Relatorios ======" +
            "\n(1) Completo" +
            "\n(2) Acima de tal valor" +
            "\n(0) Sair" +
            "\nInsira uma opcao acima:";

    private String textoGrupo = "====== Grupos ======" +
            "\n(1) Area" +
            "\n(2) Comprimento" +
            "\n(3) Massa" +
            "\n(4) Unidade" +
            "\n(5) Volume" +
            "\n(0) Sair" +
            "\nInsira uma opcao acima:";

    public void mostrarMenu() {
        System.out.println(textoMenu);
    }

    public void cadastrar() {

        System.out.println("Insira a descricao: ");
        String desc = scanner.nextLine().trim();

        if (estoque.validarDesc(desc)) {
            grupoSel(desc, validarPositivo("a quantidade"), validarPositivo("o valor"));
        }

    }

    public void registrarEntrada() {

    }

    public void registrarRetirada() {

    }

    public void buscar() {

    }

    public void excluir() {

    }

    public void grupoSel(String desc, double qtd, double preco) {
        String grupo = "";
        System.out.println(textoGrupo);
        grupo = scanner.nextLine().trim();
        switch (grupo) {
            case "1":
                System.out.println("1");
                break;
            case "2":
                System.out.println("2");
                break;
            case "3":
                Massa novaMassa = new Massa(desc, qtd, preco);
                estoque.cadastrar(novaMassa);
                break;
            case "4":
                System.out.println("4");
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
                System.out.println("2");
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

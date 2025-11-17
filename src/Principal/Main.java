package Principal;


import Objetos.*;
import java.util.Scanner;


public class Main {
    static Empresa empresa = new Empresa();
    static boolean rodando = true;
    static Scanner scan = new Scanner(System.in);


    public static void main(String[] args) {
        while (rodando) {
            menuPrincipal();
        }
    }


    public static void menuPrincipal() {
        System.out.println("\n============== MENU PRINCIPAL ==============");
        System.out.println("1 -> Cadastrar funcionário na empresa");
        System.out.println("2 -> Cadastrar obra na empresa");
        System.out.println("3 -> Cadastrar funcionário em obra");
        System.out.println("4 -> Listar construções de um funcionário");
        System.out.println("5 -> Listar funcionários de uma construção");
        System.out.println("0 -> Sair");
        System.out.print("Escolha: ");


        int escolha = scan.nextInt();
        scan.nextLine();


        switch (escolha) {
                case 1:
                    menuFuncionario();
                    break;
                case 2:
                    menuConstrucao();
                    break;
                case 3:
                    menuFuncionarioEmObra();
                    break;
                case 4:
                    listarConstrucoesDeFuncionario();
                    break;
                case 5:
                    listarFuncionariosDeConstrucao();
                    break;
                case 0:
                    System.out.println("Obrigado por usar o sistema!");
                    rodando = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
        }
    }


    public static void menuFuncionario() {
        Funcionario funcionario = new Funcionario();


        System.out.print("Nome do funcionário: ");
        funcionario.setNome(scan.nextLine());


        System.out.print("Cargo: ");
        funcionario.setCargo(scan.nextLine());


        System.out.print("Salário: ");
        funcionario.setSalario(scan.nextDouble());
        scan.nextLine();


        empresa.adicionarFuncionario(funcionario);
        System.out.println("Funcionário cadastrado com sucesso!");
    }


    public static void menuConstrucao() {
        Construcao construcao = new Construcao();
        Data data = new Data();


        System.out.print("Nome da obra: ");
        construcao.setNomeDaObra(scan.nextLine());


        System.out.print("Endereço da obra: ");
        construcao.setEndereco(scan.nextLine());


        System.out.print("Dia de início: ");
        data.setDia(scan.nextInt());
        System.out.print("Mês de início: ");
        data.setMes(scan.nextInt());
        System.out.print("Ano de início: ");
        data.setAno(scan.nextInt());
        scan.nextLine();


        construcao.setDataDeInicio(data);
        empresa.adicionarObra(construcao);
        System.out.println("Obra cadastrada com sucesso!");
    }


    public static void menuFuncionarioEmObra() {
        if (empresa.getFuncionarios().isEmpty() || empresa.getConstrucoes().isEmpty()) {
            System.out.println("É necessário ter ao menos um funcionário e uma obra cadastrados.");
            return;
        }


        System.out.println("\nFuncionários disponíveis:");
        empresa.listarFuncionarios();


        System.out.print("Digite o nome do funcionário: ");
        String nomeFuncionario = scan.nextLine();
        Funcionario func = empresa.buscarFuncionarioPorNome(nomeFuncionario);


        if (func == null) {
            System.out.println("Funcionário não encontrado!");
            return;
        }


        System.out.println("\nObras disponíveis:");
        empresa.listarObras();


        System.out.print("Digite o nome da obra: ");
        String nomeObra = scan.nextLine();
        Construcao obra = empresa.buscarConstrucaoPorNome(nomeObra);


        if (obra == null) {
            System.out.println("Obra não encontrada!");
            return;
        }


        empresa.cadastrarFuncionarioEmObra(func, obra);
        System.out.println("Funcionário adicionado à obra com sucesso!");
    }


    public static void listarConstrucoesDeFuncionario() {
        System.out.print("Digite o nome do funcionário: ");
        String nome = scan.nextLine();


        Funcionario func = empresa.buscarFuncionarioPorNome(nome);
        if (func == null) {
            System.out.println("Funcionário não encontrado!");
            return;
        }


        empresa.listarConstrucoesDoFuncionario(func);
    }


    public static void listarFuncionariosDeConstrucao() {
        System.out.print("Digite o nome da obra: ");
        String nomeObra = scan.nextLine();


        Construcao construcao = empresa.buscarConstrucaoPorNome(nomeObra);
        if (construcao == null) {
            System.out.println("Obra não encontrada!");
            return;
        }


        empresa.listarFuncionariosDaConstrucao(construcao);
    }
}



package Objetos;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private List<Construcao> construcoes;
    private List<Funcionario> funcionarios;


    public Empresa() {
        construcoes = new ArrayList<>();
        funcionarios = new ArrayList<>();
    }


    public void adicionarFuncionario(Funcionario novoFuncionario) {
        if (novoFuncionario != null) funcionarios.add(novoFuncionario);
    }


    public void removerFuncionario(String nome) {
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase(nome));
    }


    public void adicionarObra(Construcao novaConstrucao) {
        if (novaConstrucao != null) construcoes.add(novaConstrucao);
    }


    public void removerConstrucao(String nome) {
        construcoes.removeIf(c -> c.getNomeDaObra().equalsIgnoreCase(nome));
    }


    public void listarObras() {
        if (construcoes.isEmpty()) {
            System.out.println("Nenhuma obra cadastrada.");
            return;
        }
        for (Construcao c : construcoes) {
            System.out.println("- " + c.getNomeDaObra());
        }
    }


    public void listarFuncionarios() {
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }
        for (Funcionario f : funcionarios) {
            System.out.println("- " + f.getNome());
        }
    }


    public Funcionario buscarFuncionarioPorNome(String nome) {
        for (Funcionario f : funcionarios) {
            if (f.getNome().equalsIgnoreCase(nome)) return f;
        }
        return null;
    }


    public Construcao buscarConstrucaoPorNome(String nome) {
        for (Construcao c : construcoes) {
            if (c.getNomeDaObra().equalsIgnoreCase(nome)) return c;
        }
        return null;
    }


    public void cadastrarFuncionarioEmObra(Funcionario funcionario, Construcao construcao) {
        if (funcionario == null || construcao == null) return;
        construcao.adicionarFuncionario(funcionario);
        funcionario.adicionarConstrucao(construcao);
    }


    public void listarConstrucoesDoFuncionario(Funcionario funcionario) {
        if (funcionario.getConstrucoes().isEmpty()) {
            System.out.println(funcionario.getNome() + " não está cadastrado em nenhuma obra.");
            return;
        }


        System.out.println("Obras do funcionário " + funcionario.getNome() + ":");
        for (Construcao c : funcionario.getConstrucoes()) {
            System.out.println("- " + c.getNomeDaObra());
        }
    }


    public void listarFuncionariosDaConstrucao(Construcao construcao) {
        if (construcao.getFuncionarios().isEmpty()) {
            System.out.println("Nenhum funcionário nesta obra.");
            return;
        }


        System.out.println("Funcionários da obra " + construcao.getNomeDaObra() + ":");
        for (Funcionario f : construcao.getFuncionarios()) {
            System.out.println("- " + f.getNome());
        }
    }


    // Getters para facilitar acesso no menu
    public List<Construcao> getConstrucoes() { return construcoes; }
    public List<Funcionario> getFuncionarios() { return funcionarios; }
}

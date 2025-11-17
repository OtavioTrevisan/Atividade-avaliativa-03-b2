package Objetos;


import java.util.HashSet;
import java.util.Set;


public class Funcionario {
    private String nome;
    private String cargo;
    private double salario;
    private Set<Construcao> construcoes = new HashSet<>();


    public Funcionario() {}


    public Funcionario(String nome, String cargo, double salario) {
        setNome(nome);
        setCargo(cargo);
        setSalario(salario);
    }


    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome != null && !nome.isBlank()) this.nome = nome;
    }


    public String getCargo() { return cargo; }
    public void setCargo(String cargo) {
        if (cargo != null && !cargo.isBlank()) this.cargo = cargo;
    }


    public double getSalario() { return salario; }
    public void setSalario(double salario) {
        if (salario > 0) this.salario = salario;
    }


    public void adicionarConstrucao(Construcao construcao) {
        if (construcao != null) construcoes.add(construcao);
    }


    public Set<Construcao> getConstrucoes() {
        return construcoes;
    }
}


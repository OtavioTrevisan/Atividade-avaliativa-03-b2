package Objetos;


import java.util.HashSet;
import java.util.Set;


public class Construcao {
    private String nomeDaObra;
    private String endereco;
    private Data dataDeInicio;
    private Set<Funcionario> funcionarios = new HashSet<>();


    public Construcao() {}


    public Construcao(String nome, String endereco, Data dataDeInicio) {
        setNomeDaObra(nome);
        setEndereco(endereco);
        setDataDeInicio(dataDeInicio);
    }


    public String getNomeDaObra() { return nomeDaObra; }
    public void setNomeDaObra(String nomeDaObra) {
        if (nomeDaObra != null && !nomeDaObra.isBlank()) this.nomeDaObra = nomeDaObra;
    }


    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) {
        if (endereco != null && !endereco.isBlank()) this.endereco = endereco;
    }


    public Data getDataDeInicio() { return dataDeInicio; }
    public void setDataDeInicio(Data dataDeInicio) {
        if (dataDeInicio != null) this.dataDeInicio = dataDeInicio;
    }


    public void adicionarFuncionario(Funcionario funcionario) {
        if (funcionario != null) funcionarios.add(funcionario);
    }


    public Set<Funcionario> getFuncionarios() {
        return funcionarios;
    }
}



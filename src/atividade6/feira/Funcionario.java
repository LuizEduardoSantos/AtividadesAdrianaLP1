package atividade6.feira;

public class Funcionario {
    private String nome;
    private String cpf;
    private String funcao;

    public Funcionario(String nome, String cpf, String funcao) {
        this.nome = nome;
        this.cpf = cpf;
        this.funcao = funcao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public void atenderCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("Cliente inválido.");
            return;
        }

        System.out.println("Funcionário " + nome + " atendeu o cliente " + cliente.getNome() + ".");
    }

    public void reporEstoque(Frutas fruta, int quantidade) {
        if (fruta == null) {
            System.out.println("Fruta inválida.");
            return;
        }

        fruta.adicionarEstoque(quantidade);
        System.out.println("Funcionário " + nome + " repôs o estoque de " + fruta.getNome() + ".");
    }

    public void consultarDados() {
        System.out.println("Funcionário: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Função: " + funcao);
    }
}
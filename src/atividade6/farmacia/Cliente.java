package atividade6.farmacia;

public class Cliente {
    private String nome;
    private String cpf;
    private boolean possuiReceita;

    public Cliente(String nome, String cpf, boolean possuiReceita) {
        this.nome = nome;
        this.cpf = cpf;
        this.possuiReceita = possuiReceita;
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

    public boolean isPossuiReceita() {
        return possuiReceita;
    }

    public void setPossuiReceita(boolean possuiReceita) {
        this.possuiReceita = possuiReceita;
    }

    public void comprarProduto(Produto produto, int quantidade) {
        if (produto.isPrecisaReceita() && !possuiReceita) {
            System.out.println("O cliente não pode comprar esse produto sem receita.");
        } else {
            produto.vender(quantidade);
            System.out.println(nome + " comprou " + quantidade + " unidade(s) de " + produto.getNome());
        }
    }

    public void apresentarReceita() {
        possuiReceita = true;
        System.out.println(nome + " apresentou a receita.");
    }

    public void consultarDados() {
        System.out.println("Cliente: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Possui receita: " + possuiReceita);
    }
}

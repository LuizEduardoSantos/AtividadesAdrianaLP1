package atividade6.feira;

public class Cliente {
    private String nome;
    private String cpf;
    private double saldo;

    public Cliente(String nome, String cpf, double saldo) {
        this.nome = nome;
        this.cpf = cpf;
        this.saldo = saldo;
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

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void comprarFruta(Frutas fruta, int quantidade) {
        if (fruta == null) {
            System.out.println("Fruta inválida.");
            return;
        }

        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }

        double total = fruta.getPreco() * quantidade;

        if (saldo < total) {
            System.out.println(nome + " não tem saldo suficiente.");
            return;
        }

        if (fruta.getQuantidadeEstoque() < quantidade) {
            System.out.println("Estoque insuficiente.");
            return;
        }

        saldo -= total;
        fruta.vender(quantidade);
        System.out.println(nome + " comprou " + quantidade + " unidade(s) de " + fruta.getNome() + ".");
    }

    public void adicionarSaldo(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Saldo adicionado com sucesso.");
        } else {
            System.out.println("Valor inválido.");
        }
    }

    public void consultarDados() {
        System.out.println("Cliente: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Saldo: R$ " + saldo);
    }
}

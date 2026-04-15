package atividade6.barbeiro;

public class Servico {
    private String nome;
    private double preco;
    private int duracao;

    public Servico(String nome, double preco, int duracao) {
        this.nome = nome;
        this.preco = preco;
        this.duracao = duracao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual <= 0 || percentual > 100) {
            System.out.println("Percentual inválido.");
            return;
        }

        preco = preco - (preco * percentual / 100);
        System.out.println("Desconto aplicado. Novo preço: R$ " + preco);
    }

    public void alterarPreco(double novoPreco) {
        if (novoPreco <= 0) {
            System.out.println("Preço inválido.");
            return;
        }

        preco = novoPreco;
        System.out.println("Preço alterado para R$ " + preco);
    }

    public void exibirResumo() {
        System.out.println("Serviço: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Duração: " + duracao + " minutos");
    }
}
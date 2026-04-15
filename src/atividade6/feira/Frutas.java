package atividade6.feira;

public class Frutas {
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    public Frutas(String nome, double preco, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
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

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void vender(int quantidade) {
        if (quantidade > 0 && quantidadeEstoque >= quantidade) {
            quantidadeEstoque -= quantidade;
            System.out.println("Venda realizada com sucesso.");
        } else {
            System.out.println("Não foi possível realizar a venda.");
        }
    }

    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            quantidadeEstoque += quantidade;
            System.out.println("Estoque adicionado com sucesso.");
        } else {
            System.out.println("Quantidade inválida.");
        }
    }

    public void consultarEstoque() {
        System.out.println("Fruta: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + quantidadeEstoque);
    }
}

package atividade6.farmacia;

public class Produto {
    private String nome;
    private double preco;
    private String tipo;
    private String marca;
    private int quantidadeEstoque;
    private boolean precisaReceita;
    public Produto(String nome, double preco, String tipo, String marca,
                   int quantidadeEstoque, boolean precisaReceita)
    {

        this.nome = nome;
        this.preco = preco;
        this.tipo = tipo;
        this.marca = marca;
        this.quantidadeEstoque = quantidadeEstoque;
        this.precisaReceita = precisaReceita;

    }
public void setNome (String nome){
    this.nome = nome;
}
public String getNome () {
    return nome;
}
public void setPreco (Double preco){
    this.preco = preco;
    }
    public Double getPreco (){
        return preco;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public boolean isPrecisaReceita() {
        return precisaReceita;
    }

    public void setPrecisaReceita(boolean precisaReceita) {
        this.precisaReceita = precisaReceita;
    }
    public void vender(int quantidade){
        quantidadeEstoque -= quantidade;
    }

    public void adicionarProduto(int quantidade){
        quantidadeEstoque += quantidade;
    }

    public void removerProduto(int quantidade){
        quantidadeEstoque -= quantidade;
    }
}

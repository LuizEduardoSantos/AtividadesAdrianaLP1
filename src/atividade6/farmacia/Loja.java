package atividade6.farmacia;

public class Loja {
    private String nome;
    private String endereco;
    private boolean aberta;

    public Loja(String nome, String endereco, boolean aberta) {
        this.nome = nome;
        this.endereco = endereco;
        this.aberta = aberta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public boolean isAberta() {
        return aberta;
    }

    public void setAberta(boolean aberta) {
        this.aberta = aberta;
    }

    public void abrirLoja() {
        aberta = true;
        System.out.println("A loja foi aberta.");
    }

    public void fecharLoja() {
        aberta = false;
        System.out.println("A loja foi fechada.");
    }

    public void atenderCliente(Cliente cliente) {
        if (aberta) {
            System.out.println("Atendendo cliente: " + cliente.getNome());
        } else {
            System.out.println("A loja está fechada.");
        }
    }
}
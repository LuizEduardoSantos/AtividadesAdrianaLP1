package atividade6.barbeiro;

public class Cliente {
    private String nome;
    private String cpf;
    private int quantidadedecorte;

    public Cliente(String nome, String cpf, int quantidadedecorte) {
        this.nome = nome;
        this.cpf = cpf;
        this.quantidadedecorte = quantidadedecorte;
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

    public int getQuantidadedecorte() {
        return quantidadedecorte;
    }

    public void setQuantidadedecorte(int quantidadedecorte) {
        this.quantidadedecorte = quantidadedecorte;
    }

    public void comprarServico(Servico servico, int quantidadedecorte) {
        if (servico == null) {
            System.out.println("Serviço inválido.");
            return;
        }

        if (quantidadedecorte <= 0) {
            System.out.println("Quantidade de corte inválida.");
            return;
        }

        this.quantidadedecorte += quantidadedecorte;
        System.out.println("Serviço comprado com sucesso por " + nome);
    }

    public void consultarDados() {
        System.out.println("Cliente: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Quantidade de cortes: " + quantidadedecorte);
    }

    public void cancelarServico() {
        if (quantidadedecorte > 0) {
            quantidadedecorte--;
            System.out.println("Um serviço foi cancelado.");
        } else {
            System.out.println("Não há serviço para cancelar.");
        }
    }
}
package atividade6.barbeiro;

public class Barbeiro {
    private String nome;
    private String cpf;
    private String especialidade;

    public Barbeiro(String nome, String cpf, String especialidade) {
        this.nome = nome;
        this.cpf = cpf;
        this.especialidade = especialidade;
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

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public void atenderCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("Cliente inválido.");
            return;
        }

        System.out.println("O barbeiro " + nome + " atendeu o cliente " + cliente.getNome() + ".");
    }

    public void realizarServico(Cliente cliente, Servico servico) {
        if (cliente == null || servico == null) {
            System.out.println("Cliente ou serviço inválido.");
            return;
        }

        System.out.println(nome + " realizou o serviço " + servico.getNome() + " em " + cliente.getNome() + ".");
    }

    public void consultarDados() {
        System.out.println("Barbeiro: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Especialidade: " + especialidade);
    }
}

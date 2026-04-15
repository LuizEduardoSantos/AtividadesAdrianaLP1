package atividade6.barbeiro;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("João", "123.456.789-00", 0);
        Barbeiro barbeiro = new Barbeiro("Carlos", "987.654.321-00", "Corte masculino");
        Servico servico = new Servico("Corte de cabelo", 35.0, 40);

        cliente.consultarDados();
        System.out.println();

        barbeiro.consultarDados();
        System.out.println();

        servico.exibirResumo();
        System.out.println();

        cliente.comprarServico(servico, 2);
        System.out.println();

        barbeiro.atenderCliente(cliente);
        barbeiro.realizarServico(cliente, servico);
        System.out.println();

        servico.aplicarDesconto(10);
        servico.alterarPreco(40.0);
        System.out.println();

        cliente.cancelarServico();
        cliente.consultarDados();
    }
}

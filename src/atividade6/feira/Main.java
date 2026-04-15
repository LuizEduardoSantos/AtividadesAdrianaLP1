package atividade6.feira;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Luiz", "123.456.789-00", 50.0);
        Frutas fruta = new Frutas("Maçã", 3.5, 20);
        Funcionario funcionario = new Funcionario("Carlos", "987.654.321-00", "Vendedor");

        cliente.consultarDados();
        System.out.println();

        fruta.consultarEstoque();
        System.out.println();

        funcionario.consultarDados();
        System.out.println();

        funcionario.atenderCliente(cliente);
        System.out.println();

        cliente.comprarFruta(fruta, 5);
        System.out.println();

        fruta.consultarEstoque();
        System.out.println();

        funcionario.reporEstoque(fruta, 10);
        System.out.println();

        fruta.consultarEstoque();
        System.out.println();

        cliente.adicionarSaldo(20);
        cliente.consultarDados();
    }
}
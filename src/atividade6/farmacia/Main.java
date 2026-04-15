package atividade6.farmacia;

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("Paracetamol", 24.90, "Remédio", "Cimed", 34, false);
        Cliente cliente = new Cliente("Luiz", "123.456.789-00", false);
        Loja loja = new Loja("Farmácia Central", "Rua das Flores, 123", false);

        loja.abrirLoja();
        loja.atenderCliente(cliente);

        cliente.consultarDados();
        System.out.println();

        cliente.comprarProduto(produto, 2);
        System.out.println();

        cliente.apresentarReceita();
        cliente.consultarDados();
        System.out.println();

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: R$ " + produto.getPreco());
        System.out.println("Estoque atual: " + produto.getQuantidadeEstoque());
        System.out.println();

        loja.fecharLoja();
    }
}


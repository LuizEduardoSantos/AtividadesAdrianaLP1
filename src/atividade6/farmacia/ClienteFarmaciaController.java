package atividade6.farmacia;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ClienteFarmaciaController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCpf;

    @FXML
    private TextField txtPossuiReceita;

    @FXML
    private TextField txtQuantidade;

    @FXML
    private TextArea txtResultado;

    private Cliente cliente;

    private Produto produto = new Produto(
            "Paracetamol",
            24.90,
            "Remédio",
            "Cimed",
            34,
            false
    );

    @FXML
    public void criarCliente() {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        boolean possuiReceita = Boolean.parseBoolean(txtPossuiReceita.getText());

        cliente = new Cliente(nome, cpf, possuiReceita);

        txtResultado.setText(
                "Cliente criado com sucesso.\n" +
                        "Nome: " + cliente.getNome() + "\n" +
                        "CPF: " + cliente.getCpf() + "\n" +
                        "Possui receita: " + cliente.isPossuiReceita()
        );
    }

    @FXML
    public void comprarProduto() {
        int quantidade = Integer.parseInt(txtQuantidade.getText());

        cliente.comprarProduto(produto, quantidade);

        txtResultado.setText(
                "Tentativa de compra realizada.\n" +
                        "Cliente: " + cliente.getNome() + "\n" +
                        "Produto: " + produto.getNome() + "\n" +
                        "Estoque atual: " + produto.getQuantidadeEstoque()
        );
    }

    @FXML
    public void apresentarReceita() {
        cliente.apresentarReceita();

        txtResultado.setText(
                "Receita apresentada.\n" +
                        "Cliente: " + cliente.getNome() + "\n" +
                        "Possui receita: " + cliente.isPossuiReceita()
        );
    }

    @FXML
    public void consultarDados() {
        txtResultado.setText(
                "Dados do cliente:\n" +
                        "Nome: " + cliente.getNome() + "\n" +
                        "CPF: " + cliente.getCpf() + "\n" +
                        "Possui receita: " + cliente.isPossuiReceita()
        );
    }
}
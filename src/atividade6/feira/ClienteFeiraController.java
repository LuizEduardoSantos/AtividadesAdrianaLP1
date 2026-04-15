package atividade6.feira;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ClienteFeiraController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCpf;

    @FXML
    private TextField txtSaldo;

    @FXML
    private TextField txtQuantidade;

    @FXML
    private TextField txtValorSaldo;

    @FXML
    private TextArea txtResultado;

    private Cliente cliente;

    // Fruta fixa para simplificar a tela
    private Frutas fruta = new Frutas("Maçã", 3.5, 20);

    @FXML
    public void criarCliente() {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        double saldo = Double.parseDouble(txtSaldo.getText());

        cliente = new Cliente(nome, cpf, saldo);

        txtResultado.setText(
                "Cliente cadastrado com sucesso.\n" +
                        "Nome: " + cliente.getNome() + "\n" +
                        "CPF: " + cliente.getCpf() + "\n" +
                        "Saldo: R$ " + cliente.getSaldo()
        );
    }

    @FXML
    public void comprarFruta() {
        if (cliente == null) {
            txtResultado.setText("Cadastre o cliente primeiro.");
            return;
        }

        int quantidade = Integer.parseInt(txtQuantidade.getText());

        cliente.comprarFruta(fruta, quantidade);

        txtResultado.setText(
                "Tentativa de compra realizada.\n" +
                        "Cliente: " + cliente.getNome() + "\n" +
                        "Fruta: " + fruta.getNome() + "\n" +
                        "Saldo atual: R$ " + cliente.getSaldo() + "\n" +
                        "Estoque atual: " + fruta.getQuantidadeEstoque()
        );
    }

    @FXML
    public void adicionarSaldo() {
        if (cliente == null) {
            txtResultado.setText("Cadastre o cliente primeiro.");
            return;
        }

        double valor = Double.parseDouble(txtValorSaldo.getText());
        cliente.adicionarSaldo(valor);

        txtResultado.setText(
                "Saldo atualizado.\n" +
                        "Cliente: " + cliente.getNome() + "\n" +
                        "Saldo atual: R$ " + cliente.getSaldo()
        );
    }

    @FXML
    public void consultarDados() {
        if (cliente == null) {
            txtResultado.setText("Cadastre o cliente primeiro.");
            return;
        }

        txtResultado.setText(
                "Dados do cliente:\n" +
                        "Nome: " + cliente.getNome() + "\n" +
                        "CPF: " + cliente.getCpf() + "\n" +
                        "Saldo: R$ " + cliente.getSaldo()
        );
    }
}
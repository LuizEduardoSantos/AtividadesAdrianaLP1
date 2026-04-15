package atividade6.farmacia;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class LojaController {

    @FXML
    private TextField txtNomeLoja;

    @FXML
    private TextField txtEndereco;

    @FXML
    private TextArea txtResultado;

    private Loja loja;

    @FXML
    public void criarLoja() {
        String nome = txtNomeLoja.getText();
        String endereco = txtEndereco.getText();

        loja = new Loja(nome, endereco, false);

        txtResultado.setText(
                "Loja cadastrada com sucesso.\n" +
                        "Nome: " + loja.getNome() + "\n" +
                        "Endereço: " + loja.getEndereco() + "\n" +
                        "Aberta: " + loja.isAberta()
        );
    }

    @FXML
    public void abrirLoja() {
        if (loja == null) {
            txtResultado.setText("Cadastre a loja primeiro.");
            return;
        }

        loja.abrirLoja();

        txtResultado.setText(
                "A loja foi aberta.\n" +
                        "Nome: " + loja.getNome() + "\n" +
                        "Aberta: " + loja.isAberta()
        );
    }

    @FXML
    public void fecharLoja() {
        if (loja == null) {
            txtResultado.setText("Cadastre a loja primeiro.");
            return;
        }

        loja.fecharLoja();

        txtResultado.setText(
                "A loja foi fechada.\n" +
                        "Nome: " + loja.getNome() + "\n" +
                        "Aberta: " + loja.isAberta()
        );
    }

    @FXML
    public void atenderCliente() {
        if (loja == null) {
            txtResultado.setText("Cadastre a loja primeiro.");
            return;
        }

        Cliente cliente = new Cliente("Luiz", "123.456.789-00", false);

        loja.atenderCliente(cliente);

        if (loja.isAberta()) {
            txtResultado.setText(
                    "Atendendo cliente: " + cliente.getNome() + "\n" +
                            "Loja: " + loja.getNome() + "\n" +
                            "Aberta: " + loja.isAberta()
            );
        } else {
            txtResultado.setText(
                    "A loja está fechada.\n" +
                            "Cliente fixo: " + cliente.getNome() + "\n" +
                            "Loja: " + loja.getNome()
            );
        }
    }
}
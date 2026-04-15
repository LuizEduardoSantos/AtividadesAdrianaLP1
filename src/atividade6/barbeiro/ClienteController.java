package atividade6.barbeiro;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ClienteController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCpf;

    @FXML
    private TextField txtQuantidade;

    @FXML
    private TextArea txtResultado;

    @FXML
    public void cadastrarCliente() {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        int quantidade = Integer.parseInt(txtQuantidade.getText());

        Cliente cliente = new Cliente(nome, cpf, quantidade);

        txtResultado.setText(
                "Nome: " + cliente.getNome() + "\n" +
                        "CPF: " + cliente.getCpf() + "\n" +
                        "Quantidade de cortes: " + cliente.getQuantidadedecorte()
        );
    }
}

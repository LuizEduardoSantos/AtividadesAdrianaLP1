package atividade6.barbeiro;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class BarbeiroController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCpf;

    @FXML
    private TextField txtEspecialidade;

    @FXML
    private TextArea txtResultado;

    @FXML
    public void cadastrarBarbeiro() {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        String especialidade = txtEspecialidade.getText();

        txtResultado.setText(
                "Nome: " + nome + "\n" +
                "CPF: " + cpf + "\n" +
                "Especialidade: " + especialidade
        );
    }
}
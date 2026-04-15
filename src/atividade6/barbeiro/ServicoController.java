package atividade6.barbeiro;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ServicoController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtPreco;

    @FXML
    private TextField txtDuracao;

    @FXML
    private TextArea txtResultado;

    @FXML
    public void cadastrarServico() {
        String nome = txtNome.getText();
        double preco = Double.parseDouble(txtPreco.getText());
        int duracao = Integer.parseInt(txtDuracao.getText());

        Servico servico = new Servico(nome, preco, duracao);

        txtResultado.setText(
                "Nome: " + servico.getNome() + "\n" +
                        "Preço: " + servico.getPreco() + "\n" +
                        "Duração: " + servico.getDuracao() + " minutos"
        );
    }
}
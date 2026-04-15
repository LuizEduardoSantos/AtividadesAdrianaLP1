package atividade6.feira;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class FrutasFeiraController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtPreco;

    @FXML
    private TextField txtEstoque;

    @FXML
    private TextField txtQuantidadeOperacao;

    @FXML
    private TextArea txtResultado;

    private Frutas fruta;

    @FXML
    public void criarFruta() {
        String nome = txtNome.getText();
        double preco = Double.parseDouble(txtPreco.getText());
        int estoque = Integer.parseInt(txtEstoque.getText());

        fruta = new Frutas(nome, preco, estoque);

        txtResultado.setText(
                "Fruta cadastrada com sucesso.\n" +
                        "Nome: " + fruta.getNome() + "\n" +
                        "Preço: R$ " + fruta.getPreco() + "\n" +
                        "Estoque: " + fruta.getQuantidadeEstoque()
        );
    }

    @FXML
    public void venderFruta() {
        if (fruta == null) {
            txtResultado.setText("Cadastre a fruta primeiro.");
            return;
        }

        int quantidade = Integer.parseInt(txtQuantidadeOperacao.getText());
        fruta.vender(quantidade);

        txtResultado.setText(
                "Operação de venda realizada.\n" +
                        "Fruta: " + fruta.getNome() + "\n" +
                        "Preço: R$ " + fruta.getPreco() + "\n" +
                        "Estoque atual: " + fruta.getQuantidadeEstoque()
        );
    }

    @FXML
    public void adicionarEstoque() {
        if (fruta == null) {
            txtResultado.setText("Cadastre a fruta primeiro.");
            return;
        }

        int quantidade = Integer.parseInt(txtQuantidadeOperacao.getText());
        fruta.adicionarEstoque(quantidade);

        txtResultado.setText(
                "Estoque atualizado.\n" +
                        "Fruta: " + fruta.getNome() + "\n" +
                        "Preço: R$ " + fruta.getPreco() + "\n" +
                        "Estoque atual: " + fruta.getQuantidadeEstoque()
        );
    }

    @FXML
    public void consultarEstoque() {
        if (fruta == null) {
            txtResultado.setText("Cadastre a fruta primeiro.");
            return;
        }

        txtResultado.setText(
                "Dados da fruta:\n" +
                        "Nome: " + fruta.getNome() + "\n" +
                        "Preço: R$ " + fruta.getPreco() + "\n" +
                        "Estoque: " + fruta.getQuantidadeEstoque()
        );
    }
}
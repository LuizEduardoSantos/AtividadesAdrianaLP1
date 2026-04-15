package atividade6.farmacia;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ProdutoController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtPreco;

    @FXML
    private TextField txtTipo;

    @FXML
    private TextField txtReceita;

    @FXML
    private TextField txtEstoque;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtQuantidadeOperacao;

    @FXML
    private TextArea txtResultado;

    private Produto produto;

    @FXML
    public void criarProduto() {
        System.out.println("ENTROU NO METODO criarProduto");

        txtResultado.setText("Botão cadastrar foi clicado.");

        String nome = txtNome.getText();
        double preco = Double.parseDouble(txtPreco.getText());
        String tipo = txtTipo.getText();
        boolean precisaReceita = Boolean.parseBoolean(txtReceita.getText());
        int estoque = Integer.parseInt(txtEstoque.getText());
        String marca = txtMarca.getText();

        produto = new Produto(nome, preco, tipo, marca, estoque, precisaReceita);

        txtResultado.setText(
                "Produto criado com sucesso.\n" +
                        "Nome: " + produto.getNome() + "\n" +
                        "Preço: " + produto.getPreco() + "\n" +
                        "Tipo: " + produto.getTipo() + "\n" +
                        "Marca: " + produto.getMarca() + "\n" +
                        "Estoque: " + produto.getQuantidadeEstoque() + "\n" +
                        "Precisa receita: " + produto.isPrecisaReceita()
        );
    }

    @FXML
    public void venderProduto() {
        int quantidade = Integer.parseInt(txtQuantidadeOperacao.getText());
        produto.vender(quantidade);

        txtResultado.setText(
                "Venda realizada.\n" +
                        "Produto: " + produto.getNome() + "\n" +
                        "Estoque atual: " + produto.getQuantidadeEstoque()
        );
    }

    @FXML
    public void adicionarProduto() {
        int quantidade = Integer.parseInt(txtQuantidadeOperacao.getText());
        produto.adicionarProduto(quantidade);

        txtResultado.setText(
                "Produto adicionado.\n" +
                        "Produto: " + produto.getNome() + "\n" +
                        "Estoque atual: " + produto.getQuantidadeEstoque()
        );
    }

    @FXML
    public void removerProduto() {
        int quantidade = Integer.parseInt(txtQuantidadeOperacao.getText());
        produto.removerProduto(quantidade);

        txtResultado.setText(
                "Produto removido.\n" +
                        "Produto: " + produto.getNome() + "\n" +
                        "Estoque atual: " + produto.getQuantidadeEstoque()
        );
    }
}
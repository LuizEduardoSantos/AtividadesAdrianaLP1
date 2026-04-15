package atividade6.feira;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class FuncionarioFeiraController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCpf;

    @FXML
    private TextField txtFuncao;

    @FXML
    private TextArea txtResultado;

    private Funcionario funcionario;

    private Cliente cliente = new Cliente("Luiz", "123.456.789-00", 50.0);
    private Frutas fruta = new Frutas("Maçã", 3.5, 20);

    @FXML
    public void criarFuncionario() {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        String funcao = txtFuncao.getText();

        funcionario = new Funcionario(nome, cpf, funcao);

        txtResultado.setText(
                "Funcionário cadastrado com sucesso.\n" +
                        "Nome: " + funcionario.getNome() + "\n" +
                        "CPF: " + funcionario.getCpf() + "\n" +
                        "Função: " + funcionario.getFuncao()
        );
    }

    @FXML
    public void atenderCliente() {
        if (funcionario == null) {
            txtResultado.setText("Cadastre o funcionário primeiro.");
            return;
        }

        funcionario.atenderCliente(cliente);

        txtResultado.setText(
                "Atendimento realizado.\n" +
                        "Funcionário: " + funcionario.getNome() + "\n" +
                        "Cliente: " + cliente.getNome()
        );
    }



    @FXML
    public void consultarDados() {
        if (funcionario == null) {
            txtResultado.setText("Cadastre o funcionário primeiro.");
            return;
        }

        txtResultado.setText(
                "Dados do funcionário:\n" +
                        "Nome: " + funcionario.getNome() + "\n" +
                        "CPF: " + funcionario.getCpf() + "\n" +
                        "Função: " + funcionario.getFuncao()
        );
    }
}
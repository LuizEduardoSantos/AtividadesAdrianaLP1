package atividade6.feira;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppPrincipalFeira extends Application {

    @Override
    public void start(Stage stage) {
        Button btCliente = new Button("Cliente");
        Button btFrutas = new Button("Frutas");
        Button btFuncionario = new Button("Funcionário");

        btCliente.setPrefWidth(220);
        btFrutas.setPrefWidth(220);
        btFuncionario.setPrefWidth(220);

        btCliente.setOnAction(e -> abrirCliente());
        btFrutas.setOnAction(e -> abrirFrutas());
        btFuncionario.setOnAction(e -> abrirFuncionario());

        VBox root = new VBox(15, btCliente, btFrutas, btFuncionario);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 320, 240);
        stage.setTitle("Menu Principal Feira");
        stage.setScene(scene);
        stage.show();
    }

    private void abrirCliente() {
        try {
            new AppClienteFeira().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirFrutas() {
        try {
            new AppFrutasFeira().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirFuncionario() {
        try {
            new AppFuncionarioFeira().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
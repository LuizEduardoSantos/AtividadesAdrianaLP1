package atividade6.farmacia;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppPrincipalFarmacia extends Application {

    @Override
    public void start(Stage stage) {
        Button btProduto = new Button("Produto");
        Button btCliente = new Button("Cliente");
        Button btLoja = new Button("Loja");

        btProduto.setPrefWidth(200);
        btCliente.setPrefWidth(200);
        btLoja.setPrefWidth(200);

        btProduto.setOnAction(e -> abrirProduto());
        btCliente.setOnAction(e -> abrirCliente());
        btLoja.setOnAction(e -> abrirLoja());

        VBox root = new VBox(15, btProduto, btCliente, btLoja);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 300, 220);
        stage.setTitle("Menu Principal Farmácia");
        stage.setScene(scene);
        stage.show();
    }

    private void abrirProduto() {
        try {
            new AppProduto().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirCliente() {
        try {
            new AppClienteFarmacia().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirLoja() {
        try {
            new AppLoja().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

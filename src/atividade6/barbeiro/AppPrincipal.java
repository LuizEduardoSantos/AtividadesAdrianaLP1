package atividade6.barbeiro;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppPrincipal extends Application {

    @Override
    public void start(Stage stage) {
        Button btBarbeiro = new Button("Barbeiro");
        Button btCliente = new Button("Cliente");
        Button btServico = new Button("Serviço");

        btBarbeiro.setPrefWidth(200);
        btCliente.setPrefWidth(200);
        btServico.setPrefWidth(200);

        btBarbeiro.setOnAction(e -> abrirBarbeiro());
        btCliente.setOnAction(e -> abrirCliente());
        btServico.setOnAction(e -> abrirServico());

        VBox root = new VBox(15, btBarbeiro, btCliente, btServico);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 300, 220);
        stage.setTitle("Menu Principal");
        stage.setScene(scene);
        stage.show();
    }

    private void abrirBarbeiro() {
        try {
            new AppBarbeiro().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirCliente() {
        try {
            new AppCliente().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirServico() {
        try {
            new AppServico().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

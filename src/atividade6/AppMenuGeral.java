package atividade6;

import atividade6.barbeiro.AppPrincipal;
import atividade6.farmacia.AppPrincipalFarmacia;
import atividade6.feira.AppPrincipalFeira;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppMenuGeral extends Application {

    @Override
    public void start(Stage stage) {
        Button btBarbearia = new Button("Barbearia");
        Button btFarmacia = new Button("Farmácia");
        Button btFeira = new Button("Feira");

        btBarbearia.setPrefWidth(220);
        btFarmacia.setPrefWidth(220);
        btFeira.setPrefWidth(220);

        btBarbearia.setOnAction(e -> abrirBarbearia());
        btFarmacia.setOnAction(e -> abrirFarmacia());
        btFeira.setOnAction(e -> abrirFeira());

        VBox root = new VBox(20, btBarbearia, btFarmacia, btFeira);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 320, 240);
        stage.setTitle("Menu Geral");
        stage.setScene(scene);
        stage.show();
    }

    private void abrirBarbearia() {
        try {
            new AppPrincipal().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirFarmacia() {
        try {
            new AppPrincipalFarmacia().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirFeira() {
        try {
            new AppPrincipalFeira().start(new Stage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
package com.example.demo2;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Login extends Application {
    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Label title = new Label("Login Form (FXML)");
        title.setStyle("-fx-font-size: 20px;");

        Label emailLabel = new Label("Email ID:");
        TextField emailField = new TextField();

        Label passLabel = new Label("Password:");
        PasswordField passField = new PasswordField();

        Button btn = new Button("Submit");

        // จัดวางลง Grid
        grid.add(title, 0, 0, 2, 1); // แถว 0, คอลัมน์ 0, กินพื้นที่ 2 คอลัมน์
        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(passLabel, 0, 2);
        grid.add(passField, 1, 2);

        VBox root = new VBox(20, grid, btn);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 500, 350);
        primaryStage.setTitle("User Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



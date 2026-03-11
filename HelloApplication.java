package com.example.demo2;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage primaryStage) {
        Text text = new Text("Hello, World.");
        text.setFont(new Font(40)); // ปรับขนาดตัวอักษร

        StackPane root = new StackPane();
        root.getChildren().add(text);

        Scene scene = new Scene(root, 400, 250);
        primaryStage.setTitle("Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
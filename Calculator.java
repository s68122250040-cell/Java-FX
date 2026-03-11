package com.example.demo2;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;


public class Calculator extends Application {
    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        TextField num1 = new TextField();
        TextField num2 = new TextField();
        TextField result = new TextField();
        result.setEditable(false);

        grid.add(new Label("First operand:"), 0, 0);
        grid.add(num1, 1, 0);
        grid.add(new Label("Second operand:"), 0, 1);
        grid.add(num2, 1, 1);


        Button btnAdd = new Button("Add");
        Button btnSub = new Button("Subtract");
        Button btnMul = new Button("Multiply");
        Button btnDiv = new Button("Divide");

        HBox buttonBox = new HBox(5, btnAdd, btnSub, btnMul, btnDiv);
        grid.add(buttonBox, 0, 2, 2, 1);

        grid.add(new Label("Result:"), 0, 3);
        grid.add(result, 1, 3);


        btnAdd.setOnAction(e -> {
            double res = Double.parseDouble(num1.getText()) + Double.parseDouble(num2.getText());
            result.setText(String.valueOf(res));
        });

        Scene scene = new Scene(grid, 400, 200);
        primaryStage.setTitle("Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}




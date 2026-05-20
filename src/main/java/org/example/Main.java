package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        GridPane grid = new GridPane();//organiza en cuadrulizas de filas y columnas
        grid.setVgap(10);//separacion vertical
        grid.setHgap(10);//separacion horizontal

        //creamos etiquetas y sus campos a rellenar
        Label nombreLabel = new Label("Nombre:");
        TextField nombreField = new TextField();

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();

        Label passwordLabel = new Label("Contraseña:");
        PasswordField passwordField = new PasswordField();//al poner PasswordField se **** al escribir

        //les colocamos en el grind
        Label mensajeLabel = new Label("");
        //fila 0
        grid.add(nombreLabel, 0, 0);
        grid.add(nombreField, 1, 0);

        //fila 1
        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);

        //fila 2
        grid.add(passwordLabel, 0, 2);
        grid.add(passwordField, 1, 2);

        grid.add(mensajeLabel, 1, 3);//fila 3 column 1


        Button button = new Button("Enviar");
        grid.add(button, 1, 4);//fila 4 column 1
        //a este boton le damos las acciones de validacion

        button.setOnAction(event -> {
            if (nombreField.getText().isEmpty() ||
                    emailField.getText().isEmpty() ||
                    passwordField.getText().isEmpty()) {

                mensajeLabel.setText("Termina de rellenar los campos");
            } else {
                mensajeLabel.setText("Formulario correcto");
            }
        });//comprobamos que ningun campo este vacio


        Scene scene = new Scene(grid, 350, 250); //mostramos la ventana
        primaryStage.setTitle("Eje 11 - Formulario");
        primaryStage.setScene(scene);
        primaryStage.show();//se crea la escena, se pone titulo se hace visible y se asigna a la ventana
    }

    public static void main(String[] args) {
        launch(args);
    }
}

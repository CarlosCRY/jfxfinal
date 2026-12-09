package com.ccasais.jfxfinal;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

// Para crear los juegos necesitaremos Random y Scanner
import java.util.Random;
import java.util.Scanner;

import java.io.IOException;

import static javafx.scene.text.TextAlignment.CENTER;

public class QuadGames extends Application {
    private static int COMOQUECUATRO = 4;
    private static Insets REGULAR = new Insets(10, 10, 10, 10);
    private static Scene main;
    private static Scene[] games = new Scene[4];
    private static Random random = new Random();
    private static Scanner scr = new Scanner(System.in);
    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("CryMySong presenta: CuatroJuegos");
        // Pantalla principal.
        VBox root0 = new VBox();
        Image CMSAvatar;
        Label greetings = new Label("¡Bienvenido a CuatroJuegos!\nCreado por CryMySong\n" +
                "Elige el juego que prefieras y G-O-Z-A");
        greetings.setFont(new Font(20));
        greetings.setTextAlignment(CENTER);
        VBox.setMargin(greetings, REGULAR);
        // Panel con los 4 botones para acceder a los juegos.
        GridPane gamebuttons = new GridPane();
        gamebuttons.setVgap(10);
        gamebuttons.setHgap(10);
        Button[] gButtons = new Button[4];
        for (int i = 0; i < COMOQUECUATRO; i++) {
            gButtons[i] = new Button();
            gButtons[i].setPrefSize(200, 120);
        }
        gButtons[0].setText("OperAdivinación");
        gamebuttons.add(gButtons[0], 0, 0);
        gButtons[1].setText("2");
        gamebuttons.add(gButtons[1], 1, 0);
        gButtons[2].setText("3");
        gamebuttons.add(gButtons[2], 0, 1);
        gButtons[3].setText("4");
        gamebuttons.add(gButtons[3], 1, 1);
        gamebuttons.setAlignment(Pos.CENTER);
        VBox.setMargin(gamebuttons, REGULAR);
        // Asignamos todo a la raíz de la pantalla principal.
        root0.getChildren().addAll(greetings, gamebuttons);
        root0.setAlignment(Pos.CENTER);

        // Inicializamos las pantallas y asignamos la pantalla de inicio
        main = new Scene(root0, 640,480);
        games[0] = new Scene(ariGuess(),640, 480);
        stage.setScene(main);
        stage.show();
    }
    public static VBox ariGuess () {
        Font fSize = new Font(18);
        Insets iMargin = new Insets(40, 20, 40, 20 );
        VBox root1 = new VBox();
        Label heading = new Label("Adivina la parte que falta");
        heading.setFont(new Font(20));
        VBox.setMargin(heading, iMargin);
        HBox operation = new HBox();
        Label num1 = new Label();
        Label ope = new Label();
        Label num2 = new Label();
        Label equa = new Label("=");
        Label result = new Label();
        HBox.setMargin(num1, iMargin);
        num1.setFont(fSize);
        HBox.setMargin(num2, iMargin);
        num2.setFont(fSize);
        HBox.setMargin(ope, iMargin);
        ope.setFont(fSize);
        HBox.setMargin(equa, iMargin);
        equa.setFont(fSize);
        HBox.setMargin(result, iMargin);
        result.setFont(fSize);
        operation.getChildren().addAll(num1,ope,num2,equa,result);
        TextField input = new TextField();
        VBox.setMargin(input, iMargin);
        Button aInput = new Button("Aceptar");
        VBox.setMargin(aInput, iMargin);
        root1.getChildren().addAll(heading, operation, input, aInput);


        return root1;
    }

    private static void main (String[] args) {launch();}
}

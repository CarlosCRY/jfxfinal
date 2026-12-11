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
    // Varios valores de instancia para que sean constantes
    private static final int COMOQUECUATRO = 4;
    private static final Insets IMARGIN = new Insets(10, 10, 10, 10);
    private static final Font FSIZE = new Font(18);
    private static Scene main;
    private static Scene[] games = new Scene[COMOQUECUATRO];
    // Para que tengan permanencia
    private static int[] success = new int[COMOQUECUATRO];
    private static int[] fail = new int[COMOQUECUATRO];
    // Variables estáticas de el primer juego
    private int n1;
    private int n2;
    private int op;
    private double nr;
    private int position;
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
        VBox.setMargin(greetings, IMARGIN);
        // Panel con los 4 botones para acceder a los juegos.
        GridPane gamebuttons = new GridPane();
        gamebuttons.setVgap(10);
        gamebuttons.setHgap(10);
        Button[] gButtons = new Button[COMOQUECUATRO];
        for (int i = 0; i < COMOQUECUATRO; i++) {
            gButtons[i] = new Button();
            gButtons[i].setPrefSize(200, 120);
        }
        gButtons[0].setText("OperAdivinación");
        gamebuttons.add(gButtons[0], 0, 0);
        gButtons[0].setOnAction(e -> stage.setScene(games[0]));
        gButtons[1].setText("2");
        gamebuttons.add(gButtons[1], 1, 0);
        gButtons[2].setText("3");
        gamebuttons.add(gButtons[2], 0, 1);
        gButtons[3].setText("4");
        gamebuttons.add(gButtons[3], 1, 1);
        gamebuttons.setAlignment(Pos.CENTER);
        VBox.setMargin(gamebuttons, IMARGIN);
        // Asignamos todo a la raíz de la pantalla principal.
        root0.getChildren().addAll(greetings, gamebuttons);
        root0.setAlignment(Pos.CENTER);

        // Inicializamos la pantalla de inicio
        main = new Scene(root0, 640, 480);

        //
        // Primer juego: OperAdivinación
        //

        // Las variables del juego
        int n1 = random.nextInt(1, 10);
        int n2 = random.nextInt(1, 10);
        int op = random.nextInt(0, 4);
        double nr = operator(n1, n2, op);
        int position = random.nextInt(0, 4);
        // La raiz
        VBox root1 = new VBox();
        // El panel de puntuación
        HBox score1 = new HBox();
        Label scoring1 = new Label("Aciertos");
        HBox.setMargin(scoring1, IMARGIN);
        scoring1.setFont(FSIZE);
        Label sn1 = new Label(String.valueOf(success[0]));
        HBox.setMargin(sn1, IMARGIN);
        sn1.setFont(FSIZE);
        Label failing1 = new Label("Fallos");
        HBox.setMargin(failing1, IMARGIN);
        failing1.setFont(FSIZE);
        Label fn1 = new Label(String.valueOf(fail[0]));
        HBox.setMargin(fn1, IMARGIN);
        fn1.setFont(FSIZE);
        score1.getChildren().addAll(scoring1, sn1, failing1, fn1);
        score1.setAlignment(Pos.TOP_RIGHT);
        // Las instrucciones
        Label heading = new Label("Adivina la parte que falta\nLos números están entre 1 y 9\n" +
                "La operación puede ser una suma, resta, multiplicación o división");
        heading.setFont(new Font(20));
        heading.setTextAlignment(CENTER);
        VBox.setMargin(heading, IMARGIN);
        // La operación
        HBox operation = new HBox();
        Label num1 = new Label(String.valueOf(n1));
        Label ope = new Label(assignOper(op));
        Label num2 = new Label(String.valueOf(n2));
        Label equa = new Label("=");
        Label result = new Label(String.valueOf(nr));
        HBox.setMargin(num1, IMARGIN);
        num1.setFont(FSIZE);
        HBox.setMargin(num2, IMARGIN);
        num2.setFont(FSIZE);
        HBox.setMargin(ope, IMARGIN);
        ope.setFont(FSIZE);
        HBox.setMargin(equa, IMARGIN);
        equa.setFont(FSIZE);
        HBox.setMargin(result, IMARGIN);
        result.setFont(FSIZE);
        if (position == 0) {
            num1.setText("?");
        } else if (position == 1) {
            ope.setText("?");
        } else if (position == 2) {
            num2.setText("?");
        } else {
            result.setText("?");
        }
        operation.getChildren().addAll(num1, ope, num2, equa, result);
        operation.setAlignment(Pos.CENTER);
        // La parte interactiva
        TextField input = new TextField();
        VBox.setMargin(input, IMARGIN);
        input.setMaxWidth(40);
        Button aInput = new Button("Aceptar");
        aInput.setFont(FSIZE);
        VBox.setMargin(aInput, IMARGIN);
        // Aviso del resultado del input
        Label notice = new Label();
        notice.setFont(FSIZE);
        VBox.setMargin(notice, IMARGIN);
        // Definimos aquí lo que hace "aInput" para que sepa que "notice" existe
        aInput.setOnAction(e -> {
                    if (input.getText().isEmpty()) {
                        notice.setText("¡Oye! ¡Deja de pulsar el botón sin escribir nada antes!");
                    } else {
                        if ((position == 0 && input.getText().strip().equals(String.valueOf(n1))) ||
                                (position == 2 && input.getText().strip().equals(String.valueOf(n2))) ||
                                    (position == 3 && input.getText().strip().equals(String.valueOf(nr)))) {
                            game1Success(success[0], n1, n2, op, nr, position);
                            sn1.setText(String.valueOf(success[0]));
                            num1.setText(String.valueOf(n1));
                            num2.setText(String.valueOf(n2));
                            result.setText(String.valueOf(nr));
                            ope.setText(assignOper(op));
                            if (position == 0) {
                                num1.setText("?");
                            } else if (position == 1) {
                                ope.setText("?");
                            } else if (position == 2) {
                                num2.setText("?");
                            } else {
                                result.setText("?");
                            }
                            notice.setText("¡Acertaste! Prueba con una nueva operación");
                        } else if ((position == 1 && op == 0 && input.getText().strip().equals("+")) ||
                                (position == 1 && op == 1 && input.getText().strip().equals("-")) ||
                                        (position == 1 && op == 2 && (input.getText().strip().equalsIgnoreCase("x")
                                                || input.getText().strip().equals("*"))) ||
                                                (position == 1 && op == 3 && (input.getText().strip().equals(":") ||
                                                input.getText().strip().equals("/")))) {
                            game1Success(success[0], n1, n2, op, nr, position);
                            sn1.setText(String.valueOf(success[0]));
                            num1.setText(String.valueOf(n1));
                            num2.setText(String.valueOf(n2));
                            result.setText(String.valueOf(nr));
                            ope.setText(assignOper(op));
                            if (position == 0) {
                                num1.setText("?");
                            } else if (position == 1) {
                                ope.setText("?");
                            } else if (position == 2) {
                                num2.setText("?");
                            } else {
                                result.setText("?");
                            }
                            notice.setText("¡Acertaste! Prueba con una nueva operación");
                        } else {
                            fail[0]++;
                            fn1.setText(String.valueOf(fail[0]));
                            notice.setText("¡Fallaste! Intenta de nuevo");
                        }
                    }
                });
        // Botón menú principal.
        Button returner = new Button("Volver al menú de inicio");
        returner.setFont(FSIZE);
        VBox.setMargin(returner, IMARGIN);
        returner.setOnAction(e -> stage.setScene(main));
        root1.getChildren().addAll(score1, heading, operation, input, aInput, notice, returner);
        root1.setAlignment(Pos.CENTER);

        games[0] = new Scene(root1, 640, 480);

        // Asignamos la pantalla de inicio
        stage.setScene(main);
        stage.show();
    }

    private static double operator(int x, int y, int o) {
        switch (o) {
            case 0:
                return x + y;
            case 1:
                return x - y;
            case 2:
                return x * y;
            case 3:
                return x / y;
            default:
                return 0;
        }
    }

    private static String assignOper(int o) {
        switch (o) {
            case 0:
                return "+";
            case 1:
                return "-";
            case 2:
                return "x";
            case 3:
                return ":";
            default:
                return "?";
        }
    }

    private void game1assign() {
        n1 = random.nextInt(1, 10);
        n2 = random.nextInt(1, 10);
        o = random.nextInt(0, 4);
        r = operator(n1, n2, o);
        p = random.nextInt(0, 4);
    }

    private static void main(String[] args) {
        launch();
    }
}

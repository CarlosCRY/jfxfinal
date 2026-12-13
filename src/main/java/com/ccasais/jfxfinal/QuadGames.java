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

// Para crear los juegos necesitaremos Random
import java.util.Random;

// Para lidear con los números decimales, necesitaremos DecimalFormat
import java.text.DecimalFormat;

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
    // Aquí van 2 variables que tuve que convertir en estáticas
    private static int position1;
    private static String solution1;
    // La librería "Random" para poder generar randomización.
    private static Random random = new Random();
    // DecimalFormat para simplificar los decimales
    private static DecimalFormat df = new DecimalFormat("0.#");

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
                "La operación puede ser una suma, resta, multiplicación o división\n" +
                "Las divisiones redondean el primer decimal. Usa siempre la \",\"");
        heading.setFont(new Font(20));
        heading.setTextAlignment(CENTER);
        VBox.setMargin(heading, IMARGIN);
        // La operación
        HBox operation = new HBox();
        Label num1 = new Label();
        Label ope = new Label();
        Label num2 = new Label();
        Label equa = new Label("=");
        Label result = new Label();
        game1assign(num1, ope, num2, result);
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
                    } else if (input.getText().strip().equals(solution1)){
                        success[0]++;
                        sn1.setText(String.valueOf(success[0]));
                        notice.setText("¡Acertaste! Prueba con una nueva operación");
                        game1assign(num1, ope, num2, result);
                    } else if (input.getText().strip().equals("*") && solution1.equals("x")){
                        success[0]++;
                        sn1.setText(String.valueOf(success[0]));
                        notice.setText("¡Acertaste! Prueba con una nueva operación");
                        game1assign(num1, ope, num2, result);
                    } else if (input.getText().strip().equals("/") && solution1.equals(":")){
                        success[0]++;
                        sn1.setText(String.valueOf(success[0]));
                        notice.setText("¡Acertaste! Prueba con una nueva operación");
                        game1assign(num1, ope, num2, result);
                    } else {
                        fail[0]++;
                        fn1.setText(String.valueOf(fail[0]));
                        notice.setText("¡Fallaste! Intenta de nuevo");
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

    private static double operator(Double x, Double y, String o) {
        switch (o) {
            case "+":
                return x + y;
            case "-":
                return x - y;
            case "x":
                return x * y;
            case ":":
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
    private void game1assign(Label n1, Label o, Label n2, Label nr) {
        n1.setText(String.valueOf(random.nextInt(1, 10)));
        o.setText((assignOper(random.nextInt(0, 4))));
        n2.setText(String.valueOf(random.nextInt(1, 10)));
        nr.setText(String.valueOf(
                df.format(operator(Double.valueOf(n1.getText()),Double.valueOf(n2.getText()),o.getText()))));
        position1 = random.nextInt(0, 4);
        if (position1 == 0) {
            solution1 = n1.getText();
            n1.setText("?");
        } else if (position1 == 1) {
            solution1 = o.getText();
            o.setText("?");
        } else if (position1 == 2) {
            solution1 = n2.getText();
            n2.setText("?");
        } else {
            solution1 = nr.getText();
            nr.setText("?");
        }
    }

    private static void main(String[] args) {
        launch();
    }
}

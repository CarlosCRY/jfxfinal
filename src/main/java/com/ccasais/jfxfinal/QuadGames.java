package com.ccasais.jfxfinal;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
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
        gButtons[1].setText("Piedra, papel o tijeras");
        gamebuttons.add(gButtons[1], 1, 0);
        gButtons[1].setOnAction(e -> stage.setScene(games[1]));
        gButtons[2].setText("Clickea la O");
        gamebuttons.add(gButtons[2], 0, 1);
        gButtons[2].setOnAction(e -> stage.setScene(games[2]));
        gButtons[3].setText("¿Cómo que cuatro?");
        gamebuttons.add(gButtons[3], 1, 1);
        gButtons[3].setOnAction(e -> stage.setScene(games[3]));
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
        Label heading1 = new Label("Adivina la parte que falta\nLos números están entre 1 y 9\n" +
                "La operación puede ser una suma, resta, multiplicación o división\n" +
                "Las divisiones redondean el primer decimal. Usa siempre la \",\"");
        heading1.setFont(new Font(20));
        heading1.setTextAlignment(CENTER);
        VBox.setMargin(heading1, IMARGIN);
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
        Label notice1 = new Label();
        notice1.setFont(FSIZE);
        VBox.setMargin(notice1, IMARGIN);
        // Definimos aquí lo que hace "aInput" para que sepa que "notice" existe
        aInput.setOnAction(e -> {
                    // Si el jugador no introduce nada
                    if (input.getText().isBlank()) {
                        notice1.setText("¡Oye! ¡Deja de pulsar el botón sin escribir nada antes!");
                    // Primer caso si acierta
                    } else if (input.getText().strip().equals(solution1)){
                        success[0]++;
                        sn1.setText(String.valueOf(success[0]));
                        notice1.setText("¡Acertaste! Prueba con una nueva operación");
                        game1assign(num1, ope, num2, result);
                    // En los dos siguientes casos se tiene en cuenta que el jugador introduzca el símbolo alternativo
                    } else if (input.getText().strip().equals("*") && solution1.equals("x")){
                        success[0]++;
                        sn1.setText(String.valueOf(success[0]));
                        notice1.setText("¡Acertaste! Prueba con una nueva operación");
                        game1assign(num1, ope, num2, result);
                    } else if (input.getText().strip().equals("/") && solution1.equals(":")){
                        success[0]++;
                        sn1.setText(String.valueOf(success[0]));
                        notice1.setText("¡Acertaste! Prueba con una nueva operación");
                        game1assign(num1, ope, num2, result);
                    // Para los fallos
                    } else {
                        fail[0]++;
                        fn1.setText(String.valueOf(fail[0]));
                        notice1.setText("¡Fallaste! Intenta de nuevo");
                    }
                });
        // Botón menú principal.
        Button returner1 = new Button("Volver al menú de inicio");
        returner1.setFont(FSIZE);
        VBox.setMargin(returner1, IMARGIN);
        returner1.setOnAction(e -> stage.setScene(main));
        // La asignación de todo a root1
        root1.getChildren().addAll(score1, heading1, operation, input, aInput, notice1, returner1);
        root1.setAlignment(Pos.CENTER);

        // Declaramos el primer juego.
        games[0] = new Scene(root1, 640, 480);

        //
        // Segundo juego: Hacha-lanza-espada
        //

        // La raiz
        VBox root2 = new VBox();
        // El panel de puntuación
        HBox score2 = new HBox();
        Label scoring2 = new Label("Aciertos");
        HBox.setMargin(scoring2, IMARGIN);
        scoring2.setFont(FSIZE);
        Label sn2 = new Label(String.valueOf(success[1]));
        HBox.setMargin(sn2, IMARGIN);
        sn2.setFont(FSIZE);
        Label failing2 = new Label("Fallos");
        HBox.setMargin(failing2, IMARGIN);
        failing2.setFont(FSIZE);
        Label fn2 = new Label(String.valueOf(fail[1]));
        HBox.setMargin(fn2, IMARGIN);
        fn2.setFont(FSIZE);
        score2.getChildren().addAll(scoring2, sn2, failing2, fn2);
        score2.setAlignment(Pos.TOP_RIGHT);
        // Las instrucciones
        Label heading2 = new Label("Prueba tu suerte ¿Piedra, papel o tijera?\n" +
                "Piedra gana tijeras, tijeras gana papel, papel gana piedra");
        heading2.setFont(new Font(20));
        heading2.setTextAlignment(CENTER);
        VBox.setMargin(heading2, IMARGIN);
        // Esta vez ponemos el letrero de aviso antes
        Label notice2 = new Label();
        notice2.setFont(FSIZE);
        VBox.setMargin(notice2, IMARGIN);
        notice2.setTextAlignment(CENTER);
        // Los botones
        HBox choices = new HBox();
        Button axeb = new Button("Piedra");
        axeb.setOnAction(e -> {
            // Resultados hachas
            int enemy = random.nextInt(3);
            if (enemy == 2) {
                success[1]++;
                sn2.setText(String.valueOf(success[1]));
                notice2.setText("Elijo tijeras.\nPiedra gana a tijeras\n¡Vences! ¿Quieres seguir?");
            } else if (enemy == 0){
                notice2.setText("Elijo piedra.\nPiedra contra piedra\n¡Empate! Prueba otra vez");
            } else {
                fail[1]++;
                fn2.setText(String.valueOf(fail[1]));
                notice2.setText("Elijo papel.\nPiedra pierde contra papel\n¡Pierdes! ¿Quieres intentarlo de nuevo?");
            }
        });
        HBox.setMargin(axeb, IMARGIN);
        axeb.setFont(FSIZE);
        Button swordb = new Button("Papel");
        swordb.setOnAction(e -> {
            // Resultados lanzas
            int enemy = random.nextInt(3);
            if (enemy == 0) {
                success[1]++;
                sn2.setText(String.valueOf(success[1]));
                notice2.setText("Elijo piedra.\nPapel gana a piedra\n¡Vences! ¿Quieres seguir?");
            } else if (enemy == 1){
                notice2.setText("Elijo papel.\nPapel contra papel\n¡Empate! Prueba otra vez");
            } else {
                fail[1]++;
                fn2.setText(String.valueOf(fail[1]));
                notice2.setText("Elijo tijeras.\nPapel pierde contra tijeras\n¡Pierdes! ¿Quieres intentarlo de nuevo?");
            }
        });
        HBox.setMargin(swordb, IMARGIN);
        swordb.setFont(FSIZE);
        Button lanceb = new Button("Tijeras");
        lanceb.setOnAction(e -> {
            // Resultados lanzas
            int enemy = random.nextInt(3);
            if (enemy == 1) {
                success[1]++;
                sn2.setText(String.valueOf(success[1]));
                notice2.setText("Elijo papel.\nTijeras gana a papel\n¡Vences! ¿Quieres seguir?");
            } else if (enemy == 2){
                notice2.setText("Elijo tijeras.\nTijeras contra tijeras\n¡Empate! Prueba otra vez");
            } else {
                fail[1]++;
                fn2.setText(String.valueOf(fail[1]));
                notice2.setText("Elijo Piedra.\nTijeras pierde contra piedra\n¡Pierdes! ¿Quieres intentarlo de nuevo?");
            }
        });
        HBox.setMargin(lanceb, IMARGIN);
        lanceb.setFont(FSIZE);
        choices.getChildren().addAll(axeb, swordb, lanceb);
        choices.setAlignment(Pos.CENTER);

        // Botón menú principal.
        Button returner2 = new Button("Volver al menú de inicio");
        returner2.setFont(FSIZE);
        VBox.setMargin(returner2, IMARGIN);
        returner2.setOnAction(e -> stage.setScene(main));
        // La asignación de todo a root2
        root2.getChildren().addAll(score2, heading2, notice2, choices, returner2);
        root2.setAlignment(Pos.CENTER);

        // Declaramos el segundo juego.
        games[1] = new Scene(root2, 640, 480);

        //
        // Tercer juego: Mata-topos
        //

        // La raiz
        VBox root3 = new VBox();
        // El panel de puntuación
        HBox score3 = new HBox();
        Label scoring3 = new Label("Relajación");
        HBox.setMargin(scoring3, IMARGIN);
        scoring2.setFont(FSIZE);
        Label sn3 = new Label(String.valueOf(success[2]));
        HBox.setMargin(sn3, IMARGIN);
        sn3.setFont(FSIZE);
        // Label failing3 = new Label("Fallos");
        // HBox.setMargin(failing3, IMARGIN);
        // failing3.setFont(FSIZE);
        // Label fn3 = new Label(String.valueOf(fail[2]));
        // HBox.setMargin(fn3, IMARGIN);
        // fn3.setFont(FSIZE);
        score3.getChildren().addAll(scoring3, sn3);
        score3.setAlignment(Pos.TOP_RIGHT);
        // Las instrucciones
        Label heading3 = new Label("¿Que tal si nos relajamos un poco?\n" +
                "Pulsa la O para relajarte (A falta de burbujas)");
        heading3.setFont(new Font(20));
        heading3.setTextAlignment(CENTER);
        VBox.setMargin(heading3, IMARGIN);
        // Esta vez ponemos el letrero de aviso antes
        // Los botones
        GridPane field = new GridPane();
        ColumnConstraints cC = new ColumnConstraints();
        cC.setHgrow(Priority.ALWAYS);
        cC.setFillWidth(true);
        RowConstraints rC = new RowConstraints();
        rC.setVgrow(Priority.ALWAYS);
        rC.setFillHeight(true);
        Button[][] holes = new Button[5][5];
        for (int i = 0; i <= COMOQUECUATRO; i++) {
            field.getColumnConstraints().add(cC);
            for (int j = 0; j <= COMOQUECUATRO; j++) {
                holes[i][j] = new Button();
                holes[i][j].setFont(FSIZE);
                field.add(holes[i][j], i, j);
                field.getRowConstraints().add(rC);
                holes[i][j].setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            }
        }
        whereIsMole(holes, sn3);
        // Botón menú principal.
        Button returner3 = new Button("Volver al menú de inicio");
        returner3.setFont(FSIZE);
        VBox.setMargin(returner3, IMARGIN);
        returner3.setOnAction(e -> stage.setScene(main));
        // La asignación de todo a root3
        root3.getChildren().addAll(score3, heading3, field, returner3);
        root3.setAlignment(Pos.CENTER);

        // Declaramos el tercer juego.
        games[2] = new Scene(root3, 640, 480);

        //
        // Cuarto juego: ¿Como que cuatro?
        //

        // La raiz
        VBox root4 = new VBox();
        // El panel de puntuación
        HBox score4 = new HBox();
        Label scoring4 = new Label("Aciertos");
        HBox.setMargin(scoring4, IMARGIN);
        scoring4.setFont(FSIZE);
        Label sn4 = new Label(String.valueOf(success[3]));
        HBox.setMargin(sn4, IMARGIN);
        sn4.setFont(FSIZE);
        Label failing4 = new Label("Fallos");
        HBox.setMargin(failing4, IMARGIN);
        failing4.setFont(FSIZE);
        Label fn4 = new Label(String.valueOf(fail[3]));
        HBox.setMargin(fn4, IMARGIN);
        fn4.setFont(FSIZE);
        score4.getChildren().addAll(scoring4, sn4, failing4, fn4);
        score4.setAlignment(Pos.TOP_RIGHT);
        // Las instrucciones
        Label heading4 = new Label("¿Es este número múltiplo de 4?\n" +
                "Elige la opción correcta");
        heading4.setFont(new Font(20));
        heading4.setTextAlignment(CENTER);
        VBox.setMargin(heading4, IMARGIN);
        // Letrero de aviso
        Label notice4 = new Label();
        notice4.setFont(FSIZE);
        VBox.setMargin(notice4, IMARGIN);
        notice4.setTextAlignment(CENTER);
        // El número
        Label tNumber = new Label();
        tNumber.setFont(new Font(24));
        VBox.setMargin(tNumber, IMARGIN);
        tNumber.setTextAlignment(CENTER);
        whatDoYouMeanFour(tNumber);
        // Los botones
        HBox yon = new HBox();
        Button yes = new Button("Sí");
        yes.setOnAction(e -> {
            // Resultados de sí
            if (Double.valueOf(tNumber.getText()) % 4 == 0) {
                success[3]++;
                sn4.setText(String.valueOf(success[3]));
                notice4.setText("¡Exacto! ¡Es múltiplo de 4!\nPrueba con el siguiente número");
            } else {
                fail[3]++;
                fn4.setText(String.valueOf(fail[3]));
                notice4.setText("¡Fallaste! ¡No es múltiplo de 4!\n¿Que tal si lo intentas de nuevo con este número?");
            }
            whatDoYouMeanFour(tNumber);
        });
        HBox.setMargin(yes, IMARGIN);
        yes.setFont(FSIZE);
        Button no = new Button("No");
        no.setOnAction(e -> {
            // Resultados de no
            if (Double.valueOf(tNumber.getText()) % 4 != 0) {
                success[3]++;
                sn4.setText(String.valueOf(success[3]));
                notice4.setText("¡Exacto! ¡No es múltiplo de 4!\nPrueba con el siguiente número");
            } else {
                fail[3]++;
                fn4.setText(String.valueOf(fail[3]));
                notice4.setText("¡Fallaste! ¡Es múltiplo de 4!\n¿Que tal si lo intentas de nuevo con este número?");
            }
            whatDoYouMeanFour(tNumber);
        });
        HBox.setMargin(no, IMARGIN);
        no.setFont(FSIZE);
        yon.getChildren().addAll(yes, no);
        yon.setAlignment(Pos.CENTER);
        // Botón menú principal.
        Button returner4 = new Button("Volver al menú de inicio");
        returner4.setFont(FSIZE);
        VBox.setMargin(returner4, IMARGIN);
        returner4.setOnAction(e -> stage.setScene(main));
        // La asignación de todo a root4
        root4.getChildren().addAll(score4, heading4, notice4, tNumber, yon, returner4);
        root4.setAlignment(Pos.CENTER);

        // Declaramos el segundo juego.
        games[3] = new Scene(root4, 640, 480);

        // Asignamos la pantalla de inicio
        stage.setScene(main);
        stage.show();
    }
    // Función para realizar la operación del 1º juego
    private double operator(Double x, Double y, String o) {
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
    // Función para asignar operador
    private String assignOper(int o) {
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
    // Función para modificar las etiquetas del juego 1 usando Random.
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
    // Una función para crear una asignación recursiva aleatoria.
    private void whereIsMole (Button[][] holes, Label score){
        int x = random.nextInt(0, 5);
        int y = random.nextInt(0, 5);
        holes[x][y].setText("O");
        holes[x][y].setOnAction(e -> {
            success[2]++;
            score.setText(String.valueOf(success[2]));
            holes[x][y].setText("");
            holes[x][y].setOnAction(null);
            whereIsMole(holes, score);
        });
    }

    private void whatDoYouMeanFour (Label x) {
        int y = random.nextInt(1000, 10000);
        if (y % 2 != 0) {
            y++;
        }
        x.setText(String.valueOf(y));
    }

    // Lanzador
    private static void main(String[] args) {
        launch();
    }
}

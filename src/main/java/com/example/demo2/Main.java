package com.example.demo2;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class Main extends Application {

    @Override

    public void start(Stage stage) {
        VBox root = new VBox(20);
        Scene scene = new Scene(root, 400, 500);
        stage.setScene(scene);

        //закрытие окна

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.BACK_QUOTE) {
                stage.close();
            }
        });

        //текст оглавление

        Text text = new Text();
        text.setFont(Font.font("Helvetica", FontWeight.BOLD, 20));
        text.setFill(Color.WHITE);
        text.setText("-system-monitor-");
        root.getChildren().add(text);

        //текст cpu

        Text text1 = new Text();
        text1.setFont(Font.font("Helvetica", FontWeight.BOLD, 13));
        text1.setFill(Color.WHITE);
        text1.setText("cpu");
        root.getChildren().add(text1);

        //текст gpu

        Text text2 = new Text();
        text2.setFont(Font.font("Helvetica", FontWeight.BOLD, 13));
        text2.setFill(Color.WHITE);
        text2.setText("gpu");
        root.getChildren().add(text2);

        //текст memory

        Text text3 = new Text();
        text3.setFont(Font.font("Helvetica", FontWeight.BOLD, 13));
        text3.setFill(Color.WHITE);
        text3.setText("memory");
        root.getChildren().add(text3);

        //текст fps

        Text text4 = new Text();
        text4.setFont(Font.font("Helvetica", FontWeight.BOLD, 17));
        text4.setFill(Color.WHITE);
        text4.setText("fps");
        root.getChildren().add(text4);

        //настройка размеров и позиции

        stage.setMaxHeight(300);
        stage.setMaxWidth(250);
        stage.setMinHeight(300);
        stage.setMinWidth(250);
        stage.setHeight(300);
        stage.setWidth(250);
        stage.setX(8);
        stage.setY(8);

        //настройка внешнего вида

        stage.setAlwaysOnTop(true);
        stage.setOpacity(0.85);
        scene.setFill(Color.BLACK);
        stage.initStyle(javafx.stage.StageStyle.UNDECORATED);
        stage.show();
        
       
                }
    public static void main(String[] args) {
        launch();

        
    }
}

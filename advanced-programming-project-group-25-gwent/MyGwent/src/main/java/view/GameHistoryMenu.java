package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.User;

import java.io.File;
import java.util.Scanner;

public class GameHistoryMenu extends Application {
    User user;
    public GameHistoryMenu (User user) {
        this.user = user;
    }
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        setsize(pane);
        Label date = new Label();
        date.setLayoutX(0);
        date.setLayoutY(50);
        pane.getChildren().add(date);
        date.setText("Date");
        Label opponent = new Label();
        opponent.setLayoutX(200);
        opponent.setLayoutY(50);
        pane.getChildren().add(opponent);
        opponent.setText("opponent's username");
        Label myScores = new Label();
        myScores.setLayoutX(400);
        myScores.setLayoutY(50);
        pane.getChildren().add(myScores);
        myScores.setText("my score");
        Label enemyScores = new Label();
        enemyScores.setLayoutX(700);
        enemyScores.setLayoutY(50);
        pane.getChildren().add(enemyScores);
        enemyScores.setText("enemy score");
        Label winner = new Label();
        winner.setLayoutX(1000);
        winner.setLayoutY(50);
        pane.getChildren().add(winner);
        winner.setText("winner's username");
        File file = new File("C:\\Desktop\\advanced-programming-project-group-25-last\\MyGwent\\src\\main\\java\\model\\" + user.getUsername() + ".txt");
        Scanner scanner = new Scanner(file);
        int i = 1;
        while (scanner.hasNext()) {
            Label label1 = new Label();
            Label label2 = new Label();
            Label label3 = new Label();
            Label label4 = new Label();
            Label label5 = new Label();
            String[] gameData = scanner.nextLine().split("-");
            label1.setText(gameData[0]);
            label1.setLayoutX(0);
            label1.setLayoutY(i * 50 + 50);
            pane.getChildren().add(label1);


            label2.setText(gameData[1]);
            label2.setLayoutX(200);
            label2.setLayoutY(i * 50 + 50);
            pane.getChildren().add(label2);

            label3.setText(gameData[2]);
            label3.setLayoutX(400);
            label3.setLayoutY(i * 50 + 50);
            pane.getChildren().add(label3);

            label4.setText(gameData[3]);
            label4.setLayoutX(700);
            label4.setLayoutY(i * 50 + 50);
            pane.getChildren().add(label4);


            label5.setText(gameData[4]);
            label5.setLayoutX(1000);
            label5.setLayoutY(i * 50 + 50);
            pane.getChildren().add(label5);

            if (ProfileMenuController.num == i) {
                break;
            }
            i++;
        }
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
    public static void setsize(Pane pane) {
        pane.setMaxHeight(600);
        pane.setMinHeight(600);
        pane.setMaxWidth(1200);
        pane.setMinWidth(1200);
    }
}

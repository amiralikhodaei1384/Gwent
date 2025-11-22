package view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.User;

import java.util.Comparator;
import java.util.Scanner;

public class ScoreBoardViewer extends Application {

    public static Stage stage;
    @Override
    public void start(Stage primaryStage) throws Exception {

        ScoreBoardViewer.stage = primaryStage;

        User.allUsers.sort(Comparator.comparingInt(User :: getNumberOfWin).reversed().thenComparing(User :: getUsername));
        VBox usernameBox = new VBox(10); // Vertical layout for usernames
        VBox numberOfWinBox = new VBox(10); // Vertical layout for number of wins
        usernameBox.setStyle("-fx-background-color: transparent;");
        numberOfWinBox.setStyle("-fx-background-color: transparent;");
        int size = Math.min(User.allUsers.size(), 10);
        for (int i = 0; i < size; i++) {
            User user = User.allUsers.get(i);
            Button button = new Button(i+1 + ". " + user.getUsername());
            button.setStyle("-fx-background-color: transparent; -fx-font-family: Andalus; -fx-font-size: 18px;");
            usernameBox.getChildren().add(button);

            Button button1 = new Button(String.valueOf(user.getNumberOfWin()));
            button1.setStyle("-fx-background-color: transparent; -fx-font-family: Andalus; -fx-font-size: 18px;");
            numberOfWinBox.getChildren().add(button1);
        }
        usernameBox.setAlignment(Pos.CENTER);
        numberOfWinBox.setAlignment(Pos.CENTER);
        HBox twoVBoxes = new HBox(usernameBox, numberOfWinBox);
        twoVBoxes.setAlignment(Pos.CENTER);
        twoVBoxes.setSpacing(180);
        ScrollPane scrollPane = new ScrollPane(twoVBoxes);
        scrollPane.setFitToHeight(true); // Adjust to your needs
        VBox vBox = new VBox();
        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(20);
        Button button = new Button("Back to Main Menu");
        button.setOnMouseClicked(e -> {
            try {
                backToMain();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        button.getStylesheets().add(ScoreBoardViewer.class.getResource("/CSS/style.css").toExternalForm());
        button.setStyle("-fx-font-size: 18px;" +
                "-fx-padding: 10px 20px;" +
                "-fx-background-color: #e74c3c;" +
                "-fx-text-fill: #070000;" +
                "-fx-border-radius: 5px;" +
                "-fx-background-radius: 5px;");
        vBox.getChildren().addAll(twoVBoxes, button);
        String imagePath = "/Images/img_10.png";
        Image backgroundImage = new Image(getClass().getResource(imagePath).toExternalForm());
        BackgroundFill backgroundFill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, null);
        BackgroundSize backgroundSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, false);
        BackgroundImage background = new BackgroundImage (backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                backgroundSize);
        vBox.setBackground(new Background(new BackgroundFill[]{backgroundFill}, new BackgroundImage[]{background}));
        Scene scene = new Scene(vBox, 700, 700);
        primaryStage.setTitle("User Scoreboard");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    private void backToMain () throws Exception {
        MainMenu mainMenu = new MainMenu();
        mainMenu.start(ScoreBoardViewer.stage);
    }
}
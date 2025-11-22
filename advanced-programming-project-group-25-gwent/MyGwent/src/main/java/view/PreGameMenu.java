package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.User;

import java.util.Objects;

public class PreGameMenu extends Application {
   static Stage staticStage;
    private static User currentInPreGameUser;
    private static User notTurnPreGameUser;

    public static User getCurrentInPreGameUser() {
        return currentInPreGameUser;
    }

    public static void setCurrentInPreGameUser(User currentInPreGameUser) {
        PreGameMenu.currentInPreGameUser = currentInPreGameUser;
    }

    public static User getNotTurnPreGameUser() {
        return notTurnPreGameUser;
    }

    public static void setNotTurnPreGameUser(User notTurnPreGameUser) {
        PreGameMenu.notTurnPreGameUser = notTurnPreGameUser;
    }

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = FXMLLoader.load(
            Objects.requireNonNull(PreGameMenu.class.getResource("/FXML/PreGame.fxml")));
        staticStage = stage;
        stage.centerOnScreen();
        stage.setResizable(true);
        setsize(pane);
        pane.setBackground(new Background(createBackgroundImage()));
        Scene scene = new Scene(pane);
        stage.setTitle("");
        stage.setScene(scene);
        stage.show();
    }
    private BackgroundImage createBackgroundImage () {
        Image image = new Image(Objects.requireNonNull(
            GameMenu.class.getResource(
            "/assets/preGameBackGround.jfif")).toExternalForm(), 600 ,400, false, false);
        return new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
    }
    public static void setsize (Pane pane) {
        pane.setMaxHeight(400);
        pane.setMinHeight(400);
        pane.setMaxWidth(600);
        pane.setMinWidth(600);
    }
}


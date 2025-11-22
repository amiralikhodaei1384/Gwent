package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Objects;

public class FXMLUserInfoMenu extends Application {

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        AnchorPane pane = FXMLLoader.load(
                Objects.requireNonNull(
                        FXMLUserInfoMenu.class.getResource("/FXML/UserInfo.fxml")));
        Scene scene = new Scene(pane);
        pane.setBackground(new Background(createBackgroundImage()));
        stage.setResizable(true);
        stage.centerOnScreen();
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

}

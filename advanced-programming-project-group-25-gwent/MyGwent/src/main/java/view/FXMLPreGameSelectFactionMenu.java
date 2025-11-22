package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Deck;
import model.User;

import java.util.Objects;

public class FXMLPreGameSelectFactionMenu extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = FXMLLoader.load(
                Objects.requireNonNull(PreGameMenu.class.getResource("/FXML/SelectFaction.fxml")));
        Scene scene = new Scene(pane);
        pane.setBackground(new Background(createBackgroundImage()));
        stage.setResizable(true);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();
    }

    public void monstersOnMouseClicked(MouseEvent mouseEvent) {
        User user = PreGameMenu.getCurrentInPreGameUser();
        user.setDeck(new Deck());
        user.getDeck().setFaction("Monsters");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("faction changed to Monsters");
        alert.show();
    }

    public void skelligeOnMouseClicked(MouseEvent mouseEvent) {
        User user = PreGameMenu.getCurrentInPreGameUser();
        user.setDeck(new Deck());
        user.getDeck().setFaction("Skellige");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("faction changed to Skellige");
        alert.show();
    }

    public void nilfgaardOnMouseClicked(MouseEvent mouseEvent) {
        User user = PreGameMenu.getCurrentInPreGameUser();
        user.setDeck(new Deck());
        user.getDeck().setFaction("Nilfgaard");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("faction changed to Nilfgaard");
        alert.show();
    }

    public void scoiataelOnMouseClicked(MouseEvent mouseEvent) {
        User user = PreGameMenu.getCurrentInPreGameUser();
        user.setDeck(new Deck());
        user.getDeck().setFaction("Scoiatael");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("faction changed to Scoiatael");
        alert.show();
    }

    public void northernRealmsOnMouseClicked(MouseEvent mouseEvent) {
        User user = PreGameMenu.getCurrentInPreGameUser();
        user.setDeck(new Deck());
        user.getDeck().setFaction("Northern Realms");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("faction changed to Northern Realms");
        alert.show();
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

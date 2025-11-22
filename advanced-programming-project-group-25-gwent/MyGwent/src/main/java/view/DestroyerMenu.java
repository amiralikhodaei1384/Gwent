package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.Card;

public class DestroyerMenu extends Application {
    GameMenu gameMenu;
    Label label = new Label("add one card to your hand");
    Font font = new Font(22);
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        setsize(pane);
        label.setTextFill(Color.BLACK);
        label.setFont(font);
        pane.getChildren().add(label);
        label.setLayoutX(0);
        label.setLayoutY(5);
        for (int i = 0; i < gameMenu.game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().size(); i++) {
            Card card = gameMenu.game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().get(i);
            pane.getChildren().add(card);
            card.setX(i * 90);
            card.setY(138);
            card.setOnMouseClicked(mouseEvent -> {
                gameMenu.destroyerSelected = false;
                gameMenu.game.getTurn().getSide().getInHandCards().add(card);
                gameMenu.game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().remove(card);
                GameMenu.pane.getChildren().add(card);
                stage.close();
                try {
                    gameMenu.cardProgramLastPart();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
    public void setGameMenu (GameMenu gameMenu) {
        this.gameMenu = gameMenu;
    }
    public void setsize(Pane pane) {
        pane.setMaxHeight(400);
        pane.setMinHeight(400);
        pane.setMaxWidth(600);
        pane.setMinWidth(600);
    }
}

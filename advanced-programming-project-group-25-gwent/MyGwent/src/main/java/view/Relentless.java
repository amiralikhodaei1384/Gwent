package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.Card;

public class Relentless extends Application {
    GameMenu gameMenu;
    Pane pane;
    Stage stage;
    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        pane = new Pane();
        setsize(pane);
        Scene scene = new Scene(pane);
        showDiscard();
        selectCard();
        stage.setScene(scene);
        stage.show();
    }

    private void selectCard() {
        for (Card card : GameMenu.game.getNotturn().getSide().getDiscardPile()) {
            card.setOnMouseClicked(mouseEvent -> {
                if (!card.isItHero()) {
                    gameMenu.imperialSelected = false;
                    GameMenu.game.getTurn().getSide().getInHandCards().add(card);
                    GameMenu.game.getNotturn().getSide().getDiscardPile().remove(card);
                    pane.getChildren().remove(card);
                    GameMenu.game.getTurn().getSide().setInHandCardX(0);
                    GameMenu.pane.getChildren().removeAll(GameMenu.game.getTurn().getSide().getInHandCards());
                    gameMenu.showInHandCards(GameMenu.pane);
                    stage.close();
                    try {
                        gameMenu.cardProgramLastPart();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
    }

    private void showDiscard() {
        for (int i = 0; i < GameMenu.game.getNotturn().getSide().getDiscardPile().size(); i++) {
            Card card = GameMenu.game.getNotturn().getSide().getDiscardPile().get(i);
            card.setX(i * 90);
            card.setY(335);
            pane.getChildren().add(card);
        }
    }

    public Relentless(GameMenu gameMenu) {
        this.gameMenu = gameMenu;
    }
    public void setsize(Pane pane) {
        pane.setMaxHeight(800);
        pane.setMinHeight(800);
        pane.setMaxWidth(1000);
        pane.setMinWidth(1000);
    }
}

package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.*;

import java.util.Objects;
import java.util.Random;

public class CheatMenu extends Application {
    static Game game;
    public Label label;
    Stage stage;
    Random random = new Random();
    Font font = new Font(24);

    public void addingToHand(MouseEvent mouseEvent) {
        switch (game.getTurn().getDeck().getFaction()) {
            case "Scoiatael" :
                Faction.setScoiatael();
                String string = Faction.scoiataelUnits.get(random.nextInt(Faction.scoiataelUnits.size()));
                ScoiataelUnitCard card = new ScoiataelUnitCard(string);
                game.getTurn().getSide().getInHandCards().add(card);
                GameMenu.pane.getChildren().removeAll(game.getTurn().getSide().getInHandCards());
                game.getTurn().getSide().setInHandCardX(0);
                game.gameMenu.showInHandCards(GameMenu.pane);
                game.gameMenu.cardSelect();
                break;
            case "Nilfgaard" :
                Faction.setNilfgaard();
                String string1 = Faction.nilfgaardUnits.get(random.nextInt(Faction.nilfgaardUnits.size()));
                NilfgaardUintCard card1 = new NilfgaardUintCard(string1);
                game.getTurn().getSide().getInHandCards().add(card1);
                GameMenu.pane.getChildren().removeAll(game.getTurn().getSide().getInHandCards());
                game.getTurn().getSide().setInHandCardX(0);
                game.gameMenu.showInHandCards(GameMenu.pane);
                game.gameMenu.cardSelect();
                break;
            case "Skellige" :
                Faction.setSkellige();
                String string2 = Faction.skelligeUnits.get(random.nextInt(Faction.skelligeUnits.size()));
                SkelligeUnitCard card2 = new SkelligeUnitCard(string2);
                game.getTurn().getSide().getInHandCards().add(card2);
                GameMenu.pane.getChildren().removeAll(game.getTurn().getSide().getInHandCards());
                game.getTurn().getSide().setInHandCardX(0);
                game.gameMenu.showInHandCards(GameMenu.pane);
                game.gameMenu.cardSelect();
                break;
            case "Monsters" :
                Faction.setMonsterUnits();
                String string3 = Faction.monsterUnits.get(random.nextInt(Faction.monsterUnits.size()));
                MonstersUnitCard card3 = new MonstersUnitCard(string3);
                game.getTurn().getSide().getInHandCards().add(card3);
                GameMenu.pane.getChildren().removeAll(game.getTurn().getSide().getInHandCards());
                game.getTurn().getSide().setInHandCardX(0);
                game.gameMenu.showInHandCards(GameMenu.pane);
                game.gameMenu.cardSelect();
                break;
            case "Northern Realms" :
                Faction.setNorthern();
                String string4 = Faction.northernRealmsUnits.get(random.nextInt(Faction.northernRealmsUnits.size()));
                NilfgaardUintCard card4 = new NilfgaardUintCard(string4);
                game.getTurn().getSide().getInHandCards().add(card4);
                GameMenu.pane.getChildren().removeAll(game.getTurn().getSide().getInHandCards());
                game.getTurn().getSide().setInHandCardX(0);
                game.gameMenu.showInHandCards(GameMenu.pane);
                game.gameMenu.cardSelect();

                break;
        }
        setLabel();
    }

    public void increaseLife(MouseEvent mouseEvent) {
        if (game.getTurn().getSide().getLives() == 1) {
            game.getTurn().getSide().myFirstRuby.setImage(new Image(String.valueOf(CheatMenu.class.getResource("/assets/ruby_red.png"))));
            game.getTurn().getSide().setLives(2);
        }
        setLabel();
    }

    public void notChangeTurn(MouseEvent mouseEvent) {
        game.notChangeTurn = true;
        setLabel();
    }

    public void destroyEnemyWeather(MouseEvent mouseEvent) {
        for (Card card : game.getNotturn().getSide().getInHandCards()) {
            if (card.getPositionOnBoard() != null) {
                if (card.getPositionOnBoard().equals("weather")) {
                    game.getNotturn().getSide().getInHandCards().remove(card);
                    game.gameMenu.updateHandsNum();
                    break;
                }
            }
        }
        setLabel();
    }

    public void destroyCurrentWeather(MouseEvent mouseEvent) {
        game.gameMenu.previousWeather();
        GameMenu.pane.getChildren().remove(game.getCurrentWeather());
        game.setCurrentWeather(null);
        game.gameMenu.updateScores();
        setLabel();
    }
    public void destroySpellEnemy(MouseEvent mouseEvent) {
        for (Card card : game.getNotturn().getSide().getInHandCards()) {
            if (card.getCardType() != null) {
                if (card.getCardType().equals("Special")) {
                    game.getNotturn().getSide().getInHandCards().remove(card);
                    game.gameMenu.updateHandsNum();
                    break;
                }
            }
        }
        setLabel();
    }

    public void weatherHarmEnemy(MouseEvent mouseEvent) {
        game.getTurn().getSide().weatherSafe = true;
        setLabel();
    }
    private void setLabel () {
        label.setText("Done");
        label.setTextFill(Color.BLACK);
        label.setFont(font);
    }
    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        Pane pane = FXMLLoader.load(Objects.requireNonNull(CheatMenu.class.getResource("/FXML/CheatMenu.fxml")));
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
        stage.centerOnScreen();
    }
    public void setGame (Game game1) {
        game = game1;
    }
}

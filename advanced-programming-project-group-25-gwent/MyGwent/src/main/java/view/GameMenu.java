package view;

import model.Game;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.*;

import java.util.*;

public class GameMenu extends Application {
    public static Game game;
    Card dist;
    int round = 0;
    Random random = new Random();
    Label mylabel = new Label();
    Label enemyLabel = new Label();
    Button closed = new Button("Close");
    Button ranged = new Button("Range");
    Button sieged = new Button("Siege");
    Button button = new Button("Pass");
    Label label = new Label("opponent's turn");
    Label numberOfMyHand = new Label();
    boolean scoOnce = false;
    Label numberOfEnemyHand = new Label();
    Button cheatButton = new Button("cheat menu");
    boolean isAgileChoosed = false;
    boolean isDecoySelected = false;
    boolean imperialSelected = false;
    boolean destroyerSelected = false;;
    Font font = new Font(20);
    Color color = Color.WHITE;
    public static Stage stage1;
    public static Pane pane;
    private static Scene scene;
    public static boolean isPlayedOnce = false;

    public GameMenu(Game game1) {
        game = game1;
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage1) throws Exception {
        GameMenu.stage1 = stage1;
        stage1.centerOnScreen();
        if (!isPlayedOnce) {
            pane = new Pane();
            setsize(pane);
            pane.setBackground(new Background(createBackgroundImage()));
            scoiaAbility();
            createRubyImages();
            button.setLayoutX(170);
            button.setLayoutY(660);
            pane.getChildren().add(button);
            setCheatButton();
            setNumberOfCardsImage();
            setlabels(pane);
            setLabelOfNumbers();
            scene = new Scene(pane);
        }
        cheatButtonAction();
        buttonAction(pane);
        resetX();
        showInHandCards(pane);
        showTable(pane);
        if (!game.getTurn().getSide().skelligeSelect && round == 2) {
            skelligeAbility(game.getTurn());
        }
        cardSelect();
        leaderSelect();
        isPlayedOnce = true;
        stage1.setScene(scene);
        stage1.show();
    }

    private void setNumberOfCardsImage() {
        ImageView imageView = new ImageView(new Image (String.valueOf(GameMenu.class.getResource("/assets/cards.png"))));
        imageView.setFitWidth(25);
        imageView.setFitHeight(30);
        imageView.setX(55);
        imageView.setY(565);
        pane.getChildren().add(imageView);
        ImageView imageView1 = new ImageView(new Image(String.valueOf(GameMenu.class.getResource("/assets/cards.png"))));
        imageView1.setFitHeight(30);
        imageView1.setFitWidth(25);
        imageView1.setX(55);
        imageView1.setY(250);
        pane.getChildren().add(imageView1);
    }

    private void cheatButtonAction() {
        cheatButton.setOnAction(actionEvent -> {
            try {
                CheatMenu cheatMenu = new CheatMenu();
                cheatMenu.setGame(game);
                cheatMenu.start(new Stage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    private void setCheatButton() {
        pane.getChildren().add(cheatButton);
        cheatButton.setLayoutX(1100);
        cheatButton.setLayoutY(0);
    }

    private void scoiaAbility() {
        if (game.getNotturn().getDeck().getFaction().equals("Scoiatael") && !game.getTurn().getDeck().getFaction().equals("Scoiatael")) {
            if (!scoOnce) {
                scoOnce = true;
                changeTurn();
            }
        } else if (game.getNotturn().getDeck().getFaction().equals("Scoiatael") && game.getTurn().getDeck().getFaction().equals("Scoiatael")) {
            if (!scoOnce) {
                scoOnce = true;
                int i = random.nextInt(2);
                if (i == 1) {
                    changeTurn();
                }
            }
        }
    }

    private void skelligeAbility(User user) throws InterruptedException {
        if (round == 2) {
            if (user.getDeck().getFaction().equals("Skellige")) {
                if (user.getSide().getDiscardPile().size() >= 2) {
                    int i;
                    int a = 0;
                    while (true) {
                        i = random.nextInt(user.getSide().getDiscardPile().size());
                        String ability = user.getSide().getDiscardPile().get(i).getAbility();
                        if (ability == null || ability.equals("Medic") || ability.equals("Muster") || ability.equals("Tight Bond")) {
                            cardProgram(user.getSide().getDiscardPile().get(i));
                            game.getTurn().getSide().skelligeSelect = true;
                            user.getSide().getDiscardPile().remove(user.getSide().getDiscardPile().get(i));
                            break;
                        }
                        a++;
                        if (a > 30) {
                            break;
                        }
                    }
                    int j;
                    a = 0;
                    while (true) {
                        j = random.nextInt(user.getSide().getDiscardPile().size());
                        String ability = user.getSide().getDiscardPile().get(j).getAbility();
                        if (ability == null || ability.equals("Medic") || ability.equals("Muster") || ability.equals("Tight Bond")) {
                            cardProgram(user.getSide().getDiscardPile().get(j));
                            game.getTurn().getSide().skelligeSelect = true;
                            user.getSide().getDiscardPile().remove(user.getSide().getDiscardPile().get(j));
                            break;
                        }
                        a++;
                        if (a > 30) {
                            break;
                        }
                    }
                }
            }
        }
    }

    private void resetX() {
        game.getTurn().getSide().setInHandCardX(0);
        game.getTurn().getSide().setClosedX(390);
        game.getTurn().getSide().setRangedX(390);
        game.getTurn().getSide().setSiegeX(390);
        game.getNotturn().getSide().setClosedX(390);
        game.getNotturn().getSide().setRangedX(390);
        game.getNotturn().getSide().setSiegeX(390);
    }


    public void showTable(Pane pane) {
        if (!isPlayedOnce) {
            pane.getChildren().add(game.getTurn().getSide().getLeader());
            pane.getChildren().add(game.getNotturn().getSide().getLeader());
        }
        leaderSet(game.getTurn().getSide().getLeader());
        enemyLeaderSet(game.getNotturn().getSide().getLeader());
        enemySpellSet();
        mySpellSet();
        setRubies();
        for (int i = 0; i < game.getTurn().getSide().getFirstRow().size(); i++) {
            Card card = game.getTurn().getSide().getFirstRow().get(i);
            card.setX(390 + 90 * i);
            card.setY(432);
            game.getTurn().getSide().setClosedX(game.getTurn().getSide().getClosedX() + 90);
        }
        for (int i = 0; i < game.getTurn().getSide().getSecondRow().size(); i++) {
            Card card = game.getTurn().getSide().getSecondRow().get(i);
            card.setX(390 + 90 * i);
            card.setY(568);
            game.getTurn().getSide().setRangedX(game.getTurn().getSide().getRangedX() + 90);
        }
        for (int i = 0; i < game.getTurn().getSide().getThirdRow().size(); i++) {
            Card card = game.getTurn().getSide().getThirdRow().get(i);
            card.setX(390 + 90 * i);
            card.setY(704);
            game.getTurn().getSide().setSiegeX(game.getTurn().getSide().getSiegeX() + 90);
        }
        for (int i = 0; i < game.getNotturn().getSide().getFirstRow().size(); i++) {
            Card card = game.getNotturn().getSide().getFirstRow().get(i);
            card.setX(390 + 90 * i);
            card.setY(290);
            game.getNotturn().getSide().setClosedX(game.getNotturn().getSide().getClosedX() + 90);
        }
        for (int i = 0; i < game.getNotturn().getSide().getSecondRow().size(); i++) {
            Card card = game.getNotturn().getSide().getSecondRow().get(i);
            card.setX(390 + 90 * i);
            card.setY(154);
            game.getNotturn().getSide().setRangedX(game.getNotturn().getSide().getRangedX() + 90);
        }
        for (int i = 0; i < game.getNotturn().getSide().getThirdRow().size(); i++) {
            Card card = game.getNotturn().getSide().getThirdRow().get(i);
            card.setX(390 + 90 * i);
            card.setY(18);
            game.getNotturn().getSide().setSiegeX(game.getNotturn().getSide().getSiegeX() + 90);
        }
        for (Card card : game.getTurn().getSide().getDiscardPile()) {
            card.setX(1065);
            card.setY(687);
        }

        for (Card card : game.getNotturn().getSide().getDiscardPile()) {
            card.setX(1065);
            card.setY(35);
        }
        updateScores();
        updateHandsNum();
    }

    private void enemySpellSet() {
        if (game.getTurn().getSide().getFirstRowCommanderHorn() != null){
            game.getTurn().getSide().getFirstRowCommanderHorn().setX(288);
            game.getTurn().getSide().getFirstRowCommanderHorn().setY(432);
        }
        if (game.getTurn().getSide().getSecondRowCommanderHorn() != null) {
            game.getTurn().getSide().getSecondRowCommanderHorn().setX(288);
            game.getTurn().getSide().getSecondRowCommanderHorn().setY(568);
        }
        if (game.getTurn().getSide().getThirdRowCommanderHorn() != null) {
            game.getTurn().getSide().getThirdRowCommanderHorn().setX(288);
            game.getTurn().getSide().getThirdRowCommanderHorn().setY(704);
        }
    }

    private void mySpellSet() {
        if (game.getNotturn().getSide().getFirstRowCommanderHorn() != null){
            game.getNotturn().getSide().getFirstRowCommanderHorn().setX(288);
            game.getNotturn().getSide().getFirstRowCommanderHorn().setY(290);
        }
        if (game.getNotturn().getSide().getSecondRowCommanderHorn() != null) {
            game.getNotturn().getSide().getSecondRowCommanderHorn().setX(288);
            game.getNotturn().getSide().getSecondRowCommanderHorn().setY(154);
        }
        if (game.getNotturn().getSide().getThirdRowCommanderHorn() != null) {
            game.getNotturn().getSide().getThirdRowCommanderHorn().setX(288);
            game.getNotturn().getSide().getThirdRowCommanderHorn().setY(18);
        }
    }

    private void decoyCommons (Card card , Card card1) {
        double rowX = card.getX();
        card.setX(card1.getX());
        card.setY(card1.getY());
        game.getTurn().getSide().getInHandCards().remove(card);
        game.getTurn().getSide().getInHandCards().add(card1);
        card1.setX(rowX);
        card1.setY(870);
        updateScores();
        updateHandsNum();
    }
    private void leaderSelect() {
        Card card = game.getTurn().getSide().getCurrentSavedDeckOut().getLeader();
        card.setOnMouseClicked(mouseEvent -> {
            conditionremoval(pane, closed, ranged, sieged);
            if (!game.getTurn().getSide().isLeaderUsed()) {
                switch (card.getCardName()) {
                    case "The Steel-forged":
                        game.setCurrentWeather(null);
                        pane.getChildren().remove(game.getCurrentWeather());
                        updateScores();
                        break;
                    case "King of Temeria":
                        if (game.getTurn().getSide().getThirdRowCommanderHorn() == null) {
                            for (Card card1 : game.getTurn().getSide().getThirdRow()) {
                                if (!card1.isItHero()) {
                                    card1.setPower(card1.getPower());
                                }
                            }
                        }
                        if (game.getNotturn().getSide().getThirdRowCommanderHorn() == null) {
                            for (Card card1 : game.getNotturn().getSide().getThirdRow()) {
                                if (!card1.isItHero()) {
                                    card1.setPower(card1.getPower());
                                }
                            }
                        }
                        updateScores();
                        break;
                    case "Lord Commander of the North":
                        boolean upToTen = true;
                        for (Card card1 : game.getNotturn().getSide().getThirdRow()) {
                            if (card1.getPower() < 10) {
                                upToTen = false;
                                break;
                            }
                        }
                        if (upToTen && !game.getNotturn().getSide().getThirdRow().isEmpty()) {
                            Card card1 = game.getNotturn().getSide().getThirdRow().get(0);
                            if (card1 != null) {
                                for (Card card2 : game.getNotturn().getSide().getThirdRow()) {
                                    if (card2.getPower() > card1.getPower()) {
                                        card1 = card2;
                                    }
                                }
                                game.getNotturn().getSide().getThirdRow().remove(card1);
                                game.getNotturn().getSide().getDiscardPile().add(card1);
                                card1.setX(1065);
                                card1.setY(35);
                            }
                        }
                        updateScores();
                        break;
                    case "Son of Medell":
                        boolean upToTen1 = true;
                        for (Card card1 : game.getNotturn().getSide().getSecondRow()) {
                            if (card1.getPower() < 10) {
                                upToTen1 = false;
                                break;
                            }
                        }
                        if (upToTen1 && !game.getNotturn().getSide().getSecondRow().isEmpty()) {
                            Card card1 = game.getNotturn().getSide().getSecondRow().get(0);
                            if (card1 != null) {
                                for (Card card2 : game.getNotturn().getSide().getSecondRow()) {
                                    if (card2.getPower() > card1.getPower()) {
                                        card1 = card2;
                                    }
                                }
                                game.getNotturn().getSide().getSecondRow().remove(card1);
                                game.getNotturn().getSide().getDiscardPile().add(card1);
                                card1.setX(1065);
                                card1.setY(35);
                            }
                        }
                        updateScores();
                        break;
                    case "The White Flame":
                        for (Card card1 : game.getNotturn().getSide().getInHandCards()) {
                            if (card1.getCardName().equals("Torrential Rain")) {
                                game.getNotturn().getSide().getInHandCards().remove(card1);
                                weatherSet(card1);
                                game.setCurrentWeather(card1);
                                fogAction();
                                break;
                            }
                        }
                        updateScores();
                        break;
                    case "Invader of the North":
                        if (!game.getNotturn().getSide().getDiscardPile().isEmpty()) {
                            Card card1 = game.getNotturn().getSide().getDiscardPile().get(random.nextInt(game.getNotturn().getSide().getDiscardPile().size()));
                            game.getNotturn().getSide().getDiscardPile().remove(card1);
                            handSetForMe(card1);
                            updateScores();
                        }
                        if (!game.getTurn().getSide().getDiscardPile().isEmpty()) {
                            Card card2 = game.getTurn().getSide().getDiscardPile().get(random.nextInt(game.getTurn().getSide().getDiscardPile().size() - 1));
                            game.getTurn().getSide().getDiscardPile().remove(card2);
                            handSetForMe(card2);
                            updateScores();
                        }
                        break;
                    case "Bringer of death":
                        if (game.getTurn().getSide().getFirstRowCommanderHorn() == null) {
                            for (Card card3 : game.getTurn().getSide().getFirstRow()) {
                                if (!card3.isItHero()) {
                                    card3.setPower(card3.getPower());
                                }
                            }
                        }
                        if (game.getNotturn().getSide().getFirstRowCommanderHorn() == null) {
                            for (Card card1 : game.getNotturn().getSide().getFirstRow()) {
                                if (!card1.isItHero()) {
                                    card1.setPower(card1.getPower());
                                }
                            }
                        }
                        updateScores();
                        break;
                    case "King of the wild Hunt":
//                        while (game.getTurn().getSide().getDiscardPile().get(random.nextInt(game.getTurn().getSide().getDiscardPile().size())).isItHero()) {
//                            Card card3 = game.getTurn().getSide().getDiscardPile().get(random.nextInt(game.getTurn().getSide().getDiscardPile().size() - 1));
//                            handSetForMe(card3);
//                            pane.getChildren().add(card3);
//                            game.getTurn().getSide().getDiscardPile().remove(card3);
//                        }
                        for (Card card1 : game.getTurn().getSide().getDiscardPile()) {
                            if (!card1.isItHero()) {
                                handSetForMe(card1);
                                game.getTurn().getSide().getDiscardPile().remove(card1);
                                break;
                            }
                        }
                        updateScores();
                        break;
                    case "The Beautiful":
                        if (game.getTurn().getSide().getSecondRowCommanderHorn() == null) {
                            for (Card card3 : game.getTurn().getSide().getSecondRow()) {
                                if (!card3.isItHero()) {
                                    card3.setPower(card3.getPower());
                                }
                            }
                        }
                        if (game.getNotturn().getSide().getSecondRowCommanderHorn() == null) {
                            for (Card card3 : game.getNotturn().getSide().getSecondRow()) {
                                if (!card3.isItHero()) {
                                    card3.setPower(card3.getPower());
                                }
                            }
                        }
                        updateScores();
                        break;
                    case "Daisy of the Valley":
                        if (!game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().isEmpty()) {
                            Card card3 = game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().get(random.nextInt(game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().size()));
                            handSetForMe(card3);
                            pane.getChildren().add(card3);
                            game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().remove(card3);
                        }
                        updateScores();
                        break;
                    case "Pureblood Elf":
                        for (Card card4 : game.getTurn().getSide().getCurrentSavedDeckOut().getDeck()) {
                            if (card4.getCardName().equals("Biting Frost")) {
                                bitingFrost();
                                weatherSet(card4);
                                game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().remove(card4);
                                pane.getChildren().add(card4);
                                break;
                            }
                        }
                        updateScores();
                        break;
                    case "King Bran":
                        updateScores();
                        break;
                    case "Crach an Craite":
                        Collections.shuffle(game.getTurn().getSide().getDiscardPile());
                        break;
                    case "Emperor of Nilfgaard" :
                        game.getNotturn().getSide().setLeaderUsed(true);
                        break;
                    case "His Imperial Majesty" :
                        ImperialMenu leaderActionMenu = new ImperialMenu();
                        leaderActionMenu.setGameMenu(this);
                        imperialSelected = true;
                        try {
                            leaderActionMenu.start(new Stage());
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                        break;
                    case "Destroyer of Worlds" :
                        destroyerSelected = true;
                        ArrayList<Card> removesCard = new ArrayList<>();
                        for (Card card1 : game.getTurn().getSide().getInHandCards()) {
                            card1.setOnMouseClicked(mouseEvent1 -> {
                                removesCard.add(card1);
                                if (removesCard.size() == 2) {
                                    game.getTurn().getSide().getInHandCards().removeAll(removesCard);
                                    for (Card card2 : removesCard) {
                                        game.getTurn().getSide().getDiscardPile().add(card2);
                                        card2.setX(1065);
                                        card2.setY(688);
                                    }
                                    DestroyerMenu destroyerMenu = new DestroyerMenu();
                                    destroyerMenu.setGameMenu(this);
                                    try {
                                        destroyerMenu.start(new Stage());
                                    } catch (Exception e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                            });
                        }
                        break;
                    case "Commander of the Red Riders" :
                        for (Card card1 : game.getTurn().getSide().getInHandCards()) {
                            if (card1.getPositionOnBoard() != null) {
                                if (card1.getPositionOnBoard().equals("weather")) {
                                    weatherConditions(card1);
                                    break;
                                }
                            }
                        }
                        break;
                    case "The Treacherous" :
                        for (int i = 0; i < game.getTurn().getSide().getFirstRow().size(); i++) {
                            Card card1 = game.getTurn().getSide().getFirstRow().get(i);
                            spiesCommon(card1);
                        }
                        for (int i = 0; i < game.getTurn().getSide().getSecondRow().size(); i++) {
                            Card card1 = game.getTurn().getSide().getSecondRow().get(i);
                            spiesCommon(card1);
                        }
                        for (int i = 0; i < game.getTurn().getSide().getThirdRow().size(); i++) {
                            Card card1 = game.getTurn().getSide().getThirdRow().get(i);
                            spiesCommon(card1);
                        }
                        for (int i = 0; i < game.getNotturn().getSide().getFirstRow().size(); i++) {
                            Card card1 = game.getNotturn().getSide().getFirstRow().get(i);
                            spiesCommon(card1);
                        }
                        for (int i = 0; i < game.getNotturn().getSide().getSecondRow().size(); i++) {
                            Card card1 = game.getNotturn().getSide().getSecondRow().get(i);
                            spiesCommon(card1);
                        }
                        for (int i = 0; i < game.getNotturn().getSide().getThirdRow().size(); i++) {
                            Card card1 = game.getNotturn().getSide().getThirdRow().get(i);
                            spiesCommon(card1);
                        }
                        for (Card card1 : game.getTurn().getSide().getInHandCards()) {
                            spiesCommon(card1);
                        }
                        for (Card card1 : game.getNotturn().getSide().getInHandCards()){
                            spiesCommon(card1);
                        }
                        break;
                    case "The Siegemaster" :
                        for (Card card4 : game.getTurn().getSide().getCurrentSavedDeckOut().getDeck()) {
                            if (card4.getCardName().equals("Impenetrable fog")) {
                                fogAction();
                                weatherSet(card4);
                                game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().remove(card4);
                                pane.getChildren().add(card4);
                                break;
                            }
                        }
                        break;
                    case "Queen of Dol Blathanna" :
                        boolean upToTen2 = true;
                        for (Card card1 : game.getNotturn().getSide().getFirstRow()) {
                            if (card1.getPower() < 10) {
                                upToTen2 = false;
                                break;
                            }
                        }
                        if (upToTen2) {
                            Card card1 = game.getNotturn().getSide().getFirstRow().get(0);
                            if (card1 != null) {
                                for (Card card2 : game.getNotturn().getSide().getFirstRow()) {
                                    if (card2.getPower() > card1.getPower()) {
                                        card1 = card2;
                                    }
                                }
                                game.getNotturn().getSide().getFirstRow().remove(card1);
                                game.getNotturn().getSide().getDiscardPile().add(card1);
                                card1.setX(1065);
                                card1.setY(35);
                            }
                        }
                        updateScores();
                        break;
                    case "The Relentless" :
                        imperialSelected = true;
                        Relentless relentless = new Relentless(this);
                        try {
                            relentless.start(new Stage());
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                        break;
                }
                updateHandsNum();
                game.getTurn().getSide().setLeaderUsed(true);
            }
            try {
                if (!imperialSelected && !destroyerSelected) {
                    cardProgramLastPart();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }
    private void spiesCommon (Card card1) {
        if (card1.getAbility() != null) {
            if (card1.getAbility().equals("Spy")) {
                card1.setPower(card1.getPower());
            }
        }
    }
    public void cardSelect() {
        for (Card card : new ArrayList<>(game.getTurn().getSide().getInHandCards())) {
            card.setOnMouseClicked(mouseEvent -> {
                try {
                    cardProgram(card);
                    if (!isAgileChoosed && !isDecoySelected) {
                        cardProgramLastPart();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

    private void cardProgram(Card card) throws InterruptedException {
        conditionremoval(pane, closed, ranged, sieged);
        if (card.getCardName().equals("Mardoeme")) {
            isAgileChoosed = true;
            createCommanderButton(pane);
            mardoemeAction(card);
            updateHandsNum();
        }
        else if (card.getCardName().equals("Decoy")) {
            isDecoySelected = true;
            for (Card card1 : new ArrayList<>(game.getTurn().getSide().getFirstRow())) {
                card1.setOnMouseClicked(mouseEvent -> {
                    isDecoySelected = false;
                    game.getTurn().getSide().getFirstRow().add(card);
                    game.getTurn().getSide().getFirstRow().remove(card1);
                    decoyCommons(card , card1);
                    updateScores();
                    try {
                        cardProgramLastPart();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
                updateHandsNum();
            }
            for (Card card1 : new ArrayList<>(game.getTurn().getSide().getSecondRow())) {
                card1.setOnMouseClicked(mouseEvent -> {
                    isDecoySelected = false;
                    game.getTurn().getSide().getSecondRow().add(card);
                    game.getTurn().getSide().getSecondRow().remove(card1);
                    decoyCommons(card , card1);
                    updateScores();
                    try {
                        cardProgramLastPart();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
                updateHandsNum();
            }
            for (Card card1 : new ArrayList<>(game.getTurn().getSide().getThirdRow())) {
                card1.setOnMouseClicked(mouseEvent -> {
                    isDecoySelected = false;
                    game.getTurn().getSide().getThirdRow().add(card);
                    game.getTurn().getSide().getThirdRow().remove(card1);
                    decoyCommons(card , card1);
                    updateScores();
                    try {
                        cardProgramLastPart();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
                updateHandsNum();
            }
        }
        else {
            switch (card.getPositionOnBoard()) {
                case "weather":
                    isAgileChoosed = false;
                    weatherConditions(card);
                    updateHandsNum();
                    break;
                case "Closed":
                    isAgileChoosed = false;
                    allClosedConditions(card);
                    updateHandsNum();
                    break;

                case "Ranged":
                    isAgileChoosed = false;
                    allRangedConditions(card);
                    updateHandsNum();
                    break;


                case "Agile":
                    isAgileChoosed = true;
                    createAgileButton(pane, card);
                    updateHandsNum();
                    break;


                case "Siege":
                    isAgileChoosed = false;
                    allSiegeConditions(card);
                    updateHandsNum();
                    break;
            }
        }
    }

    public void cardProgramLastPart() throws InterruptedException {
        if (!game.getNotturn().getSide().getIsPassed()) {
            if (!game.notChangeTurn) {
                changeTurn();
                startGame();
            }
            game.notChangeTurn = false;
        }
        else {
            cardSelect();
            leaderSelect();
        }
    }
    private void weatherConditions (Card card) {
        weatherSet(card);
        game.getTurn().getSide().getInHandCards().remove(card);
        updateHandsNum();
        previousWeather();
        switch (card.getCardName()) {
            case "Biting Frost":
                bitingFrost();
                updateScores();
                break;
            case "Impenetrable fog":
                fogAction();
                updateScores();
                break;
            case "Torrential Rain":
                torentialRain();
                updateScores();
                break;
        }
        game.setCurrentWeather(card);
    }
    public void previousWeather () {
        if (game.getCurrentWeather() != null) {
            switch (game.getCurrentWeather().getCardName()) {
                case "Biting Frost":
                    for (Card card : game.getTurn().getSide().getFirstRow()) {
                        if (!card.isItHero()) {
                            card.setConstPower(card.getPowercopy());
                        }
                    }
                    for (Card card : game.getNotturn().getSide().getFirstRow()) {
                        if (!card.isItHero()) {
                            card.setConstPower(card.getPowercopy());
                        }
                    }
                    break;
                case "Impenetrable fog":
                    for (Card card : game.getTurn().getSide().getSecondRow()) {
                        if (!card.isItHero()) {
                            card.setConstPower(card.getPowercopy());
                        }
                    }
                    for (Card card : game.getNotturn().getSide().getSecondRow()) {
                        if (!card.isItHero()) {
                            card.setConstPower(card.getPowercopy());
                        }
                    }
                    break;
                case "Torrential Rain":
                    for (Card card : game.getTurn().getSide().getThirdRow()) {
                        if (!card.isItHero()) {
                            card.setConstPower(card.getPowercopy());
                        }
                    }
                    for (Card card : game.getNotturn().getSide().getThirdRow()) {
                        if (!card.isItHero()) {
                            card.setConstPower(card.getPowercopy());
                        }
                    }
                    break;
            }
        }
    }
    private void allSiegeConditions(Card card) {
        conditionremoval(pane, closed, ranged, sieged);
        if (card.getAbility() == null) {
            cardGoesToSiege(card);
        } else {
            if (card.getAbility().equals("Spy")) {
                game.getNotturn().getSide().getThirdRow().add(card);
                game.getTurn().getSide().getInHandCards().remove(card);
                card.setX(game.getNotturn().getSide().getSiegeX());
                game.getNotturn().getSide().setSiegeX(game.getTurn().getSide().getSiegeX() + 90);
                card.setY(18);
                spyProgress();
                updateScores();
            }
            switch (card.getAbility()) {
                case "Mardroeme" :
                    mardoemeEffect(game.getTurn().getSide().getThirdRow());
                    cardGoesToSiege(card);
                    break;
                case "Medic":
                    cardGoesToSiege(card);
                    medicAction();
                    updateScores();
                    break;
                case "Morale Boost":
                    moraleBoostAction(card.getPositionOnBoard());
                    cardGoesToSiege(card);
                    updateScores();
                    break;
                case "Commander's Horn":
                    commanderProgress("third");
                    cardGoesToSiege(card);
                    break;
                case "Muster":
                    for (Card card1 : new ArrayList<>(game.getTurn().getSide().getInHandCards())) {
                        if (card1.getCardName().equals(card.getCardName())) {
                            cardGoesToSiege(card1);
                        }
                    }
                    for (Card card1 : new ArrayList<>(game.getTurn().getSide().getCurrentSavedDeckOut().getDeck())) {
                        if (card1.getCardName().equals(card.getCardName())) {
                            card1.setX(game.getTurn().getSide().getSiegeX());
                            card1.setY(704);
                            pane.getChildren().add(card1);
                            game.getTurn().getSide().setSiegeX(game.getTurn().getSide().getSiegeX() + 90);
                            game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().remove(card1);
                            game.getTurn().getSide().getThirdRow().add(card1);
                        }
                    }
                    updateScores();
                    break;
                case "Tight Bond":
                    for (Card card1 : game.getTurn().getSide().getThirdRow()) {
                        if (card1.getAbility() != null) {
                            if (card1.getAbility().equals("Tight Bond")) {
                                card.setPower(card1.getPower());
                                break;
                            }
                        }
                    }
                    for (Card card1 : game.getTurn().getSide().getThirdRow()) {
                        if (card1.getAbility() != null) {
                            if (card1.getAbility().equals("Tight Bond")) {
                                card1.setConstPower(card.getPower());
                            }
                        }
                    }
                    cardGoesToSiege(card);
                    updateScores();
                    break;
                case "Scorch":
                    scorchAction();
                    cardGoesToSiege(card);
                    updateScores();
                    break;
                case "Transformers":
                    cardGoesToSiege(card);
                    break;
                case "Berserker" :
                    cardGoesToSiege(card);
                    if (game.getTurn().getSide().getThirdRowCommanderHorn() != null && game.getTurn().getSide().getThirdRowCommanderHorn().getCardName().equals("Mardoeme")) {
                        ber(game.getTurn().getSide().getThirdRow() , card);
                    }
                    for (Card card1 : game.getTurn().getSide().getThirdRow()) {
                        if (card1.getAbility() != null) {
                            if (card1.getAbility().equals("Mardroeme")) {
                                ber(game.getTurn().getSide().getThirdRow(), card);
                                break;
                            }
                        }
                    }
                    break;
                case "Young Berserker" :
                    cardGoesToSiege(card);
                    if (game.getTurn().getSide().getThirdRowCommanderHorn() != null && game.getTurn().getSide().getThirdRowCommanderHorn().getCardName().equals("Mardoeme")) {
                        youngBer(game.getTurn().getSide().getThirdRow() , card);
                    }
                    else {
                        for (Card card1 : game.getTurn().getSide().getThirdRow()) {
                            if (card1.getAbility() != null) {
                                if (card1.getAbility().equals("Mardroeme")) {
                                    youngBer(game.getTurn().getSide().getThirdRow(), card);
                                    break;
                                }
                            }
                        }
                    }
                    break;
            }
        }
        for (Card card1 : game.getTurn().getSide().getThirdRow()) {
            if (card1.getAbility() != null) {
                if (card1.getAbility().equals("Commander's Horn") && card.getAbility().equals("Commander's Horn")) {
                    if (!card.isItHero()) {
                        card.setPower(card1.getPower());
                        break;
                    }
                }
            }
        }
        if (game.getCurrentWeather() != null) {
            if (game.getCurrentWeather().getCardName().equals("Torrential Rain") && !card.isItHero() && !game.getTurn().getSide().weatherSafe) {
                card.setConstPower(1);
                updateScores();
            }
        }
        updateScores();
    }
    public void mardoemeEffect (ArrayList<Card> arrayList) {
        for (Card card1 : new ArrayList<>(arrayList)) {
            if (card1.getCardName().equals("Berserker")) {
                arrayList.remove(card1);
                Card card2 = new SkelligeUnitCard("Vidkaarl");
                card2.setX(card1.getX());
                card2.setY(card1.getY());
                pane.getChildren().add(card2);
                pane.getChildren().remove(card1);
                arrayList.add(card2);
            }
            else if (card1.getCardName().equals("Young Berserker")) {
                arrayList.remove(card1);
                Card card2 = new SkelligeUnitCard("Young Vidkaarl");
                card2.setX(card1.getX());
                card2.setY(card1.getY());
                pane.getChildren().add(card2);
                pane.getChildren().remove(card1);
                arrayList.add(card2);
            }
        }
    }
    public void ber (ArrayList<Card> arrayList, Card card) {
        arrayList.remove(card);
        Card card2 = new SkelligeUnitCard("Vidkaarl");
        card2.setX(card.getX());
        card2.setY(card.getY());
        pane.getChildren().add(card2);
        pane.getChildren().remove(card);
        arrayList.add(card2);
    }
    public void youngBer (ArrayList<Card> arrayList , Card card) {
        arrayList.remove(card);
        Card card2 = new SkelligeUnitCard("Young Vidkaarl");
        card2.setX(card.getX());
        card2.setY(card.getY());
        pane.getChildren().add(card2);
        pane.getChildren().remove(card);
        arrayList.add(card2);
    }
    private void allClosedConditions(Card card) {
        conditionremoval(pane, closed, ranged, sieged);
        if (card.getAbility() == null) {
            cardGoesToClose(card);
        } else {
            if (card.getAbility().equals("Spy")) {
                game.getNotturn().getSide().getFirstRow().add(card);
                game.getTurn().getSide().getInHandCards().remove(card);
                card.setX(game.getNotturn().getSide().getClosedX());
                game.getNotturn().getSide().setClosedX(game.getTurn().getSide().getClosedX() + 90);
                card.setY(290);
                spyProgress();
                updateScores();
            }
            switch (card.getAbility()) {
                case "Mardoeme" :
                    mardoemeEffect(game.getTurn().getSide().getFirstRow());
                    cardGoesToClose(card);
                    break;
                case "Medic":
                    cardGoesToClose(card);
                    medicAction();
                    updateScores();
                    break;
                case "Morale Boost":
                    moraleBoostAction(card.getPositionOnBoard());
                    cardGoesToClose(card);
                    updateScores();
                    break;
                case "Commander's Horn":
                    commanderProgress("first");
                    cardGoesToClose(card);
                    updateScores();
                    break;
                case "Muster":
                    for (Card card1 : new ArrayList<>(game.getTurn().getSide().getInHandCards())) {
                        if (card1.getCardName().equals(card.getCardName())) {
                            cardGoesToClose(card1);
                        }
                    }
                    for (Card card1 : new ArrayList<>(game.getTurn().getSide().getCurrentSavedDeckOut().getDeck())) {
                        if (card1.getCardName().equals(card.getCardName())) {
                            card1.setX(game.getTurn().getSide().getClosedX());
                            card1.setY(432);
                            pane.getChildren().add(card1);
                            game.getTurn().getSide().setClosedX(game.getTurn().getSide().getClosedX() + 90);
                            game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().remove(card1);
                            game.getTurn().getSide().getFirstRow().add(card1);
                        }
                    }
                    updateScores();
                    break;
                case "Tight Bond":
                    for (Card card1 : game.getTurn().getSide().getFirstRow()) {
                        if (card1.getAbility() != null) {
                            if (card1.getAbility().equals("Tight Bond")) {
                                card.setPower(card1.getPower());
                                break;
                            }
                        }
                    }
                    for (Card card1 : game.getTurn().getSide().getFirstRow()) {
                        if (card1.getAbility() != null) {
                            if (card1.getAbility().equals("Tight Bond")) {
                                card1.setConstPower(card.getPower());
                            }
                        }
                    }
                    cardGoesToClose(card);
                    updateScores();
                    break;
                case "Scorch":
                    scorchAction();
                    cardGoesToClose(card);
                    updateScores();
                    break;
                case "Transformers":
                    cardGoesToClose(card);
                    break;
                case "Berserker" :
                    cardGoesToClose(card);
                    if (game.getTurn().getSide().getFirstRowCommanderHorn() != null && game.getTurn().getSide().getFirstRowCommanderHorn().getCardName().equals("Mardoeme")) {
                        ber(game.getTurn().getSide().getFirstRow() , card);
                    }
                    else {
                        for (Card card1 : game.getTurn().getSide().getFirstRow()) {
                            if (card1.getAbility() != null) {
                                if (card1.getAbility().equals("Mardroeme")) {
                                    ber(game.getTurn().getSide().getFirstRow(), card);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case "Young Berserker" :
                    cardGoesToClose(card);
                    if (game.getTurn().getSide().getFirstRowCommanderHorn() != null && game.getTurn().getSide().getFirstRowCommanderHorn().getCardName().equals("Mardoeme")) {
                        youngBer(game.getTurn().getSide().getFirstRow() , card);
                    }
                    else {
                        for (Card card1 : game.getTurn().getSide().getFirstRow()) {
                            if (card1.getAbility() != null) {
                                if (card1.getAbility().equals("Mardroeme")) {
                                    youngBer(game.getTurn().getSide().getFirstRow(), card);
                                    break;
                                }
                            }
                        }
                    }
                    break;
            }
        }
        for (Card card1 : game.getTurn().getSide().getFirstRow()) {
            if (card1.getAbility() != null) {
                if (card1.getAbility().equals("Commander's Horn")) {
                    if (!card.isItHero() && !card.getAbility().equals("Commander's Horn")) {
                        card.setPower(card1.getPower());
                        break;
                    }
                }
            }
        }
        if (game.getCurrentWeather() != null) {
            if (game.getCurrentWeather().getCardName().equals("Biting Frost") && !card.isItHero() && !game.getTurn().getSide().weatherSafe) {
                card.setConstPower(1);
                updateScores();
            }
        }
        updateScores();
    }

    private void allRangedConditions(Card card) {
        conditionremoval(pane, closed, ranged, sieged);
        if (card.getAbility() == null) {
            cardGoesToRange(card);
        } else {
            if (card.getAbility().equals("Spy")) {
                game.getNotturn().getSide().getSecondRow().add(card);
                game.getTurn().getSide().getInHandCards().remove(card);
                card.setX(game.getNotturn().getSide().getRangedX());
                game.getNotturn().getSide().setRangedX(game.getTurn().getSide().getRangedX() + 90);
                card.setY(154);
                spyProgress();
                updateScores();
            }
            switch (card.getAbility()) {
                case "Mardroeme" :
                    mardoemeEffect(game.getTurn().getSide().getSecondRow());
                    cardGoesToRange(card);
                    break;
                case "Medic":
                    cardGoesToRange(card);
                    medicAction();
                    updateScores();
                    break;
                case "Morale Boost":
                    moraleBoostAction(card.getPositionOnBoard());
                    cardGoesToRange(card);
                    break;
                case "Commander's Horn":
                    commanderProgress("second");
                    cardGoesToRange(card);
                    updateScores();
                    break;
                case "Muster":
                    for (Card card1 : new ArrayList<>(game.getTurn().getSide().getInHandCards())) {
                        if (card1.getCardName().equals(card.getCardName())) {
                            cardGoesToRange(card1);
                        }
                    }
                    for (Card card1 : new ArrayList<>(game.getTurn().getSide().getCurrentSavedDeckOut().getDeck())) {
                        if (card1.getCardName().equals(card.getCardName())) {
                            card1.setX(game.getTurn().getSide().getRangedX());
                            card1.setY(568);
                            pane.getChildren().add(card1);
                            game.getTurn().getSide().setRangedX(game.getTurn().getSide().getRangedX() + 90);
                            game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().remove(card1);
                            game.getTurn().getSide().getSecondRow().add(card1);
                        }
                    }
                    updateScores();
                    break;
                case "Tight Bond":
                    for (Card card1 : game.getTurn().getSide().getSecondRow()) {
                        if (card1.getAbility() != null) {
                            if (card1.getAbility().equals("Tight Bond")) {
                                card.setPower(card1.getPower());
                                break;
                            }
                        }
                    }
                    for (Card card1 : game.getTurn().getSide().getSecondRow()) {
                        if (card1.getAbility() != null) {
                            if (card1.getAbility().equals("Tight Bond")) {
                                card1.setConstPower(card.getPower());
                            }
                        }
                    }
                    cardGoesToRange(card);
                    updateScores();
                    break;
                case "Scorch":
                    scorchAction();
                    cardGoesToRange(card);
                    updateScores();
                    break;
                case "Transformers":
                    cardGoesToRange(card);
                    break;
                case "Berserker" :
                    cardGoesToRange(card);
                    if (game.getTurn().getSide().getSecondRowCommanderHorn() != null && game.getTurn().getSide().getSecondRowCommanderHorn().getCardName().equals("Mardoeme")) {
                        ber(game.getTurn().getSide().getSecondRow() , card);
                    }
                    else {
                        for (Card card1 : game.getTurn().getSide().getSecondRow()) {
                            if (card1.getAbility() != null) {
                                if (card1.getAbility().equals("Mardroeme")) {
                                    ber(game.getTurn().getSide().getSecondRow(), card);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case "Young Berserker" :
                    cardGoesToRange(card);
                    if (game.getTurn().getSide().getSecondRowCommanderHorn() != null && game.getTurn().getSide().getSecondRowCommanderHorn().getCardName().equals("Mardoeme")) {
                        youngBer(game.getTurn().getSide().getSecondRow() , card);
                    }
                    else {
                        for (Card card1 : game.getTurn().getSide().getSecondRow()) {
                            if (card1.getAbility() != null) {
                                if (card1.getAbility().equals("Mardroeme")) {
                                    youngBer(game.getTurn().getSide().getSecondRow(), card);
                                    break;
                                }
                            }
                        }
                    }
                    break;
            }
        }
        for (Card card1 : game.getTurn().getSide().getSecondRow()) {
            if (card1.getAbility() != null) {
                if (card1.getAbility().equals("Commander's Horn") && card.getAbility().equals("Commander's Horn")) {
                    if (!card.isItHero()) {
                        card.setPower(card1.getPower());
                        break;
                    }
                }
            }
        }
        if (game.getCurrentWeather() != null) {
            if (game.getCurrentWeather().getCardName().equals("Impenetrable fog") && !card.isItHero() && !game.getTurn().getSide().weatherSafe) {
                card.setConstPower(1);
                updateScores();
            }
        }
        updateScores();
    }

    private void fogAction() {
        if (!game.getTurn().getSide().weatherSafe) {
            for (Card card1 : game.getTurn().getSide().getSecondRow()) {
                conditionWeatherForTurn(card1);
            }
        }
        if (!game.getNotturn().getSide().weatherSafe) {
            for (Card card1 : game.getNotturn().getSide().getSecondRow()) {
                conditionWeatherForNotTurn(card1);
            }
        }
    }

    private void leaderSet(Card card) {
        card.setX(36);
        card.setY(677);
    }

    private void enemyLeaderSet(Card card) {
        card.setX(36);
        card.setY(45);
    }

    private void handSetForMe(Card card) {
//        adding card to hand
        game.getTurn().getSide().getInHandCards().add(card);
        card.setX(game.getTurn().getSide().getInHandCardX());
        card.setY(870);
        game.getTurn().getSide().setInHandCardX(game.getTurn().getSide().getInHandCardX() + 90);
    }

    private void weatherSet(Card card) {
        card.setX(80);
        card.setY(362);
    }

    private int getScoresOfMyRow() {
        int score = 0;
        for (Card card : game.getTurn().getSide().getFirstRow()) {
            score += card.getPower();
        }
        for (Card card : game.getTurn().getSide().getSecondRow()) {
            score += card.getPower();
        }
        for (Card card : game.getTurn().getSide().getThirdRow()) {
            score += card.getPower();
        }
        return score;
    }

    private int getScoresOfEnemyRow() {
        int scoremy = 0;
        for (Card card : game.getNotturn().getSide().getFirstRow()) {
            scoremy += card.getPower();
        }
        for (Card card : game.getNotturn().getSide().getSecondRow()) {
            scoremy += card.getPower();
        }
        for (Card card : game.getNotturn().getSide().getThirdRow()) {
            scoremy += card.getPower();
        }
        return scoremy;
    }

    private void conditionWeatherForTurn(Card card) {
        if (game.getTurn().getSide().getLeader().getCardName().equals("King Bran") && !game.getTurn().getSide().isLeaderUsed()) {
            if (card.getPower() % 2 == 1) {
                card.setPower(-(card.getPower() - 1) / 2);
            } else {
                card.setPower(-card.getPower() / 2);
            }
        } else {
            card.setConstPower(1);
        }
    }

    private void conditionWeatherForNotTurn(Card card) {
        if (!card.isItHero()) {
            if (game.getNotturn().getSide().getLeader().getCardName().equals("King Bran") && game.getTurn().getSide().isLeaderUsed()) {
                if (card.getPower() % 2 == 1) {
                    card.setPower(-(card.getPower() - 1) / 2);
                } else {
                    card.setPower(-card.getPower() / 2);
                }
            } else {
                card.setConstPower(1);
            }
        }
    }

    private void bitingFrost() {
        if (!game.getTurn().getSide().weatherSafe) {
            for (Card card1 : game.getTurn().getSide().getFirstRow()) {
                conditionWeatherForTurn(card1);
            }
        }
        if (!game.getNotturn().getSide().weatherSafe) {
            for (Card card1 : game.getNotturn().getSide().getFirstRow()) {
                conditionWeatherForNotTurn(card1);
            }
        }
    }
    private void torentialRain () {
        if (game.getTurn().getSide().weatherSafe) {
            for (Card card1 : game.getTurn().getSide().getThirdRow()) {
                conditionWeatherForTurn(card1);
            }
        }
        if (!game.getNotturn().getSide().weatherSafe) {
            for (Card card1 : game.getNotturn().getSide().getThirdRow()) {
                conditionWeatherForNotTurn(card1);
            }
        }
    }
    private void cardGoesToSiege(Card card) {
        card.setX(game.getTurn().getSide().getSiegeX());
        card.setY(704);
        game.getTurn().getSide().setSiegeX(game.getTurn().getSide().getSiegeX() + 90);
        game.getTurn().getSide().getThirdRow().add(card);
        game.getTurn().getSide().getInHandCards().remove(card);
        if (game.getCurrentWeather() != null) {
            if (game.getCurrentWeather().getCardName().equals("Torrential Rain")) {
                if (!card.isItHero()) {
                    card.setConstPower(1);
                }
            }
        }
        updateScores();
        updateHandsNum();
    }

    private void medicAction() {
        if (!game.getTurn().getSide().getDiscardPile().isEmpty()) {
            int i = random.nextInt(game.getTurn().getSide().getDiscardPile().size());
            Card revived = game.getTurn().getSide().getDiscardPile().get(i);
            revived.setX(game.getTurn().getSide().getInHandCardX());
            revived.setY(870);
            game.getTurn().getSide().setInHandCardX(game.getTurn().getSide().getInHandCardX() + 90);
            game.getTurn().getSide().getDiscardPile().remove(revived);
            game.getTurn().getSide().addToHand(revived);
        }
        updateHandsNum();
    }

    private void createCommanderButton(Pane pane) {
        closed.setLayoutX(20);
        ranged.setLayoutX(100);
        ranged.setLayoutY(810);
        closed.setLayoutY(810);
        sieged.setLayoutX(180);
        sieged.setLayoutY(810);
        pane.getChildren().add(closed);
        pane.getChildren().add(ranged);
        pane.getChildren().add(sieged);
    }

    private void moraleBoostAction(String place) {
        switch (place) {
            case "Closed":
                for (Card card1 : game.getTurn().getSide().getFirstRow()) {
                    if (!card1.isItHero()) {
                        card1.setPower(1);
//                        game.getTurn().getSide().setFirstRowPoints(1);
                    }
                }
                break;
            case "Ranged":
                for (Card card1 : game.getTurn().getSide().getSecondRow()) {
                    if (!card1.isItHero()) {
                        card1.setPower(1);
//                        game.getTurn().getSide().setSecondRowPoints(1);
                    }
                }
                break;
            case "Siege":
                for (Card card1 : game.getTurn().getSide().getThirdRow()) {
                    if (!card1.isItHero()) {
                        card1.setPower(1);
//                        game.getTurn().getSide().setThirdRowPoints(1);
                    }
                }
                break;
        }
    }

    public void updateScores() {
        setLabel(String.valueOf(getScoresOfMyRow()), String.valueOf(getScoresOfEnemyRow()));
    }

    private void getBiggestForScorch() {
        if (!game.getNotturn().getSide().getFirstRow().isEmpty()) {
            dist = game.getNotturn().getSide().getFirstRow().get(0);
            game.setHasTheBiggestCard(game.getNotturn());
            game.bigestRow = game.getNotturn().getSide().getFirstRow();
        } else if (!game.getNotturn().getSide().getSecondRow().isEmpty()) {
            dist = game.getNotturn().getSide().getSecondRow().get(0);
            game.setHasTheBiggestCard(game.getNotturn());
            game.bigestRow = game.getNotturn().getSide().getSecondRow();
        } else if (!game.getNotturn().getSide().getThirdRow().isEmpty()) {
            dist = game.getNotturn().getSide().getThirdRow().get(0);
            game.setHasTheBiggestCard(game.getNotturn());
            game.bigestRow = game.getNotturn().getSide().getThirdRow();
        } else if (!game.getTurn().getSide().getFirstRow().isEmpty()) {
            dist = game.getTurn().getSide().getFirstRow().get(0);
            game.setHasTheBiggestCard(game.getTurn());
            game.bigestRow = game.getTurn().getSide().getFirstRow();
        } else if (!game.getTurn().getSide().getSecondRow().isEmpty()) {
            dist = game.getTurn().getSide().getSecondRow().get(0);
            game.setHasTheBiggestCard(game.getTurn());
            game.bigestRow = game.getTurn().getSide().getSecondRow();
        } else if (!game.getTurn().getSide().getThirdRow().isEmpty()) {
            dist = game.getTurn().getSide().getThirdRow().get(0);
            game.setHasTheBiggestCard(game.getTurn());
            game.bigestRow = game.getTurn().getSide().getThirdRow();
        }
    }

    private void scorchAction() {
        getBiggestForScorch();
        for (Card card1 : game.getNotturn().getSide().getFirstRow()) {
            if (!card1.isItHero()) {
                if (card1.getPower() > dist.getPower()) {
                    dist = card1;
                    game.bigestRow = game.getNotturn().getSide().getFirstRow();
                    game.setHasTheBiggestCard(game.getNotturn());
                }
            }
        }
        for (Card card1 : game.getNotturn().getSide().getSecondRow()) {
            if (!card1.isItHero()) {
                if (card1.getPower() > dist.getPower()) {
                    dist = card1;
                    game.bigestRow = game.getNotturn().getSide().getSecondRow();
                    game.setHasTheBiggestCard(game.getNotturn());
                }
            }
        }
        for (Card card1 : game.getNotturn().getSide().getThirdRow()) {
            if (!card1.isItHero()) {
                if (card1.getPower() > dist.getPower()) {
                    dist = card1;
                    game.bigestRow = game.getNotturn().getSide().getThirdRow();
                    game.setHasTheBiggestCard(game.getNotturn());
                }
            }
        }
        for (Card card1 : game.getTurn().getSide().getFirstRow()) {
            if (!card1.isItHero()) {
                if (card1.getPower() > dist.getPower()) {
                    dist = card1;
                    game.bigestRow = game.getTurn().getSide().getFirstRow();
                    game.setHasTheBiggestCard(game.getTurn());
                }
            }
        }
        for (Card card1 : game.getTurn().getSide().getSecondRow()) {
            if (!card1.isItHero()) {
                if (card1.getPower() > dist.getPower()) {
                    dist = card1;
                    game.bigestRow = game.getTurn().getSide().getSecondRow();
                    game.setHasTheBiggestCard(game.getTurn());
                }
            }
        }
        for (Card card1 : game.getTurn().getSide().getThirdRow()) {
            if (!card1.isItHero()) {
                if (card1.getPower() > dist.getPower()) {
                    dist = card1;
                    game.bigestRow = game.getTurn().getSide().getThirdRow();
                    game.setHasTheBiggestCard(game.getTurn());
                }
            }
        }
        game.bigestRow.remove(dist);
        if (game.getHasTheBiggestCard().getUsername().equals(game.getTurn().getUsername())) {
            dist.setX(1065);
            dist.setY(687);
            game.getTurn().getSide().getDiscardPile().add(dist);
        } else {
            dist.setX(1065);
            dist.setY(35);
            game.getNotturn().getSide().getDiscardPile().add(dist);
        }
        updateScores();
        updateHandsNum();
    }
    private void mardoemeAction(Card card) {
        closed.setOnAction(actionEvent -> {
            game.getTurn().getSide().setFirstRowCommanderHorn(card);
            isAgileChoosed = false;
            card.setX(288);
            card.setY(432);
            for (Card card1 : new ArrayList<>(game.getTurn().getSide().getFirstRow())) {
                if (card1.getCardName().equals("Berserker")) {
                    game.getTurn().getSide().getFirstRow().remove(card1);
                    Card card2 = new SkelligeUnitCard("Vidkaarl");
                    card2.setX(card1.getX());
                    card2.setY(432);
                    pane.getChildren().add(card2);
                    pane.getChildren().remove(card1);
                    game.getTurn().getSide().getFirstRow().add(card2);
                }
                else if (card1.getCardName().equals("Young Berserker")) {
                    game.getTurn().getSide().getFirstRow().remove(card1);
                    Card card2 = new SkelligeUnitCard("Young Vidkaarl");
                    card2.setX(card1.getX());
                    card2.setY(432);
                    pane.getChildren().add(card2);
                    pane.getChildren().remove(card1);
                    game.getTurn().getSide().getFirstRow().add(card2);
                }
            }
            game.getTurn().getSide().getInHandCards().remove(card);
            updateScores();
            updateHandsNum();
            try {
                cardProgramLastPart();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        ranged.setOnAction(actionEvent -> {
            game.getTurn().getSide().setSecondRowCommanderHorn(card);
            isAgileChoosed = false;
            card.setY(568);
            card.setX(288);
            for (Card card1 : new ArrayList<>(game.getTurn().getSide().getSecondRow())) {
                if (card1.getCardName().equals("Berserker")) {
                    game.getTurn().getSide().getSecondRow().remove(card1);
                    Card card2 = new SkelligeUnitCard("Vidkaarl");
                    card2.setX(card1.getX());
                    card2.setY(568);
                    pane.getChildren().add(card2);
                    pane.getChildren().remove(card1);
                    game.getTurn().getSide().getSecondRow().add(card2);
                }
                else if (card1.getCardName().equals("Young Berserker")) {
                    game.getTurn().getSide().getSecondRow().remove(card1);
                    Card card2 = new SkelligeUnitCard("Young Vidkaarl");
                    card2.setX(card1.getX());
                    card2.setY(568);
                    pane.getChildren().add(card2);
                    pane.getChildren().remove(card1);
                    game.getTurn().getSide().getSecondRow().add(card2);
                }
            }
            game.getTurn().getSide().getInHandCards().remove(card);
            updateScores();
            updateHandsNum();
            try {
                cardProgramLastPart();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        sieged.setOnAction(actionEvent -> {
            game.getTurn().getSide().setThirdRowCommanderHorn(card);
            isAgileChoosed = false;
            card.setX(288);
            card.setY(704);
            for (Card card1 : new ArrayList<>(game.getTurn().getSide().getThirdRow())) {
                if (card1.getCardName().equals("Berserker")) {
                    game.getTurn().getSide().getThirdRow().remove(card1);
                    Card card2 = new SkelligeUnitCard("Vidkaarl");
                    card2.setX(card1.getX());
                    card2.setY(704);
                    pane.getChildren().add(card2);
                    pane.getChildren().remove(card1);
                    game.getTurn().getSide().getThirdRow().add(card2);
                }
                else if (card1.getCardName().equals("Young Berserker")) {
                    game.getTurn().getSide().getThirdRow().remove(card1);
                    Card card2 = new SkelligeUnitCard("Young Vidkaarl");
                    card2.setX(card1.getX());
                    card2.setY(704);
                    pane.getChildren().add(card2);
                    pane.getChildren().remove(card1);
                    game.getTurn().getSide().getThirdRow().add(card2);
                }
            }
            game.getTurn().getSide().getInHandCards().remove(card);
            updateScores();
            updateHandsNum();
            try {
                cardProgramLastPart();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    private void commanderProgress(String string) {
        boolean isCommander = false;
        switch (string) {
            case "first":
                for (Card card : game.getTurn().getSide().getFirstRow()) {
                    if (card.getAbility().equals("Commander's Horn")) {
                        isCommander = true;
                        break;
                    }
                }
                if (!isCommander) {
                    for (Card card : game.getTurn().getSide().getFirstRow()) {
                        if (!card.isItHero()) {
                            card.setPower(card.getPower());
                            updateScores();
                        }
                    }
                }
                break;
            case "second":
                for (Card card : game.getTurn().getSide().getSecondRow()) {
                    if (card.getAbility().equals("Commander's Horn")) {
                        isCommander = true;
                        break;
                    }
                }
                if (!isCommander) {
                    for (Card card : game.getTurn().getSide().getSecondRow()) {
                        if (!card.isItHero()) {
                            card.setPower(card.getPower());
                            updateScores();
                        }
                    }
                }
                break;
            case "third":
                for (Card card : game.getTurn().getSide().getFirstRow()) {
                    if (card.getAbility().equals("Commander's Horn")) {
                        isCommander = true;
                        break;
                    }
                }
                if (!isCommander) {
                    for (Card card : game.getTurn().getSide().getThirdRow()) {
                        if (!card.isItHero()) {
                            card.setPower(card.getPower());
                            updateScores();
                        }
                    }
                }
                break;
        }
    }

    private void spyProgress() {
        if (!game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().isEmpty()) {
            int i = random.nextInt(game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().size());
            Card card = game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().get(i);
            game.getTurn().getSide().setCurrentSavedDeckOut(card);
            card.setX(game.getTurn().getSide().getInHandCardX());
            card.setY(870);
            game.getTurn().getSide().addToHand(card);
            game.getTurn().getSide().setInHandCardX(game.getTurn().getSide().getInHandCardX() + 90);
        }
        if (!game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().isEmpty()) {
            int j = random.nextInt(game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().size());
            Card card1 = game.getTurn().getSide().getCurrentSavedDeckOut().getDeck().get(j);
            game.getTurn().getSide().setCurrentSavedDeckOut(card1);
            game.getTurn().getSide().addToHand(card1);
            card1.setX(game.getTurn().getSide().getInHandCardX());
            card1.setY(870);
            game.getTurn().getSide().setInHandCardX(game.getTurn().getSide().getInHandCardX() + 90);
        }
        updateHandsNum();
    }


    private void createAgileButton(Pane pane, Card card) {
        closed.setLayoutX(20);
        ranged.setLayoutX(120);
        ranged.setLayoutY(810);
        closed.setLayoutY(810);
        pane.getChildren().add(closed);
        pane.getChildren().add(ranged);
        closed.setOnAction(actionEvent -> {
            try {
                isAgileChoosed = false;
                conditionremoval(pane, closed, ranged, sieged);
                card.setPositionOnBoard("Closed");
                allClosedConditions(card);
                cardProgramLastPart();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            updateHandsNum();
        });
        ranged.setOnAction(actionEvent -> {
            try {
                isAgileChoosed = false;
                conditionremoval(pane, closed, ranged, sieged);
                card.setPositionOnBoard("Ranged");
                allRangedConditions(card);
                cardProgramLastPart();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            updateHandsNum();
        });
    }

    private void cardGoesToClose(Card card) {
        card.setX(game.getTurn().getSide().getClosedX());
        card.setY(432);
        game.getTurn().getSide().setClosedX(game.getTurn().getSide().getClosedX() + 90);
        game.getTurn().getSide().getFirstRow().add(card);
        game.getTurn().getSide().getInHandCards().remove(card);
        if (game.getCurrentWeather() != null) {
            if (game.getCurrentWeather().getCardName().equals("Biting Frost")) {
                if (!card.isItHero()) {
                    card.setConstPower(1);
                }
            }
        }
        updateScores();
        updateHandsNum();
    }

    private void cardGoesToRange(Card card) {
        card.setX(game.getTurn().getSide().getRangedX());
        card.setY(568);
        game.getTurn().getSide().setRangedX(game.getTurn().getSide().getRangedX() + 90);
        game.getTurn().getSide().getSecondRow().add(card);
        game.getTurn().getSide().getInHandCards().remove(card);
        if (game.getCurrentWeather() != null) {
            if (game.getCurrentWeather().getCardName().equals("Impenetrable fog")) {
                if (!card.isItHero()) {
                    card.setConstPower(1);
                }
            }
        }
        updateScores();
        updateHandsNum();
    }

    public void showInHandCards(Pane pane) {
        for (Card card : game.getTurn().getSide().getInHandCards()) {
            if (!pane.getChildren().contains(card)) {
                pane.getChildren().add(card);
                card.setX(game.getTurn().getSide().getInHandCardX());
                card.setY(870);
                game.getTurn().getSide().setInHandCardX(game.getTurn().getSide().getInHandCardX() + 90);
            }
        }
    }


    private void buttonAction(Pane pane) {
        button.setOnAction(actionEvent -> {
            if (game.getNotturn().getSide().getIsPassed()) {
                game.getNotturn().getSide().setPassed(false);
                try {
                    if (game.getTurn().getDeck().getFaction().equals("Monsters")) {
                        Faction.setMonsterUnits();
                        String string3 = Faction.monsterUnits.get(random.nextInt(Faction.monsterUnits.size()));
                        MonstersUnitCard card3 = new MonstersUnitCard(string3);
                        game.getTurn().getSide().getInHandCards().add(card3);
                        updateHandsNum();
                    }
                    winingCheck();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            else {
                game.getTurn().getSide().setPassed(true);
                changeTurn();
                try {
                    startGame();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    private BackgroundImage createBackgroundImage() {
        Image image = new Image(Objects.requireNonNull(GameMenu.class.getResource("/assets/download.jpg")).toExternalForm(), 1200, 850, false, false);
        return new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
    }


    public static void setsize(Pane pane) {
        pane.setMaxHeight(1000);
        pane.setMinHeight(1000);
        pane.setMaxWidth(1200);
        pane.setMinWidth(1200);
    }

    private void flush() {
        for (Card card : new ArrayList<>(game.getTurn().getSide().getFirstRow())) {
            if (card.getAbility() != null) {
                if (!card.getAbility().equals("Transformers") || card.isTransformed) {
                    game.getTurn().getSide().getFirstRow().remove(card);
                    card.setX(1065);
                    card.setY(687);
                    game.getTurn().getSide().getDiscardPile().add(card);
                }
                else {
                    card.isTransformed = true;
                    card.setConstPower(8);
                }
            } else {
                game.getTurn().getSide().getFirstRow().remove(card);
                card.setX(1065);
                card.setY(687);
                game.getTurn().getSide().getDiscardPile().add(card);
            }
        }
        for (Card card : new ArrayList<>(game.getTurn().getSide().getSecondRow())) {
            if (card.getAbility() != null) {
                if (!card.getAbility().equals("Transformers") || card.isTransformed) {
                    game.getTurn().getSide().getSecondRow().remove(card);
                    card.setX(1065);
                    card.setY(687);
                    game.getTurn().getSide().getDiscardPile().add(card);
                } else {
                    card.isTransformed = true;
                    card.setConstPower(8);
                }
            } else {
                game.getTurn().getSide().getSecondRow().remove(card);
                card.setX(1065);
                card.setY(687);
                game.getTurn().getSide().getDiscardPile().add(card);
            }
        }
        for (Card card : new ArrayList<>(game.getTurn().getSide().getThirdRow())) {
            if (card.getAbility() != null) {
                if (!card.getAbility().equals("Transformers") || card.isTransformed) {
                    game.getTurn().getSide().getThirdRow().remove(card);
                    card.setX(1065);
                    card.setY(687);
                    game.getTurn().getSide().getDiscardPile().add(card);
                } else {
                    card.isTransformed = true;
                    card.setConstPower(8);
                }
            } else {
                game.getTurn().getSide().getThirdRow().remove(card);
                card.setX(1065);
                card.setY(687);
                game.getTurn().getSide().getDiscardPile().add(card);
            }
        }
        for (Card card : new ArrayList<>(game.getNotturn().getSide().getFirstRow())) {
            if (card.getAbility() != null) {
                if (!card.getAbility().equals("Transformers") || card.isTransformed) {
                    game.getNotturn().getSide().getFirstRow().remove(card);
                    card.setX(1065);
                    card.setY(35);
                    game.getNotturn().getSide().getDiscardPile().add(card);
                } else {
                    card.isTransformed = true;
                    card.setConstPower(8);
                }
            } else {
                game.getNotturn().getSide().getFirstRow().remove(card);
                card.setX(1065);
                card.setY(35);
                game.getNotturn().getSide().getDiscardPile().add(card);
            }
        }
        for (Card card : new ArrayList<>(game.getNotturn().getSide().getSecondRow())) {
            if (card.getAbility() != null) {
                if (!card.getAbility().equals("Transformers") || card.isTransformed) {
                    game.getNotturn().getSide().getSecondRow().remove(card);
                    card.setX(1065);
                    card.setY(35);
                    game.getNotturn().getSide().getDiscardPile().add(card);
                } else {
                    card.isTransformed = true;
                    card.setConstPower(8);
                }
            } else {
                game.getNotturn().getSide().getSecondRow().remove(card);
                card.setX(1065);
                card.setY(35);
                game.getNotturn().getSide().getDiscardPile().add(card);
            }
        }
        for (Card card : new ArrayList<>(game.getNotturn().getSide().getThirdRow())) {
            if (card.getAbility() != null) {
                if (!card.getAbility().equals("Transformers") || card.isTransformed) {
                    game.getNotturn().getSide().getThirdRow().remove(card);
                    card.setX(1065);
                    card.setY(35);
                    game.getNotturn().getSide().getDiscardPile().add(card);
                } else {
                    card.isTransformed = true;
                    card.setConstPower(8);
                }
            } else {
                game.getNotturn().getSide().getThirdRow().remove(card);
                card.setX(1065);
                card.setY(35);
                game.getNotturn().getSide().getDiscardPile().add(card);
            }
        }
        pane.getChildren().remove(game.getCurrentWeather());
        if (game.getTurn().getSide().getFirstRowCommanderHorn() != null) {
            game.getTurn().getSide().getFirstRowCommanderHorn().setX(1065);
            game.getTurn().getSide().getFirstRowCommanderHorn().setY(687);
            game.getTurn().getSide().getDiscardPile().add(game.getTurn().getSide().getFirstRowCommanderHorn());
            game.getTurn().getSide().setFirstRowCommanderHorn(null);
        }
        if (game.getTurn().getSide().getSecondRowCommanderHorn() != null) {
            game.getTurn().getSide().getSecondRowCommanderHorn().setX(1065);
            game.getTurn().getSide().getSecondRowCommanderHorn().setY(687);
            game.getTurn().getSide().getDiscardPile().add(game.getTurn().getSide().getSecondRowCommanderHorn());
            game.getTurn().getSide().setSecondRowCommanderHorn(null);
        }
        if (game.getTurn().getSide().getThirdRowCommanderHorn() != null) {
            game.getTurn().getSide().getThirdRowCommanderHorn().setX(1065);
            game.getTurn().getSide().getThirdRowCommanderHorn().setY(687);
            game.getTurn().getSide().getDiscardPile().add(game.getTurn().getSide().getThirdRowCommanderHorn());
            game.getTurn().getSide().setThirdRowCommanderHorn(null);
        }
        if (game.getNotturn().getSide().getSecondRowCommanderHorn() != null) {
            game.getNotturn().getSide().getSecondRowCommanderHorn().setX(1065);
            game.getNotturn().getSide().getSecondRowCommanderHorn().setY(35);
            game.getNotturn().getSide().getDiscardPile().add(game.getNotturn().getSide().getSecondRowCommanderHorn());
            game.getNotturn().getSide().setSecondRowCommanderHorn(null);
        }
        if (game.getNotturn().getSide().getFirstRowCommanderHorn() != null) {
            game.getNotturn().getSide().getFirstRowCommanderHorn().setX(1065);
            game.getNotturn().getSide().getFirstRowCommanderHorn().setY(35);
            game.getNotturn().getSide().getDiscardPile().add(game.getNotturn().getSide().getFirstRowCommanderHorn());
            game.getNotturn().getSide().setFirstRowCommanderHorn(null);
        }
        if (game.getNotturn().getSide().getThirdRowCommanderHorn() != null) {
            game.getNotturn().getSide().getThirdRowCommanderHorn().setX(1065);
            game.getNotturn().getSide().getThirdRowCommanderHorn().setY(35);
            game.getNotturn().getSide().getDiscardPile().add(game.getNotturn().getSide().getThirdRowCommanderHorn());
            game.getNotturn().getSide().setThirdRowCommanderHorn(null);
        }
        pane.getChildren().remove(game.getCurrentWeather());
        game.setCurrentWeather(null);
    }

    public void setlabels(Pane pane) {
        mylabel.setLayoutX(170);
        mylabel.setLayoutY(700);
        enemyLabel.setLayoutY(170);
        enemyLabel.setLayoutX(170);
        pane.getChildren().add(mylabel);
        pane.getChildren().add(enemyLabel);
    }

    public void setLabel(String string, String string2) {
        mylabel.setText(string);
        mylabel.setFont(font);
        mylabel.setTextFill(color);
        enemyLabel.setText(string2);
        enemyLabel.setFont(font);
        enemyLabel.setTextFill(color);
    }

    public void changeTurn() {
        if (game.getTurn().getUsername().equals(game.getStarter().getUsername())) {
            game.setTurn(game.getOpponent());
            game.setNotturn(game.getStarter());
        } else {
            game.setTurn(game.getStarter());
            game.setNotturn(game.getOpponent());
        }
    }

    public void startGame() throws InterruptedException {
        for (Card card : game.getNotturn().getSide().getInHandCards()) {
            pane.getChildren().remove(card);
        }
        label.setFont(font);
        label.setTextFill(Color.RED);
        pane.getChildren().add(label);
        label.setLayoutX(570);
        label.setLayoutY(407);
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), actionEvent -> {
            try {
                pane.getChildren().remove(label);
                this.start(stage1);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }));
        timeline.setCycleCount(1);
        timeline.play();
    }

    public void winingCheck() throws Exception {
        round++;
        game.getTurn().getSide().weatherSafe = false;
        game.getNotturn().getSide().weatherSafe = false;
        game.getTurn().getSide().setLeaderUsed(false);
        game.getNotturn().getSide().setLeaderUsed(false);
        updateScores();
        if (Integer.parseInt(mylabel.getText()) > Integer.parseInt(enemyLabel.getText())) {
            getTurnWin();
        } else if (Integer.parseInt(mylabel.getText()) < Integer.parseInt(enemyLabel.getText())) {
            getNotTurnWin();
        } else {
            if (game.getTurn().getDeck().getFaction().equals("Nilfgaard")) {
                getTurnWin();
            } else if (game.getNotturn().getDeck().getFaction().equals("Nilfgaard")) {
                getNotTurnWin();
            }
            else {
                System.out.println("it's draw");
                leaderSelect();
                cardSelect();
            }
        }

    }

    public void conditionremoval(Pane pane, Button button1, Button button, Button button2) {
        pane.getChildren().remove(button1);
        pane.getChildren().remove(button);
        pane.getChildren().remove(button2);
    }

    private void getNotTurnWin() throws Exception {
        if (game.getNotturn().getDeck().getFaction().equals("Northern Realms")) {
            Faction.setNorthern();
            game.getNotturn().getSide().getInHandCards().add(new NorthernRealmsUnitCard(Faction.northernRealmsUnits.get(random.nextInt(Faction.northernRealmsUnits.size()))));
        }
        if (game.getTurn().getUsername().equals(game.getStarter().getUsername())){
            game.starterScoresInEachRound.put(round , Integer.parseInt(mylabel.getText()));
            game.opponentScoresInEachRound.put(round, Integer.parseInt(enemyLabel.getText()));
        }
        else {
            game.starterScoresInEachRound.put(round , Integer.parseInt(enemyLabel.getText()));
            game.opponentScoresInEachRound.put(round, Integer.parseInt(mylabel.getText()));
        }
        if (Integer.parseInt(enemyLabel.getText()) > game.getNotturn().getMaxScore()) {
            game.getNotturn().setMaxScore(Integer.parseInt(enemyLabel.getText()));
        }
        if (Integer.parseInt(mylabel.getText()) > game.getTurn().getMaxScore()) {
            game.getTurn().setMaxScore(Integer.parseInt(mylabel.getText()));
        }
        game.getTurn().getSide().setLives(game.getTurn().getSide().getLives() - 1);
        if (game.getTurn().getSide().getLives() == 1) {
            game.getTurn().getSide().myFirstRuby.setImage(new Image(String.valueOf(GameMenu.class.getResource("/assets/ruby_grey.png"))));
        }
        else if (game.getTurn().getSide().getLives() == 0) {
            game.getTurn().getSide().mySecondRuby.setImage(new Image(String.valueOf(GameMenu.class.getResource("/assets/ruby_grey.png"))));
        }
        flush();
        game.addToWinnerOfRounds(game.getNotturn());
        if (game.getTurn().getSide().getLives() == 0) {
            game.getTurn().setNumberOfGamesPlayed(game.getTurn().getNumberOfGamesPlayed() + 1);
            game.getNotturn().setNumberOfGamesPlayed(game.getNotturn().getNumberOfGamesPlayed() + 1);
            game.setWinner(game.getNotturn());
            game.getNotturn().setNumberOfWin(game.getNotturn().getNumberOfWin() + 1);
            game.getTurn().setNumberOfLose(game.getTurn().getNumberOfLose() + 1);
            isPlayedOnce = false;
            //end of the game
            EndGameMenu endGameMenu = new EndGameMenu(game);
            endGameMenu.start(new Stage());
            stage1.close();
        } else {
            changeTurn();
            startGame();
        }
    }

    private void getTurnWin() throws Exception {
        if (game.getTurn().getDeck().getFaction().equals("Northern Realms")) {
            Faction.setNorthern();
            game.getTurn().getSide().getInHandCards().add(new NorthernRealmsUnitCard(Faction.northernRealmsUnits.get(random.nextInt(Faction.northernRealmsUnits.size()))));
        }
        if (game.getTurn().getUsername().equals(game.getStarter().getUsername())){
            game.starterScoresInEachRound.put(round , Integer.parseInt(mylabel.getText()));
            game.opponentScoresInEachRound.put(round, Integer.parseInt(enemyLabel.getText()));
        }
        else {
            game.starterScoresInEachRound.put(round, Integer.parseInt(enemyLabel.getText()));
            game.opponentScoresInEachRound.put(round, Integer.parseInt(mylabel.getText()));
        }
        if (Integer.parseInt(enemyLabel.getText()) > game.getNotturn().getMaxScore()) {
            game.getNotturn().setMaxScore(Integer.parseInt(enemyLabel.getText()));
        }
        if (Integer.parseInt(mylabel.getText()) > game.getTurn().getMaxScore()) {
            game.getTurn().setMaxScore(Integer.parseInt(mylabel.getText()));
        }
        game.getNotturn().getSide().setLives(game.getNotturn().getSide().getLives() - 1);
        if (game.getNotturn().getSide().getLives() == 1) {
            game.getNotturn().getSide().myFirstRuby.setImage(new Image(String.valueOf(GameMenu.class.getResource("/assets/ruby_grey.png"))));
        }
        else if (game.getNotturn().getSide().getLives() == 0) {
            game.getNotturn().getSide().mySecondRuby.setImage(new Image(String.valueOf(GameMenu.class.getResource("/assets/ruby_grey.png"))));
        }
        flush();
        game.addToWinnerOfRounds(game.getTurn());
        if (game.getNotturn().getSide().getLives() == 0) {
            game.getTurn().setNumberOfWin(game.getTurn().getNumberOfWin() + 1);
            game.getNotturn().setNumberOfLose(game.getNotturn().getNumberOfLose() + 1);
            game.getTurn().setNumberOfGamesPlayed(game.getTurn().getNumberOfGamesPlayed() + 1);
            game.getNotturn().setNumberOfGamesPlayed(game.getNotturn().getNumberOfGamesPlayed() + 1);
            game.setWinner(game.getTurn());
            //end of the game
            isPlayedOnce = false;
            EndGameMenu endGameMenu = new EndGameMenu(game);
            endGameMenu.start(new Stage());
            stage1.close();
        } else {
            changeTurn();
            startGame();
        }
    }
    private void createRubyImages () {
        game.getTurn().getSide().myFirstRuby.setImage(new Image(String.valueOf(GameMenu.class.getResource("/assets/ruby_red.png"))));
        game.getTurn().getSide().myFirstRuby.setFitWidth(27);
        game.getTurn().getSide().myFirstRuby.setFitHeight(18);
        pane.getChildren().add(game.getTurn().getSide().myFirstRuby);
        game.getTurn().getSide().mySecondRuby.setImage(new Image(String.valueOf(GameMenu.class.getResource("/assets/ruby_red.png"))));
        game.getTurn().getSide().mySecondRuby.setFitHeight(18);
        game.getTurn().getSide().mySecondRuby.setFitWidth(27);
        pane.getChildren().add(game.getTurn().getSide().mySecondRuby);
        game.getNotturn().getSide().myFirstRuby.setImage(new Image(String.valueOf(GameMenu.class.getResource("/assets/ruby_red.png"))));
        game.getNotturn().getSide().myFirstRuby.setFitWidth(27);
        game.getNotturn().getSide().myFirstRuby.setFitHeight(18);
        pane.getChildren().add(game.getNotturn().getSide().myFirstRuby);
        game.getNotturn().getSide().mySecondRuby.setImage(new Image(String.valueOf(GameMenu.class.getResource("/assets/ruby_red.png"))));
        game.getNotturn().getSide().mySecondRuby.setFitHeight(18);
        game.getNotturn().getSide().mySecondRuby.setFitWidth(27);
        pane.getChildren().add(game.getNotturn().getSide().mySecondRuby);
        setRubies();
    }
    private void setRubies () {
        game.getTurn().getSide().myFirstRuby.setX(46);
        game.getTurn().getSide().myFirstRuby.setY(634);
        game.getTurn().getSide().mySecondRuby.setX(92);
        game.getTurn().getSide().mySecondRuby.setY(634);
        game.getNotturn().getSide().myFirstRuby.setX(46);
        game.getNotturn().getSide().myFirstRuby.setY(194);
        game.getNotturn().getSide().mySecondRuby.setX(92);
        game.getNotturn().getSide().mySecondRuby.setY(194);
    }
    public void updateHandsNum () {
        numberOfMyHand.setText(String.valueOf(game.getTurn().getSide().getInHandCards().size()));
        numberOfMyHand.setFont(font);
        numberOfMyHand.setTextFill(Color.DARKORANGE);
        numberOfEnemyHand.setText(String.valueOf(game.getNotturn().getSide().getInHandCards().size()));
        numberOfEnemyHand.setFont(font);
        numberOfEnemyHand.setTextFill(Color.DARKORANGE);
    }
    private void setLabelOfNumbers () {
        numberOfMyHand.setLayoutX(90);
        numberOfEnemyHand.setLayoutX(90);
        numberOfEnemyHand.setLayoutY(250);
        numberOfMyHand.setLayoutY(565);
        pane.getChildren().add(numberOfEnemyHand);
        pane.getChildren().add(numberOfMyHand);
    }
}

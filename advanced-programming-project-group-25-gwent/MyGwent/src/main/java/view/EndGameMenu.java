package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.Game;
import model.GameHistory;
import model.SaveUsers;

public class EndGameMenu extends Application {
    static Game game;
    Pane pane;
    Button button = new Button("Ok");
    public EndGameMenu (Game game1) {
        game = game1;
    }
    @Override
    public void start(Stage stage) throws Exception {
        pane = new Pane();
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        setsize(pane);
        setLabels();
        button.setLayoutX(375);
        button.setLayoutY(700);
        pane.getChildren().add(button);
        button.setOnAction(actionEvent -> {
            MainMenu mainMenu = new MainMenu();
            try {
                GameHistory gameHistory = new GameHistory(game.getOpponent() , game.matchDate , game.opponentScoresInEachRound , game.starterScoresInEachRound , game.getWinner());
                GameHistory.game = game;
                game.getStarter().allGameHistory.add(gameHistory);
                game.getStarter().save();
                GameHistory gameHistory1 = new GameHistory(game.getStarter() , game.matchDate , game.starterScoresInEachRound , game.opponentScoresInEachRound , game.getWinner());
                GameHistory.game = game;
                game.getOpponent().allGameHistory.add(gameHistory1);
                game.getOpponent().save();
                mainMenu.start(stage);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        stage.centerOnScreen();
        stage.show();
    }

    private void setLabels() {
        for (int i = 0; i < game.gameMenu.round; i++) {
            int r = i + 1;
            Label Round = new Label("round" + r + ":");
            Round.setLayoutX(25);
            Round.setLayoutY(i * 100 + 24);
            pane.getChildren().add(Round);
            Label winner = new Label("winner:" + game.getWinnerOfRounds().get(i).getUsername() + "       ->");
            winner.setLayoutX(90);
            winner.setLayoutY(i * 100 + 24);
            pane.getChildren().add(winner);
            if (game.getWinnerOfRounds().get(i).getUsername().equals(game.getStarter().getUsername())) {
                Label scoreOfWinner = new Label(game.getWinnerOfRounds().get(i).getUsername() + "'score:" + game.starterScoresInEachRound.get(r));
                Label scoreOfLoser = new Label(game.getOpponent().getUsername() + "'score:" + game.opponentScoresInEachRound.get(r));
                scoreOfWinner.setLayoutY(i * 100 + 24);
                scoreOfWinner.setLayoutX(374);
                scoreOfLoser.setLayoutX(555);
                scoreOfLoser.setLayoutY(i * 100 + 24);
                pane.getChildren().add(scoreOfLoser);
                pane.getChildren().add(scoreOfWinner);
            }
            else {
                Label scoreOfWinner = new Label(game.getWinnerOfRounds().get(i).getUsername() + "'score:" + game.opponentScoresInEachRound.get(r));
                Label scoreOfLoser = new Label(game.getStarter().getUsername() + "'score:" + game.starterScoresInEachRound.get(r));
                scoreOfWinner.setLayoutY(i * 100 + 24);
                scoreOfWinner.setLayoutX(374);
                scoreOfLoser.setLayoutX(555);
                scoreOfLoser.setLayoutY(i * 100 + 24);
                pane.getChildren().add(scoreOfLoser);
                pane.getChildren().add(scoreOfWinner);
            }
        }
    }
    public static void setsize(Pane pane) {
        pane.setMaxHeight(800);
        pane.setMinHeight(800);
        pane.setMaxWidth(800);
        pane.setMinWidth(800);
    }
}

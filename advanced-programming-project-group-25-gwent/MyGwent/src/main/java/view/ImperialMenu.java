package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Random;

public class ImperialMenu extends Application {
    Random random = new Random();
    GameMenu gameMenu;
    Button button = new Button("Done");
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        setsize(pane);
        button.setLayoutX(185);
        button.setLayoutY(500);
        pane.getChildren().add(button);
        button.setOnAction(actionEvent -> {
            try {
                gameMenu.imperialSelected = false;
                gameMenu.cardProgramLastPart();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        ArrayList<Integer> array = new ArrayList<>();
        int number = 0;
        while (true) {
            int i = random.nextInt(GameMenu.game.getNotturn().getSide().getInHandCards().size());
            boolean istrue = true;
            for (int a : array) {
                if (a == i) {
                    istrue = false;
                    break;
                }
            }
            if (istrue) {
                array.add(i);
                number++;
                if (number == 3) {
                    break;
                }
            }
        }
        for (int i = 0; i < 3; i++) {
            GameMenu.game.getNotturn().getSide().getInHandCards().get(array.get(i)).setX(87 * i + 123);
            GameMenu.game.getNotturn().getSide().getInHandCards().get(array.get(i)).setY(138);
            pane.getChildren().add(GameMenu.game.getNotturn().getSide().getInHandCards().get(array.get(i)));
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

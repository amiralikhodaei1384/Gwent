package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.User;

import java.util.Objects;

public class MainMenuController {

    public Label label;
    public TextField opponentName;

    @FXML
    public void initialize() {
        Font customFont = Font.loadFont(getClass().getResource("/Fonts/TheWitcher.ttf").toExternalForm(), 50);
        label.setFont(customFont);
    }
    public void goToProfileMenu() throws Exception {
        ProfileMenu profileMenu = new ProfileMenu();
        profileMenu.start(MainMenu.stage);
    }

    public void goToPreGameMenu() {
        if (Objects.equals(opponentName.getText(), "")) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Please enter your opponent name!");
            alert.showAndWait();
        }
        else if (User.getUserByUsername(opponentName.getText()) == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("No such user!");
            alert.showAndWait();
        }
        else if (opponentName.getText().equals(User.loggedInUser.getUsername())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("You can't play with yourself!");
            alert.showAndWait();
        }
        else {
            User.setOpponent(User.getUserByUsername(opponentName.getText()));
            PreGameMenu.setCurrentInPreGameUser(User.loggedInUser);
            PreGameMenu.setNotTurnPreGameUser(User.getOpponent());
            PreGameMenu preGameMenu = new PreGameMenu();
            try {
                preGameMenu.start(MainMenu.stage);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void logout() throws Exception {
        LoginMenu loginMenu = new LoginMenu();
        loginMenu.start(MainMenu.stage);
    }

    public void goToScoreBoard() throws Exception {
        ScoreBoardViewer scoreBoardViewer = new ScoreBoardViewer();
        scoreBoardViewer.start(MainMenu.stage);
    }
}
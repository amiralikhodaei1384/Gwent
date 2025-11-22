package view;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.User;

import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.Objects;

public class ProfileMenuController {

    public Label username;
    public Label password;
    public TextField changeUsername;
    public Label nickName;
    public TextField changeNickName;
    public Label email;
    public TextField changeEmail;
    public TextField changePassword;
    public TextField oldPassword;
    public TextField number;
    public Label usernameInfo;
    public Label nickNameInfo;
    public Label maxScore;
    public Label rank;
    public Label numberOfGamesPlayed;
    public Label win;
    public Label draw;
    public Label lose;
    public static int num;
    @FXML
    public void initialize() {
        Font customFont = Font.loadFont(getClass().getResource("/Fonts/TheWitcher.ttf").toExternalForm(), 50);
        username.setFont(customFont);
        password.setFont(customFont);
        email.setFont(customFont);
        nickName.setFont(customFont);
        username.setText("Username: " + User.loggedInUser.getUsername());
        nickName.setText("Nickname: " + User.loggedInUser.getNickname());
        number.setText("5");
        email.setText("Email: " + User.loggedInUser.getEmail());
        password.setText("Password");
        usernameInfo.setText(User.loggedInUser.getUsername());
        nickNameInfo.setText(User.loggedInUser.getNickname());
        maxScore.setText("" + User.loggedInUser.getMaxScore());
        rank.setText("" + User.loggedInUser.getRank());
        numberOfGamesPlayed.setText("" + User.loggedInUser.getNumberOfGamesPlayed());
        win.setText("" + User.loggedInUser.getNumberOfWin());
        draw.setText("" + User.loggedInUser.getNumberOfDraw());
        lose.setText("" + User.loggedInUser.getNumberOfLose());
    }

    public void errorGenerator (String header) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(header);
        alert.showAndWait();
    }

    public void changedSuccessfully (String whatChanged) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(whatChanged + " successfully updated.");
        alert.showAndWait();
    }
    public void changeUsername() {
        if (Objects.equals(changeUsername.getText(), "")) {
            errorGenerator("Please enter a username");
        }
        else if (!controller.ProfileMenuController.validUsername(changeUsername.getText())) {
            errorGenerator("Username only can includes uppercase and lowercase characters and numbers and dash");
        }
        else if (controller.ProfileMenuController.sameUsername(changeUsername.getText())) {
            errorGenerator("Old username and new username are same!");
        }
        else if (controller.ProfileMenuController.usernameAlreadyExists(changeUsername.getText())) {
            errorGenerator("Username already exists");
        }
        else {
            controller.ProfileMenuController.changeUsername(changeUsername.getText());
            changedSuccessfully("Username");
            changeUsername.setText("");
            username.setText("Username: " + User.loggedInUser.getUsername());
            usernameInfo.setText(User.loggedInUser.getUsername());
        }
    }

    public void changeNickName() {
        if (Objects.equals(changeNickName.getText(), "")) {
            errorGenerator("Please enter a nickname");
        }
        else if (controller.ProfileMenuController.sameNickname(changeNickName.getText())) {
            errorGenerator("Old nickname and nickname are same!");
        }
        else {
            controller.ProfileMenuController.changeNickname(changeNickName.getText());
            changedSuccessfully("Nickname");
            changeNickName.setText("");
            nickName.setText("Nickname: " + User.loggedInUser.getNickname());
            nickNameInfo.setText(User.loggedInUser.getNickname());
        }
    }

    public void changeEmail() {
        if (Objects.equals(changeEmail.getText(), "")) {
            errorGenerator("Please enter an email");
        }
        else if (controller.ProfileMenuController.sameEmail(changeEmail.getText())) {
            errorGenerator("Old email and new email are same!");
        }
        else if (!controller.ProfileMenuController.validEmail(changeEmail.getText())) {
            errorGenerator("Please enter a valid email");
        }
        else {
            controller.ProfileMenuController.changeEmail(changeEmail.getText());
            changedSuccessfully("Email");
            changeEmail.setText("");
            email.setText("Email: " + User.loggedInUser.getEmail());
        }
    }

    public void changePassword() {
        if (!oldPassword.getText().equals(changePassword.getText())) {
            errorGenerator("Please enter your password correctly");
        }
        else if (Objects.equals(changePassword.getText(), "")) {
            errorGenerator("Please enter a password");
        }
        else if (controller.ProfileMenuController.samePassword(changePassword.getText())) {
            errorGenerator("Old password and new password are same");
        }
        else if (!controller.ProfileMenuController.validPassword(changePassword.getText())) {
            errorGenerator("Password can only includes uppercase and lowercase letters, numbers and special characters");
        }
        else if (!controller.ProfileMenuController.isPasswordStrong(changePassword.getText())) {
            errorGenerator("Strong password should includes lowercase and uppercase letters, numbers, and special characters");
        }
        else {
            controller.ProfileMenuController.changePassword(changePassword.getText());
            changedSuccessfully("Password");
            changePassword.setText("");
            oldPassword.setText("");
        }
    }

    public void backToMainMenu() throws Exception {
        MainMenu mainMenu = new MainMenu();
        mainMenu.start(ProfileMenu.stage);
    }

    public void showHistory() throws Exception {
        if (Objects.equals(number.getText(), "")) {
            errorGenerator("Please enter a number first!");
        }
        else if (!controller.ProfileMenuController.validNumberToShowGameHistory(number.getText())) {
            errorGenerator("Please enter a number greater than one.");
        }
        else {
            num = Integer.parseInt(number.getText());
            GameHistoryMenu gameHistoryMenu = new GameHistoryMenu(User.loggedInUser);
            gameHistoryMenu.start(new Stage());
        }
    }
}

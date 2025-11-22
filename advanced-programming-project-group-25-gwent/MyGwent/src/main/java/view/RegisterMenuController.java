package view;

import controller.LoginRegisterMenuController;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import model.User;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegisterMenuController {

    public PasswordField repeatPassword;
    public PasswordField password;
    public TextField username;
    public TextField email;

    public ChoiceBox securityQuestion;

    public TextField answerOfSecurityQuestion;
    public TextField nickName;

    private Alert errorGenerator(String header, String contentText) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error!");
        alert.setHeaderText(header);
        alert.setContentText(contentText);
        return alert;
    }
    public void register() throws Exception {
        if (LoginRegisterMenuController.isThereUserWithThisName(username.getText())) {
            String suggestedUsername = username.getText();
            int i = 0;
            while (User.getUserByUsername(suggestedUsername) != null) {
                suggestedUsername = username.getText();
                suggestedUsername = suggestedUsername + (User.allUsers.size() + i);
                i++;
            }
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm");
            alert.setHeaderText("Username already exists!");
            alert.setContentText("Do you want to choose \"" + suggestedUsername + "\" instead of \"" + username.getText() + "\" ?");
            alert.showAndWait();
            if (alert.getResult().equals(ButtonType.OK)) {
                username.setText(suggestedUsername);
            }
            else {
                username.setText("");
            }
        }
        else if (!LoginRegisterMenuController.isUserNameValid(username.getText())) {
            Alert alert = errorGenerator( "Username only can includes uppercase and lowercase characters and numbers and dash", "");
            alert.showAndWait();
        }
        else if (!LoginRegisterMenuController.isUserPasswordValid(password.getText())) {
            Alert alert = errorGenerator("Invalid Password",
                    "Password can only includes uppercase and lowercase letters, numbers and special characters");
            alert.showAndWait();
        }
        else if (!LoginRegisterMenuController.isUserPasswordStrong(password.getText())) {
            Alert alert = errorGenerator("Weak password",
                    "Strong password should includes lowercase and uppercase letters, numbers, and special characters");
            alert.showAndWait();
        }
        else if (!LoginRegisterMenuController.isPasswordConfirmed(password.getText(), repeatPassword.getText())) {
            Alert alert = errorGenerator("Please enter correct password", "");
            alert.showAndWait();
            repeatPassword.setText("");
        }
        else if (!LoginRegisterMenuController.isUserEmailValid(email.getText())) {
            Alert alert = errorGenerator("Invalid Email", "Please enter a valid email");
            alert.showAndWait();
        }
        else if (securityQuestion.getValue() == "null") {
            Alert alert = errorGenerator("For your security, Please choose a security question!", "");
            alert.showAndWait();
        }
        else if (Objects.equals(answerOfSecurityQuestion.getText(), "")) {
            Alert alert = errorGenerator("Please answer the security question!", "");
            alert.showAndWait();
        }
        else {
            registerNewUser();
            MainMenu mainMenu = new MainMenu();
            mainMenu.start(RegisterMenu.stage);
        }

    }

    public void backToLogin(MouseEvent mouseEvent) throws Exception {
        LoginMenu loginMenu = new LoginMenu();
        loginMenu.start(RegisterMenu.stage);
    }

    public void reset() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Attention");
        alert.setHeaderText("Are you sure?");
        alert.showAndWait();
        if (alert.getResult().equals(ButtonType.OK)) {
            username.setText("");
            password.setText("");
            repeatPassword.setText("");
            email.setText("");
            securityQuestion.setValue(null);
            answerOfSecurityQuestion.setText("");
        }
    }

    public void randomPassword() {
        ForgotPasswordAndCreateNewOne.setRandomPassword(password, repeatPassword);
    }

    public void registerNewUser () throws Exception {
        LoginRegisterMenuController.registerNewUser(
                username.getText(), nickName.getText(),
                password.getText(), email.getText(),
                (String) securityQuestion.getValue(),
                answerOfSecurityQuestion.getText()
        );
//        LoginRegisterMenuController.saveUsersToJson(User.allUsers, "data.json");
    }
}

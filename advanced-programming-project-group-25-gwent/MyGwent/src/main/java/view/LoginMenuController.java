package view;

import controller.LoginRegisterMenuController;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import model.User;

import java.util.Optional;

public class LoginMenuController {

    public TextField username;
    public PasswordField password;
    public Label label;
    public TextField email;

    @FXML
    public void initialize() {
        Font customFont = Font.loadFont(getClass().getResource("/Fonts/DragonHunter.otf").toExternalForm(), 50);
        label.setFont(customFont);
    }

    private Alert errorGenerator(String title, String header) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText("");
        return alert;
    }

    public void login() throws Exception {
        if (!LoginRegisterMenuController.isThereUserWithThisName(username.getText())) {
            Alert alert = errorGenerator("Error", "No user with this name!");
            alert.showAndWait();
            username.setText("");
        }
        else if (!LoginRegisterMenuController.isPasswordTrue(User.getUserByUsername(username.getText()), password.getText())) {
            Alert alert = errorGenerator("Error", "Wrong Password!");
            alert.showAndWait();
            password.setText("");
        }
        else if (!LoginRegisterMenuController.isEmailTrue(User.getUserByUsername(username.getText()), email.getText())) {
            Alert alert = errorGenerator("Error", "Wrong Email");
            alert.showAndWait();
            email.setText("");
        }
        else {
            if (RegisterMenu.isOpen) {
                RegisterMenu.isOpen = false;
                User.load();
            }
            LoginRegisterMenuController.loginUser(User.getUserByUsername(username.getText()));
        }
    }

    public void reset () {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm");
        alert.setHeaderText("Are you sure?");
        alert.showAndWait();
        if (alert.getResult().equals(ButtonType.OK)) {
            password.setText("");
            email.setText("");
            username.setText("");
        }
    }

    public void register() throws Exception {
        RegisterMenu registerMenu = new RegisterMenu();
        registerMenu.start(LoginMenu.stage);
    }

    @FXML
    public void forgetPassword() {
        if (username.getText() == null) {
            Alert alert = errorGenerator("Error!", "Please enter your username first!");
            alert.showAndWait();
        }
        else {
            if (User.getUserByUsername(username.getText()) != null){
                TextInputDialog dialog = new TextInputDialog();
                dialog.setTitle("Question");
                dialog.setHeaderText(null);
                User user = User.getUserByUsername(username.getText());
                dialog.setContentText(user.getSecurityQuestion());
                Optional<String> result = dialog.showAndWait();
                result.ifPresent(answer -> {
                    if (answer.equals(user.getAnswerOfSecurityQuestion())) {
                        ForgotPasswordAndCreateNewOne forgotPasswordAndCreateNewOne = new ForgotPasswordAndCreateNewOne();
                        try {
                            LoginRegisterMenuController.forgetfulUser = User.getUserByUsername(username.getText());
                            forgotPasswordAndCreateNewOne.start(LoginMenu.stage);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else {
                        Alert alert = errorGenerator("Error", "Wrong Answer");
                        alert.showAndWait();
                    }
                });
            }
            else {
                Alert alert = errorGenerator("Error", "No such user!");
                alert.showAndWait();
            }
        }
    }

}

package view;

import controller.LoginRegisterMenuController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.SaveUsers;

import java.net.URL;
import java.util.Objects;

public class ForgotPasswordAndCreateNewOne extends Application {

    public static Stage stage;

    public PasswordField password;
    public PasswordField repeatPassword;

    @Override
    public void start(Stage stage) throws Exception {
        ForgotPasswordAndCreateNewOne.stage = stage;
        URL url = ForgotPasswordAndCreateNewOne.class.getResource("/FXML/ForgotPassword.fxml");
        BorderPane root = FXMLLoader.load(url);
        Scene scene = new Scene(root);
        String imagePath = "/Images/img_5.png";
        Image image = new Image(getClass().getResource(imagePath).toExternalForm());
        BackgroundFill backgroundFill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, null);
        BackgroundSize backgroundSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, false);
        BackgroundImage background = new BackgroundImage (image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                backgroundSize);
        root.setBackground(new Background(new BackgroundFill[]{backgroundFill}, new BackgroundImage[]{background}));
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.setResizable(false);
        stage.setTitle("Forgot Password");
        stage.show();
    }

    public void randomPassword() {
        setRandomPassword(password, repeatPassword);
    }

    static void setRandomPassword(TextField password, TextField repeatPassword) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        String strongPassword = LoginRegisterMenuController.makeRandomPassword();
        alert.setTitle("Your Password");
        alert.setHeaderText("Your password is:");
        alert.setContentText(strongPassword);
        alert.showAndWait();
        password.setText(strongPassword);
        repeatPassword.setText(strongPassword);
    }

    public void setNewPassword() throws Exception {
        if (Objects.equals(password.getText(), "")) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Please enter a password!");
            alert.showAndWait();
        }
        else if (!password.getText().equals(repeatPassword.getText())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Repeat password does not match password");
            alert.showAndWait();
            repeatPassword.setText("");
        }
        else if (!LoginRegisterMenuController.isUserPasswordValid(password.getText())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid password");
            alert.setContentText("Password can only includes uppercase and lowercase letters, numbers and special characters");
            alert.showAndWait();
        }
        else if (!LoginRegisterMenuController.isUserPasswordStrong(password.getText())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Weak password");
            alert.setContentText("Strong password should includes lowercase and uppercase letters, numbers, and special characters");
            alert.showAndWait();
        } else {
            LoginRegisterMenuController.forgetfulUser.setPassword(password.getText());
            SaveUsers.saveUsers();
            LoginMenu loginMenu = new LoginMenu();
            loginMenu.start(stage);
        }
    }
}
package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.SaveUsers;
import model.User;

import java.net.URL;


public class LoginMenu extends Application {

    public static Stage stage;
    public static void main (String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        LoginMenu.stage = stage;
        URL url = LoginMenu.class.getResource("/FXML/Login.fxml");
        BorderPane root = FXMLLoader.load(url);
        String imagePath = "/Images/img_1.jpg";
        Image backgroundImage = new Image(getClass().getResource(imagePath).toExternalForm());
        BackgroundSize backgroundSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, false);
        BackgroundImage background = new BackgroundImage
                (backgroundImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, backgroundSize);
        root.setBackground(new Background(background));
        User.setAllUsers(SaveUsers.loadUsers());
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Login Menu");
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.show();
        System.out.println(User.allUsers);
    }
}

package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.User;

import java.net.URL;

public class RegisterMenu extends Application {
    public static Stage stage;
    public static boolean isOpen = true;
    @Override
    public void start(Stage stage) throws Exception {
        stage.setResizable(false);
        stage.centerOnScreen();
        RegisterMenu.stage = stage;
        URL url = RegisterMenu.class.getResource("/FXML/Register.fxml");
        BorderPane borderPane = FXMLLoader.load(url);
        String imageAddress = "/Images/img_1.jpg";
        Image backgroundImage = new Image(getClass().getResource(imageAddress).toExternalForm());
        BackgroundSize backgroundSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, false);
        BackgroundImage background = new BackgroundImage
                (backgroundImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, backgroundSize);
        borderPane.setBackground(new Background(background));
        Scene scene = new Scene(borderPane);
        stage.setScene(scene);
        stage.setTitle("Register Menu");
        stage.show();
    }
}

package view;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Scanner;
import java.util.regex.Matcher;

public class ProfileMenu extends Application {

    public static Stage stage;
    @Override
    public void start(Stage stage) throws Exception {
        ProfileMenu.stage = stage;
        URL url = ProfileMenu.class.getResource("/FXML/Profile.fxml");
        VBox vBox = FXMLLoader.load(url);
        Scene scene = new Scene(vBox);
        String imagePath = "/Images/img_4.png";
        Image image = new Image(getClass().getResource(imagePath).toExternalForm());
        BackgroundFill backgroundFill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, null);
        BackgroundSize backgroundSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, false);
        BackgroundImage background = new BackgroundImage (image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                backgroundSize);
        vBox.setBackground(new Background(new BackgroundFill[]{backgroundFill}, new BackgroundImage[]{background}));
        stage.setScene(scene);
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setTitle("Profile Menu");
        stage.show();

    }
}

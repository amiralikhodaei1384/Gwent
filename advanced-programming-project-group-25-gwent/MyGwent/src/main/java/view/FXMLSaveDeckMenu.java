package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.Card;
import model.Deck;
import model.User;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Objects;

public class FXMLSaveDeckMenu extends Application {
    public TextField saveByNameTextField;
    public TextField saveByAddressTextField;

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = FXMLLoader.load(
                Objects.requireNonNull(
                        FXMLSaveDeckMenu.class.getResource("/FXML/SaveDeck.fxml")));

        stage.setScene(new Scene(pane));
        stage.centerOnScreen();
        stage.setResizable(true);
        stage.show();
    }

    public void saveByAddressOnMouseClicked(MouseEvent mouseEvent) {
        String fileAddress = saveByAddressTextField.getText();
        if (fileAddress.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("the name text field is null!");
            alert.show();
            return;
        }
        createTxtFileForEachDeckAddress(fileAddress);
        writeDeckInTheTxtFileByAddress(fileAddress);
    }

    private void writeDeckInTheTxtFileByAddress(String fileAddress) {
        User user = PreGameMenu.getCurrentInPreGameUser();
        Deck currentUserDeck = user.getDeck();
        File file = new File(fileAddress);
        try {
            PrintWriter pw = new  PrintWriter(file);
            pw.write(currentUserDeck.getFaction()+"&"+
                    currentUserDeck.getLeader().getCardName());
            for (Card card : currentUserDeck.getDeck()) {
                pw.write("&"+card.getCardName());
            }
            pw.flush();
            pw.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void createTxtFileForEachDeckAddress(String fileAddress) {

        try {
            new File(fileAddress).createNewFile();
            saveByAddressTextField.setText(null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveByNameOnMouseClicked(MouseEvent mouseEvent) {
        String fileName = saveByNameTextField.getText();
        if (fileName.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("the name text field is null!");
            alert.show();
            return;
        }
        createTxtFileForEachDeckName(fileName);
        writeDeckInTheTxtFileByName(fileName);
    }

    private void writeDeckInTheTxtFileByName(String fileName) {
        User currentUser = PreGameMenu.getCurrentInPreGameUser();
        Deck currentUserDeck = currentUser.getDeck();
        File file = new File( "SavedDecks/"+
                currentUser.getUsername()+"/"+
                fileName+".txt");
        try {
            PrintWriter pw = new PrintWriter(file);
            pw.write(currentUserDeck.getFaction()+"&"+
                    currentUserDeck.getLeader().getCardName());
            for (Card card : currentUserDeck.getDeck()) {
                pw.write("&"+card.getCardName());
            }
            pw.flush();
            pw.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void createTxtFileForEachDeckName(String fileName){

        new File("SavedDecks").mkdir();
        new File("SavedDecks/"+
                PreGameMenu.getCurrentInPreGameUser().getUsername()).mkdir();
        try {
            new File( "SavedDecks/" +
                    PreGameMenu.getCurrentInPreGameUser().getUsername()+"/"
                    +fileName+".txt").createNewFile();
            saveByNameTextField.setText(null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
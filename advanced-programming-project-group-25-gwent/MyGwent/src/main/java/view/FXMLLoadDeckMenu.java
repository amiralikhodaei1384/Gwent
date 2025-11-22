package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;
import java.util.Scanner;

public class FXMLLoadDeckMenu extends Application {
    public TextField loadByNameTxtField;
    public TextField loadByAddressTxtField;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = FXMLLoader.load(
                Objects.requireNonNull(FXMLLoadDeckMenu.class.getResource(
                        "/FXML/LoadDeck.fxml")));
        stage.setScene(new Scene(pane));
        stage.centerOnScreen();
        stage.setResizable(true);
        stage.show();

    }

    public void loadByNameOnMouseClicked(MouseEvent mouseEvent) {
        if (loadByNameTxtField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("load by name text field is empty!");
            alert.show();
            return;
        }
        String fileName = loadByNameTxtField.getText();
        File file = new File("SavedDecks/" +
                PreGameMenu.getCurrentInPreGameUser().getUsername() + "/" + fileName + ".txt");
        if (!new File("SavedDecks/" +
                PreGameMenu.getCurrentInPreGameUser().getUsername() +
                "/" + fileName + ".txt").isFile()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("You don't have such a deck in saved decks");
            alert.show();
            return;
        }
        try {
            PreGameMenu.getCurrentInPreGameUser().setDeck(new Deck());
            Scanner scanner = new Scanner(file);
            StringBuilder stringBuilder = new StringBuilder();
            while (scanner.hasNext()) {
                stringBuilder.append(scanner.nextLine());
            }
            String[] deckInfo = stringBuilder.toString().split("&");
            loadDeckInfo(deckInfo);
            loadByNameTxtField.setText(null);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    private void loadDeckInfo(String[] deckInfo) {
        User user = PreGameMenu.getCurrentInPreGameUser();
        LeaderCard leaderCard = new LeaderCard(deckInfo[1]);
        user.getDeck().setFaction(deckInfo[0]);
        user.getDeck().setLeader(leaderCard);
        for (int i = 2; i < deckInfo.length; i++) {
            user.getDeck().getDeck().add(LoadEachCard(deckInfo[i], deckInfo[0]));
        }

    }

    private Card LoadEachCard(String s, String factionName) {
        if (factionName.equals("Monsters")) {
            if (new MonstersUnitCard(s).getCardName() != null) {
                return new MonstersUnitCard(s);
            } else if (new NeutralUnitCard(s).getCardName() != null) {
                return new NeutralUnitCard(s);
            } else if (new SpecialCard(s).getCardName() != null)
                return new SpecialCard(s);
        } else if (factionName.equals("Nilfgaard")) {
            if (new NilfgaardUintCard(s).getCardName() != null) {
                return new NilfgaardUintCard(s);
            } else if (new NeutralUnitCard(s).getCardName() != null)
                return new NeutralUnitCard(s);
            else if (new SpecialCard(s).getCardName() != null)
                return new SpecialCard(s);
        } else if (factionName.equals("Northern Realms")) {
            if (new NorthernRealmsUnitCard(s).getCardName() != null)
                return new NorthernRealmsUnitCard(s);
            else if (new NeutralUnitCard(s).getCardName() != null)
                return new NeutralUnitCard(s);
            else if (new SpecialCard(s).getCardName() != null)
                return new SpecialCard(s);
        } else if (factionName.equals("Scoiatael")) {
            if (new ScoiataelUnitCard(s).getCardName() != null)
                return new ScoiataelUnitCard(s);
            else if (new NeutralUnitCard(s).getCardName() != null)
                return new NeutralUnitCard(s);
            else if (new SpecialCard(s).getCardName() != null)
                return new SpecialCard(s);
        } else if (factionName.equals("Skellige")) {
            if (new SkelligeUnitCard(s).getCardName() != null)
                return new SkelligeUnitCard(s);
            else if (new NeutralUnitCard(s).getCardName() != null)
                return new NeutralUnitCard(s);
            else if (new SpecialCard(s).getCardName() != null)
                return new SpecialCard(s);
        }
        return null;
    }


    public void loadByAddressOnMouseClicked(MouseEvent mouseEvent) {
        if (loadByAddressTxtField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("load by name text field is empty!");
            alert.show();
            return;
        }
        String fileAddress = loadByAddressTxtField.getText();
        File file = new File(fileAddress);
        try {
            PreGameMenu.getCurrentInPreGameUser().setDeck(new Deck());
            Scanner scanner = new Scanner(file);
            StringBuilder stringBuilder = new StringBuilder();
            while (scanner.hasNext()) {
                stringBuilder.append(scanner.nextLine());
            }
            String[] deckInfo = stringBuilder.toString().split("&");
            loadDeckInfo(deckInfo);
            loadByAddressTxtField.setText(null);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
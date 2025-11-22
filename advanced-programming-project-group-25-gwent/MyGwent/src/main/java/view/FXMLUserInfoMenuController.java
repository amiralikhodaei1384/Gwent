
package view;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import javafx.scene.text.Font;
import model.User;

import java.util.Objects;
public class FXMLUserInfoMenuController {
    public Label userName;
    public Label factionName;
    public Label deckCardsNumber;
    public Label deckUnitNumber;
    public Label deckSpecialNumber;
    public Label deckHeroesNumber;
    public Label deckPower;
    @FXML
    public void initialize(){
        User currentUser = PreGameMenu.getCurrentInPreGameUser();
        userName.setText(currentUser.getUsername());
        factionName.setText(currentUser.getDeck().getFaction());
        deckCardsNumber.setText(String.valueOf(currentUser.getDeck().getDeck().size()));
        deckUnitNumber.setText(String.valueOf(currentUser.getDeck().numberOfUnitCardsInThisDeck()));
        deckSpecialNumber.setText(String.valueOf(currentUser.getDeck().numberOfSpecialCardsInThisDeck()));
        deckHeroesNumber.setText(String.valueOf(currentUser.getDeck().numberOfHeroCardsInThisDeck()));
        deckPower.setText(String.valueOf(currentUser.getDeck().calculateDeckPower()));
    }
}

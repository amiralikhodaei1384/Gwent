package view;

import model.Game;
import javafx.scene.control.Alert;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import model.*;

import java.util.Random;

public class FXMLPreGameMenuController {
    Random random = new Random();
//    public void setLoggedInUserLable(){
//        if (User.getLoggedInUser()!=null){
//            loggedInUser.setText(User.getLoggedInUser().getUsername());
//        }
//        loggedInUser.setText("null");
//    }
//    public void updateText(MouseEvent mouseEvent) {
//        setLoggedInUserLable();
//    }
    public void showFactionMouseClicked(MouseEvent mouseEvent){
        FXMLPreGameShowFactionMenu showFactionMenu = new FXMLPreGameShowFactionMenu();
        try {
            showFactionMenu.start(new Stage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public void selectCardsOnMouseClicked(MouseEvent mouseEvent) {
        FXMLPreGameSelectCardsMenu fxmlSelectCards = new FXMLPreGameSelectCardsMenu();
        try {
            fxmlSelectCards.start(new Stage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void showDeckOnMouseClicked(MouseEvent mouseEvent) {
        FXMLPreGameShowDeckMenu fxmlShowDeck = new FXMLPreGameShowDeckMenu();
        try {
            fxmlShowDeck.start(new Stage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void selectFactionOnMouseClicked(MouseEvent mouseEvent) {
        FXMLPreGameSelectFactionMenu selectFaction = new FXMLPreGameSelectFactionMenu();
        try {
            selectFaction.start(new Stage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void changeTurnOnMouseClicked(MouseEvent mouseEvent) {
        if (PreGameMenu.getCurrentInPreGameUser().getDeck().numberOfUnitCardsInThisDeck()>=12 &&
            PreGameMenu.getCurrentInPreGameUser().getDeck().numberOfSpecialCardsInThisDeck()<=10){
        User temp = PreGameMenu.getCurrentInPreGameUser();
        PreGameMenu.setCurrentInPreGameUser(
                PreGameMenu.getNotTurnPreGameUser());
        PreGameMenu.setNotTurnPreGameUser(temp);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("new current user in preGame menu is : "+
                PreGameMenu.getCurrentInPreGameUser().getUsername());
        alert.show();}
        else if (PreGameMenu.getCurrentInPreGameUser().getDeck().numberOfUnitCardsInThisDeck()<12){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("number of unit cards is less than 22"+
                     "\nnumber of unit cards : "+PreGameMenu.getCurrentInPreGameUser().getDeck().numberOfUnitCardsInThisDeck());
            alert.show();
        }
        else if (PreGameMenu.getCurrentInPreGameUser().getDeck().numberOfSpecialCardsInThisDeck()>10){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("number of special cards is more than 10"+
                    "\nnumber of unit cards : "+PreGameMenu.getCurrentInPreGameUser().getDeck().numberOfSpecialCardsInThisDeck());
            alert.show();
        }
    }

    public void startGame(MouseEvent mouseEvent) throws Exception {
        Game game = new Game(PreGameMenu.getCurrentInPreGameUser() , PreGameMenu.getNotTurnPreGameUser());
        game.setTurn(game.getStarter());
        game.setNotturn(game.getOpponent());
        Side side = new Side();
        side.setPlayer(PreGameMenu.getCurrentInPreGameUser());
        PreGameMenu.getCurrentInPreGameUser().setSide(side);
        Side side1 = new Side();
        side1.setPlayer(PreGameMenu.getNotTurnPreGameUser());
        /////////
//        PreGameMenu.getNotTurnPreGameUser().getDeck().setFaction("Skellige");
//        PreGameMenu.getNotTurnPreGameUser().getDeck().setLeader(new LeaderCard("King Bran"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SkelligeUnitCard("Kambi"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SkelligeUnitCard("Berserker"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SkelligeUnitCard("Svanrige"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SkelligeUnitCard("Udalryk"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SkelligeUnitCard("Young Berserker"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SkelligeUnitCard("Draig Bon-Dhu"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SpecialCard("Mardoeme"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SpecialCard("Decoy"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new NeutralUnitCard("Mysterious Elf"));
//        PreGameMenu.getNotTurnPreGameUser()
//                .getDeck().getDeck().add(new SkelligeUnitCard("Olaf"));
        /////////
//        PreGameMenu.getCurrentInPreGameUser().getDeck().setFaction("Northern Realms");
//        PreGameMenu.getCurrentInPreGameUser().getDeck().setLeader(new LeaderCard("Son of Medell"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new SpecialCard("Biting Frost"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new SpecialCard("Impenetrable fog"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new SpecialCard("Torrential Rain"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new NeutralUnitCard("Dandelion"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new NorthernRealmsUnitCard("Catapult"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new NorthernRealmsUnitCard("Catapult"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new NorthernRealmsUnitCard("Ballista"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new MonstersUnitCard("Vampire:Bruxa"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new MonstersUnitCard("Vampire:Bruxa"));
//        PreGameMenu.getCurrentInPreGameUser()
//                .getDeck().getDeck().add(new MonstersUnitCard("Vampire:Bruxa"));
        /////////
        PreGameMenu.getNotTurnPreGameUser().setSide(side1);
        side.setDeck(PreGameMenu.getCurrentInPreGameUser().getDeck());
        side1.setDeck(PreGameMenu.getNotTurnPreGameUser().getDeck());
        setInHandCards();
        side.setLeader(side.getPlayer().getDeck().getLeader());
        side1.setLeader(side1.getPlayer().getDeck().getLeader());
        GameMenu gameMenu = new GameMenu(game);
        game.gameMenu = gameMenu;
        gameMenu.start(new Stage());
    }

    private void setInHandCards() {
        User user = PreGameMenu.getCurrentInPreGameUser();
        User user1 = PreGameMenu.getNotTurnPreGameUser();
        for (int i = 0; i < 10; i++) {
            int j = random.nextInt(user.getSide().getCurrentSavedDeckOut().getDeck().size());
            user.getSide().getInHandCards().add(user.getSide().getCurrentSavedDeckOut().getDeck().get(j));
            user.getSide().getCurrentSavedDeckOut().getDeck().remove(j);
        }
        for (int i = 0; i < 10; i++) {
            int j = random.nextInt(user1.getSide().getCurrentSavedDeckOut().getDeck().size());
            user1.getSide().getInHandCards().add(user1.getSide().getCurrentSavedDeckOut().getDeck().get(j));
            user1.getSide().getCurrentSavedDeckOut().getDeck().remove(j);
        }

    }

    public void userInfoOnMouseClicked(MouseEvent mouseEvent) {
     FXMLUserInfoMenu fxmlUserInfoMenu = new FXMLUserInfoMenu();
        try {
            fxmlUserInfoMenu.start(new Stage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void saveDeckOnMouseClicked(MouseEvent mouseEvent) {
           FXMLSaveDeckMenu fxmlSaveDeckMenu = new FXMLSaveDeckMenu();
        try {
            fxmlSaveDeckMenu.start(new Stage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void loadDeckOnMouseClicked(MouseEvent mouseEvent) {
        FXMLLoadDeckMenu fxmlLoadDeckMenu = new FXMLLoadDeckMenu();
        try {
            fxmlLoadDeckMenu.start(new Stage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

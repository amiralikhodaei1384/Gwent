package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.*;

import java.util.Objects;

public class FXMLPreGameSelectCardsMenu extends Application {
    public Label monsterLabel;
    public Label northernRealmsLabel;
    public Label scoiataelLabel;
    public Label skelligeLabel;
    public Label nilfgaardLabel;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        TilePane imagePane = new TilePane();
        imagePane.setHgap(10);
        imagePane.setVgap(10);
        setImagesOnTilePane(imagePane);


        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(imagePane);
        scrollPane.setFitToWidth(true);

        // Create the scene
        Scene scene = new Scene(scrollPane, 600, 400);

        stage.centerOnScreen();
        stage.setResizable(true);
        stage.setScene(scene);
        stage.show();
    }
    private BackgroundImage createBackgroundImage () {
        Image image = new Image(Objects.requireNonNull(
                GameMenu.class.getResource(
                        "/assets/preGameBackGround.jfif")).toExternalForm(), 600 ,400, false, false);
        return new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
    }

    private void setImagesOnTilePane(TilePane imagePane) {

        User user = PreGameMenu.getCurrentInPreGameUser();

        if (user.getDeck().getFaction().equals("Monsters"))
            setMonsterOnTilePane(imagePane);

        if (user.getDeck().getFaction().equals("Nilfgaard"))
            setNilfgaardOnTilePane(imagePane);

        if (user.getDeck().getFaction().equals("Northern Realms"))
            setNorthernRealmsOnTilePane(imagePane);

        if (user.getDeck().getFaction().equals("Scoiatael"))
            setScoiataelOnTilePane(imagePane);

        if (user.getDeck().getFaction().equals("Skellige"))
            setSkelligeOnTilePane(imagePane);

    }


    private void createMonsterUnitImageObject(TilePane imagePane, String name) {
        MonstersUnitCard o = new MonstersUnitCard(name);
        imagePane.getChildren().add(o);
        o.setOnMouseClicked(mouseEvent -> {
            unitCardSelected( o);
        });
    }

    private void createNilfgaardUnitImageObject(TilePane imagePane, String name) {
        NilfgaardUintCard o = new NilfgaardUintCard(name);
        imagePane.getChildren().add(o);
        o.setOnMouseClicked(mouseEvent -> {

            unitCardSelected( o);

        });
    }
    private void createNorthernRealmsUnitImageObject(TilePane imagePane, String name) {
        NorthernRealmsUnitCard o = new NorthernRealmsUnitCard(name);
        imagePane.getChildren().add(o);
        o.setOnMouseClicked(mouseEvent -> {
            unitCardSelected( o);
        });
    }
    private void createScoiataelUnitImageObject(TilePane imagePane, String name) {
        ScoiataelUnitCard o = new ScoiataelUnitCard(name);
        imagePane.getChildren().add(o);
        o.setOnMouseClicked(mouseEvent -> {
            unitCardSelected(o);
        });
    }
    private void createSkelligeUnitImageObject(TilePane imagePane, String name) {
        SkelligeUnitCard o = new SkelligeUnitCard(name);
        imagePane.getChildren().add(o);
        o.setOnMouseClicked(mouseEvent -> {
            unitCardSelected( o);
        });
    }
    private void createSkelligeSpecialImageObject(TilePane imagePane, String name) {
        SpecialCard o = new SpecialCard(name);
        imagePane.getChildren().add(o);
        o.setOnMouseClicked(mouseEvent -> {
            specialCardSelected(o);
        });
    }
    private void createNeutralSpecialImageObject(TilePane imagePane, String name) {
        SpecialCard o = new SpecialCard(name);
        imagePane.getChildren().add(o);
        o.setOnMouseClicked(mouseEvent -> {
            specialCardSelected(o);
        });
    }
    private void createNeutralUnitImageObject(TilePane imagePane, String name) {
        NeutralUnitCard o = new NeutralUnitCard(name);
        imagePane.getChildren().add(o);
        o.setOnMouseClicked(mouseEvent -> {
            unitCardSelected( o);
        });
    }

    private void createLeaderImageObject(TilePane imagePane, String name) {
        LeaderCard object = new LeaderCard(name);
        imagePane.getChildren().add(object);
        object.setOnMouseClicked(mouseEvent -> {
            LeaderCardSelected(object);
        });
    }

    private void LeaderCardSelected( LeaderCard object) {
        User user = PreGameMenu.getCurrentInPreGameUser();
        user.getDeck().setLeader(object);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("leader has been replaced successfully");
        alert.show();
    }
    private void specialCardSelected(SpecialCard specialCard){
        User user = PreGameMenu.getCurrentInPreGameUser();
        int numberOfCardInDeck = 0 ;
        if (user.getDeck() != null){
            numberOfCardInDeck = user.getDeck().numberOfACardInDeck(specialCard.getCardName());}
        int maxNumber = specialCard.getNumberOfCardsInGame();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        if (numberOfCardInDeck>=maxNumber){
            alert.setContentText("number of this card in deck is maximum");
            alert.show();
        }else {
          SpecialCard newlyAddedCard = new SpecialCard(specialCard.getCardName());
            user.getDeck().getDeck().add(newlyAddedCard);
            alert.setContentText(newlyAddedCard.getCardName()+" special card is added to deck");
            alert.show();
        }
    }

    private void unitCardSelected( UnitCard object) {
      User user = PreGameMenu.getCurrentInPreGameUser();
        int numberOfCardInDeck = 0 ;
        if (user.getDeck() != null){
      numberOfCardInDeck = user.getDeck().numberOfACardInDeck(object.getCardName());}
     int maxNumber = object.getNumberOfCardsInGame();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
     if (numberOfCardInDeck>=maxNumber){
         alert.setContentText("number of this card in deck is maximum");
         alert.show();
     }else {
         if (object.getFaction().equals("Monsters")){
             MonstersUnitCard newlyAddedCard = new MonstersUnitCard(object.getCardName());
             user.getDeck().getDeck().add(newlyAddedCard);
             alert.setContentText(newlyAddedCard.getCardName()+" is added to deck");
             alert.show();
         }
        else if (object.getFaction().equals("Nilfgaard")){
             NilfgaardUintCard newlyAddedCard = new NilfgaardUintCard(object.getCardName());
             user.getDeck().getDeck().add(newlyAddedCard);
             alert.setContentText(newlyAddedCard.getCardName()+" is added to deck");
             alert.show();
         }
      else if (object.getFaction().equals("Northern Realms")){
             NorthernRealmsUnitCard newlyAddedCard = new NorthernRealmsUnitCard(object.getCardName());
             user.getDeck().getDeck().add(newlyAddedCard);
             alert.setContentText(newlyAddedCard.getCardName()+" is added to deck");
             alert.show();
         }
      else if (object.getFaction().equals("Scoiatael")){
             ScoiataelUnitCard newlyAddedCard = new ScoiataelUnitCard(object.getCardName());
             user.getDeck().getDeck().add(newlyAddedCard);
             alert.setContentText(newlyAddedCard.getCardName()+" is added to deck");
             alert.show();
         }
      else if (object.getFaction().equals("Neutral")) {
             NeutralUnitCard newlyAddedCard = new NeutralUnitCard(object.getCardName());
             user.getDeck().getDeck().add(newlyAddedCard);
             alert.setContentText(newlyAddedCard.getCardName()+" is added to deck");
             alert.show();
      } else{
             SkelligeUnitCard newlyAddedCard = new SkelligeUnitCard(object.getCardName());
             user.getDeck().getDeck().add(newlyAddedCard);
             alert.setContentText(newlyAddedCard.getCardName()+" is added to deck");
             alert.show();
         }

     }
    }

    private void setMonsterOnTilePane(TilePane imagePane) {
        //leaders
        createLeaderImageObject(imagePane, "Bringer of death");
        createLeaderImageObject(imagePane, "King of the Wild Hunt");
        createLeaderImageObject(imagePane, "Destroyer of Worlds");
        createLeaderImageObject(imagePane, "Commander of the Red Riders");
        createLeaderImageObject(imagePane, "The Treacherous");
        //monster units
        createMonsterUnitImageObject(imagePane, "Draug");
        createMonsterUnitImageObject(imagePane, "Leshen");
        createMonsterUnitImageObject(imagePane, "Kayran");
        createMonsterUnitImageObject(imagePane, "Toad");
        createMonsterUnitImageObject(imagePane, "Archas Behemoth");
        createMonsterUnitImageObject(imagePane, "Crone:Weavess");
        createMonsterUnitImageObject(imagePane, "Crone:Whispess");
        createMonsterUnitImageObject(imagePane, "Earth Elemental");
        createMonsterUnitImageObject(imagePane, "Fiend");
        createMonsterUnitImageObject(imagePane, "Fire Elemental");
        createMonsterUnitImageObject(imagePane, "Forktail");
        createMonsterUnitImageObject(imagePane, "Grave Hag");
        createMonsterUnitImageObject(imagePane, "griffin");
        createMonsterUnitImageObject(imagePane, "Ice Giant");
        createMonsterUnitImageObject(imagePane, "Plague Maiden");
        createMonsterUnitImageObject(imagePane, "Vampire:Katakan");
        createMonsterUnitImageObject(imagePane, "Werewolf");
        createMonsterUnitImageObject(imagePane, "Arachas");
        createMonsterUnitImageObject(imagePane, "Vampire:Bruxa");
        createMonsterUnitImageObject(imagePane, "Vampire:Ekimmara");
        createMonsterUnitImageObject(imagePane, "Vampire:Fleder");
        createMonsterUnitImageObject(imagePane, "Vampire:Garkain");
        createMonsterUnitImageObject(imagePane, "Cockatrice");
        createMonsterUnitImageObject(imagePane, "Endrega");
        createMonsterUnitImageObject(imagePane, "Foglet");
        createMonsterUnitImageObject(imagePane, "Harpy");
        createMonsterUnitImageObject(imagePane, "Nekker");
        createMonsterUnitImageObject(imagePane, "Wyvern");
        createMonsterUnitImageObject(imagePane, "Ghoul");
        //neutral
        createNeutralUnitImageObject(imagePane,"Dandelion");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm Darkness");
        createNeutralUnitImageObject(imagePane,"Mysterious Elf");
        createNeutralUnitImageObject(imagePane,"Olgierd Von Everc");
        createNeutralUnitImageObject(imagePane,"Triss Merigold");
        createNeutralUnitImageObject(imagePane,"Yennefer of Vengeberg");
        createNeutralUnitImageObject(imagePane,"Zoltan Chivay");
        //neutral special cards
        createNeutralSpecialImageObject(imagePane,"Decoy");
        createNeutralSpecialImageObject(imagePane,"Biting Frost");
        createNeutralSpecialImageObject(imagePane,"Impenetrable fog");
        createNeutralSpecialImageObject(imagePane,"Torrential Rain");
    }

    private void setScoiataelOnTilePane(TilePane imagePane) {
        createLeaderImageObject(imagePane, "Queen of Dol Blathanna");
        createLeaderImageObject(imagePane, "The Beautiful");
        createLeaderImageObject(imagePane, "Daisy of the Valley");
        createLeaderImageObject(imagePane, "Pureblood Elf");
        createLeaderImageObject(imagePane, "Hope of the Aen Seidhe");
        //monster units
        createScoiataelUnitImageObject(imagePane, "Elven Skirmisher");
        createScoiataelUnitImageObject(imagePane, "Yaevinn");
        createScoiataelUnitImageObject(imagePane, "Ciaran aep");
        createScoiataelUnitImageObject(imagePane, "Dennis Cranmer");
        createScoiataelUnitImageObject(imagePane, "Dol Blathanna Scout");
        createScoiataelUnitImageObject(imagePane, "Dol Blathanna Archer");
        createScoiataelUnitImageObject(imagePane, "Dwarven Skirmisher");
        createScoiataelUnitImageObject(imagePane, "Havekar Healer");
        createScoiataelUnitImageObject(imagePane, "Havekar Smuggler");
        createScoiataelUnitImageObject(imagePane, "Ida Emean aep");
        createScoiataelUnitImageObject(imagePane, "Riordain");
        createScoiataelUnitImageObject(imagePane, "Toruviel");
        createScoiataelUnitImageObject(imagePane, "Virhedd Brigade Recruit");
        createScoiataelUnitImageObject(imagePane, "Virhedd Brigade Veteran");
        createScoiataelUnitImageObject(imagePane, "Milva");
        createScoiataelUnitImageObject(imagePane, "Seasenthessis");
        createScoiataelUnitImageObject(imagePane, "Schirru");
        createScoiataelUnitImageObject(imagePane, "Eithne");
        createScoiataelUnitImageObject(imagePane, "Isengrim Faoiltiarna");
        //neutral
        createNeutralUnitImageObject(imagePane,"Dandelion");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm Darkness");
        createNeutralUnitImageObject(imagePane,"Mysterious Elf");
        createNeutralUnitImageObject(imagePane,"Olgierd Von Everc");
        createNeutralUnitImageObject(imagePane,"Triss Merigold");
        createNeutralUnitImageObject(imagePane,"Yennefer of Vengeberg");
        createNeutralUnitImageObject(imagePane,"Zoltan Chivay");
        //neutral special cards
        createNeutralSpecialImageObject(imagePane,"Decoy");
        createNeutralSpecialImageObject(imagePane,"Biting Frost");
        createNeutralSpecialImageObject(imagePane,"Impenetrable fog");
        createNeutralSpecialImageObject(imagePane,"Torrential Rain");


    }

    private void setNorthernRealmsOnTilePane(TilePane imagePane) {
        //leaders
        createLeaderImageObject(imagePane, "The Siegemaster");
        createLeaderImageObject(imagePane, "The Steel-forged");
        createLeaderImageObject(imagePane, "King of Temeria");
        createLeaderImageObject(imagePane, "Lord Commander of the North");
        createLeaderImageObject(imagePane, "Son of Medell");
        //monster units
        createNorthernRealmsUnitImageObject(imagePane, "Ballista");
        createNorthernRealmsUnitImageObject(imagePane, "Catapult");
        createNorthernRealmsUnitImageObject(imagePane, "Dragon Hunter");
        createNorthernRealmsUnitImageObject(imagePane, "Dun Banner Medic");
        createNorthernRealmsUnitImageObject(imagePane, "Esterad Thyssen");
        createNorthernRealmsUnitImageObject(imagePane, "John Natalis");
        createNorthernRealmsUnitImageObject(imagePane, "Kaedweni Siege Expert");
        createNorthernRealmsUnitImageObject(imagePane, "Phillippa Eilhart");
        createNorthernRealmsUnitImageObject(imagePane, "Poor Fucking Infantry");
        createNorthernRealmsUnitImageObject(imagePane, "Prince Stennis");
        createNorthernRealmsUnitImageObject(imagePane, "Redanian Foot Soldier");
        createNorthernRealmsUnitImageObject(imagePane, "Sabrina Glevissing");
        createNorthernRealmsUnitImageObject(imagePane, "Siege Tower");
        createNorthernRealmsUnitImageObject(imagePane, "Siegfried of Denesle");
        createNorthernRealmsUnitImageObject(imagePane, "Sigismund Dijkstra");
        createNorthernRealmsUnitImageObject(imagePane, "Sile de Tansarville");
        createNorthernRealmsUnitImageObject(imagePane, "Thaler");
        createNorthernRealmsUnitImageObject(imagePane, "Vernon Roche");
        createNorthernRealmsUnitImageObject(imagePane, "Ves");
        createNorthernRealmsUnitImageObject(imagePane, "Yarpen Zirgrin");
        //neutral
        createNeutralUnitImageObject(imagePane,"Dandelion");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm Darkness");
        createNeutralUnitImageObject(imagePane,"Mysterious Elf");
        createNeutralUnitImageObject(imagePane,"Olgierd Von Everc");
        createNeutralUnitImageObject(imagePane,"Triss Merigold");
        createNeutralUnitImageObject(imagePane,"Yennefer of Vengeberg");
        createNeutralUnitImageObject(imagePane,"Zoltan Chivay");
        //neutral special cards
        createNeutralSpecialImageObject(imagePane,"Decoy");
        createNeutralSpecialImageObject(imagePane,"Biting Frost");
        createNeutralSpecialImageObject(imagePane,"Impenetrable fog");
        createNeutralSpecialImageObject(imagePane,"Torrential Rain");

    }

    private void setNilfgaardOnTilePane(TilePane imagePane) {
        //leaders
        createLeaderImageObject(imagePane, "The White Flame");
        createLeaderImageObject(imagePane, "His Imperial Majesty");
        createLeaderImageObject(imagePane, "Emperor of Nilfgaard");
        createLeaderImageObject(imagePane, "The Relentless");
        createLeaderImageObject(imagePane, "Invader of the North");
        //monster units
        createNilfgaardUnitImageObject(imagePane, "Impera Brigade Guard");
        createNilfgaardUnitImageObject(imagePane, "Stefan Skellen");
        createNilfgaardUnitImageObject(imagePane, "Young Emissary");
        createNilfgaardUnitImageObject(imagePane, "Cahir Mawr Dyffryn aep Ceallach");
        createNilfgaardUnitImageObject(imagePane, "Vattir de Rideaux");
        createNilfgaardUnitImageObject(imagePane, "Menno Coehorn");
        createNilfgaardUnitImageObject(imagePane, "Puttkammer");
        createNilfgaardUnitImageObject(imagePane, "Black Infantry Archer");
        createNilfgaardUnitImageObject(imagePane, "Tibor Eggebracht");
        createNilfgaardUnitImageObject(imagePane, "Renuald aep Matsen");
        createNilfgaardUnitImageObject(imagePane, "Fringilla Vigo");
        createNilfgaardUnitImageObject(imagePane, "Rotten Mangonel");
        createNilfgaardUnitImageObject(imagePane, "Zerrikanian Fire Scorpian");
        createNilfgaardUnitImageObject(imagePane, "Siege Engineer");
        createNilfgaardUnitImageObject(imagePane, "Morvran Voorhis");
        createNilfgaardUnitImageObject(imagePane, "Cynthia");
        createNilfgaardUnitImageObject(imagePane, "Etolian Auxiliary Archers");
        createNilfgaardUnitImageObject(imagePane, "Menno Coehoorn");
        createNilfgaardUnitImageObject(imagePane, "Nausicaa Cavalry Rider");
        createNilfgaardUnitImageObject(imagePane, "Siege Technician");
        createNilfgaardUnitImageObject(imagePane, "Sweers");
        createNilfgaardUnitImageObject(imagePane, "Vanhemar");
        createNilfgaardUnitImageObject(imagePane, "Vreemde");
        //neutral
        createNeutralUnitImageObject(imagePane,"Dandelion");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm Darkness");
        createNeutralUnitImageObject(imagePane,"Mysterious Elf");
        createNeutralUnitImageObject(imagePane,"Olgierd Von Everc");
        createNeutralUnitImageObject(imagePane,"Triss Merigold");
        createNeutralUnitImageObject(imagePane,"Yennefer of Vengeberg");
        createNeutralUnitImageObject(imagePane,"Zoltan Chivay");
        //neutral special cards
        createNeutralSpecialImageObject(imagePane,"Decoy");
        createNeutralSpecialImageObject(imagePane,"Biting Frost");
        createNeutralSpecialImageObject(imagePane,"Impenetrable fog");
        createNeutralSpecialImageObject(imagePane,"Torrential Rain");
    }

    private void setSkelligeOnTilePane(TilePane imagePane) {
        createLeaderImageObject(imagePane, "King Bran");
        createLeaderImageObject(imagePane, "Crach an Craite");
        //skellige special object
        createSkelligeSpecialImageObject(imagePane,"Mardoeme");
        //monster units
        createSkelligeUnitImageObject(imagePane, "Berserker");
        createSkelligeUnitImageObject(imagePane, "Vidkaarl");
        createSkelligeUnitImageObject(imagePane, "Svanrige");
        createSkelligeUnitImageObject(imagePane, "Udalryk");
        createSkelligeUnitImageObject(imagePane, "Donar an Hinder");
        createSkelligeUnitImageObject(imagePane, "Clan An Craite");
        createSkelligeUnitImageObject(imagePane, "Madman Lugos");
        createSkelligeUnitImageObject(imagePane, "Cerys");
        createSkelligeUnitImageObject(imagePane, "Kambi");
        createSkelligeUnitImageObject(imagePane, "Birna Bran");
        createSkelligeUnitImageObject(imagePane, "Clan Drummond Shieldmaiden");
        createSkelligeUnitImageObject(imagePane, "Clan Dimun Pirate");
        createSkelligeUnitImageObject(imagePane, "Clan Brokvar Archer");
        createSkelligeUnitImageObject(imagePane, "Ermion");
        createSkelligeUnitImageObject(imagePane, "Hjalmar");
        createSkelligeUnitImageObject(imagePane, "Young Berserker");
        createSkelligeUnitImageObject(imagePane, "Young Vidkaarl");
        createSkelligeUnitImageObject(imagePane, "Light Longship");
        createSkelligeUnitImageObject(imagePane, "War Longship");
        createSkelligeUnitImageObject(imagePane, "Draig Bon-Dhu");
        createSkelligeUnitImageObject(imagePane, "Olaf");
        //neutral
        createNeutralUnitImageObject(imagePane,"Dandelion");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm");
        createNeutralUnitImageObject(imagePane,"Gaunter O'Dimm Darkness");
        createNeutralUnitImageObject(imagePane,"Mysterious Elf");
        createNeutralUnitImageObject(imagePane,"Olgierd Von Everc");
        createNeutralUnitImageObject(imagePane,"Triss Merigold");
        createNeutralUnitImageObject(imagePane,"Yennefer of Vengeberg");
        createNeutralUnitImageObject(imagePane,"Zoltan Chivay");
        //neutral special cards
        createNeutralSpecialImageObject(imagePane,"Decoy");
        createNeutralSpecialImageObject(imagePane,"Biting Frost");
        createNeutralSpecialImageObject(imagePane,"Impenetrable fog");
        createNeutralSpecialImageObject(imagePane,"Torrential Rain");
    }
}

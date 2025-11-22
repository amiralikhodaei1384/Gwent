package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.*;

import java.util.Objects;

public class FXMLPreGameShowDeckMenu extends Application {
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
       // imagePane.setBackground(new Background(createBackgroundImage()));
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
        Deck deck = user.getDeck();
        if (deck.getDeck()!=null)
        for (Card card : deck.getDeck()) {
            //sets an imageView to every card which is in currentUser.getDeck().getDeck()
            //arraylist and shows it to Client and also adds a setOnClick to delete them
            // from show deck by clicking on their image
            setImageForEachCard(card,imagePane);
        }
    }

    private void setImageForEachCard(Card card,TilePane imagePane) {
        if (card.getFaction().equals("Monsters")){
            MonstersUnitCard monstersUnitCard = new MonstersUnitCard(card.getCardName());
            imagePane.getChildren().add(monstersUnitCard);
            monstersUnitCard.setOnMouseClicked(mouseEvent -> {
                PreGameMenu.getCurrentInPreGameUser().getDeck().getDeck().remove(card);
                imagePane.getChildren().remove(monstersUnitCard);
            });
        }
       else if (card.getFaction().equals("Nilfgaard")){
            if (card.getCardType().equals("Special")){
                SpecialCard specialCard = new SpecialCard(card.getCardName());
                imagePane.getChildren().add(specialCard);
                specialCard.setOnMouseClicked(mouseEvent -> {
                    PreGameMenu.getCurrentInPreGameUser().
                            getDeck().getDeck().remove(card);
                    imagePane.getChildren().remove(specialCard);
                });
            }
            else {
                NilfgaardUintCard nilfgaardUintCard = new NilfgaardUintCard(card.getCardName());
                imagePane.getChildren().add(nilfgaardUintCard);
                nilfgaardUintCard.setOnMouseClicked(mouseEvent -> {
                    PreGameMenu.getCurrentInPreGameUser().getDeck().getDeck().remove(card);
                    imagePane.getChildren().remove(nilfgaardUintCard);
                });
            }
        }
      else   if (card.getFaction().equals("Northern Realms")){
            if (card.getCardType().equals("Special")){
                SpecialCard specialCard = new SpecialCard(card.getCardName());
                imagePane.getChildren().add(specialCard);
                specialCard.setOnMouseClicked(mouseEvent -> {
                    PreGameMenu.getCurrentInPreGameUser().
                            getDeck().getDeck().remove(card);
                    imagePane.getChildren().remove(specialCard);
                });
            }
            else {
                NorthernRealmsUnitCard northernRealmsUnitCard = new NorthernRealmsUnitCard(card.getCardName());
                imagePane.getChildren().add(northernRealmsUnitCard);
                northernRealmsUnitCard.setOnMouseClicked(mouseEvent -> {
                    PreGameMenu.getCurrentInPreGameUser().getDeck().getDeck().remove(card);
                    imagePane.getChildren().remove(northernRealmsUnitCard);
                });
            }
        }
      else   if (card.getFaction().equals("Skellige")){
            if (card.getCardType().equals("Special")){
                SpecialCard specialCard = new SpecialCard(card.getCardName());
                imagePane.getChildren().add(specialCard);
                specialCard.setOnMouseClicked(mouseEvent -> {
                    PreGameMenu.getCurrentInPreGameUser().
                            getDeck().getDeck().remove(card);
                    imagePane.getChildren().remove(specialCard);
                });
            }
            else {
            SkelligeUnitCard skelligeUnitCard = new SkelligeUnitCard(card.getCardName());
            imagePane.getChildren().add(skelligeUnitCard);
            skelligeUnitCard.setOnMouseClicked(mouseEvent -> {
                PreGameMenu.getCurrentInPreGameUser().getDeck().getDeck().remove(card);
                imagePane.getChildren().remove(skelligeUnitCard);
            });}
        }
      else   if (card.getFaction().equals("Scoiatael")){
            if (card.getCardType().equals("Special")){
                SpecialCard specialCard = new SpecialCard(card.getCardName());
                imagePane.getChildren().add(specialCard);
                specialCard.setOnMouseClicked(mouseEvent -> {
                    PreGameMenu.getCurrentInPreGameUser().
                            getDeck().getDeck().remove(card);
                    imagePane.getChildren().remove(specialCard);
                });
            }
            else {
            ScoiataelUnitCard scoiataelUnitCard = new ScoiataelUnitCard(card.getCardName());
            imagePane.getChildren().add(scoiataelUnitCard);
            scoiataelUnitCard.setOnMouseClicked(mouseEvent -> {
                PreGameMenu.getCurrentInPreGameUser().getDeck().getDeck().remove(card);
                imagePane.getChildren().remove(scoiataelUnitCard);
            });}
        }
      else   if (card.getFaction().equals("Neutral")){
          if (card.getCardType().equals("Special")){
              SpecialCard specialCard = new SpecialCard(card.getCardName());
              imagePane.getChildren().add(specialCard);
              specialCard.setOnMouseClicked(mouseEvent -> {
                  PreGameMenu.getCurrentInPreGameUser().
                          getDeck().getDeck().remove(card);
                  imagePane.getChildren().remove(specialCard);
              });
          }
          else {
            NeutralUnitCard neutralUnitCard = new NeutralUnitCard(card.getCardName());
            imagePane.getChildren().add(neutralUnitCard);
            neutralUnitCard.setOnMouseClicked(mouseEvent -> {
                PreGameMenu.getCurrentInPreGameUser().getDeck().getDeck().remove(card);
                imagePane.getChildren().remove(neutralUnitCard);
            });}
        }
    }
}

package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

import java.util.Objects;

public class SpecialCard extends Card{
    private int numberOfCardsInGame;
    public SpecialCard(String name){
        this.setHeight(124);
        this.setWidth(87);
        switch (name){
            case "Mardoeme":{
                this.cardName = "Mardoeme";
                this.cardType = "Special";
                this.numberOfCardsInGame = 3;
                this.faction = "Skellige";
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/SpecialMardoeme.jpg")).toExternalForm())));
                break;
            }
            case "Decoy":{
                this.cardName = "Decoy";
                this.cardType = "Special";
                this.numberOfCardsInGame = 3;
                this.faction = "Neutral";
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/SpecialDecoy.jpg")).toExternalForm())));
                break;
            }
            case "Biting Frost":{
                this.cardName = "Biting Frost";
                this.cardType = "Special";
                this.positionOnBoard = "weather";
                this.numberOfCardsInGame = 3;
                this.faction = "Neutral";
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/SpecialBitingFrost.jpg")).toExternalForm())));
                break;
            }
            case "Impenetrable fog":{
                this.cardName = "Impenetrable fog";
                this.cardType = "Special";
                this.numberOfCardsInGame = 3;
                this.faction = "Neutral";
                this.positionOnBoard = "weather";
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/SpecialImpenetrableFog.jpg")).toExternalForm())));
                break;
            }
            case "Torrential Rain":{
                this.cardName = "Torrential Rain";
                this.cardType = "Special";
                this.numberOfCardsInGame = 3;
                this.faction = "Neutral";
                this.positionOnBoard = "weather";
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/SpecialTorrentialRain.jpg")).toExternalForm())));
                break;
            }

        }
    }

    public int getNumberOfCardsInGame() {
        return this.numberOfCardsInGame;
    }
    public void setPower(int power) {
        this.power += power;
    }
    public void setConstPower (int inputpower) {
        this.power = inputpower;
    }

    public void setNumberOfCardsInGame(int nubmerOfCardsInGame) {
        this.numberOfCardsInGame = nubmerOfCardsInGame;
    }
}

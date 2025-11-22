package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

import java.util.Objects;

public class NeutralUnitCard extends UnitCard {
    public NeutralUnitCard(String name){
        this.faction = "Neutral";
        this.cardType = "unit";
        this.setHeight(124);
        this.setWidth(87);
        switch (name){
            case "Dandelion":{
                this.cardName = "Dandelion";
                this.isItHero = false;
                this.ability = "Commander's Horn";
                this.positionOnBoard="Closed";
                this.power = 2;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Dandelion.png")).toExternalForm())));
                break; }
            case "Emiel Regis":{
                this.cardName = "Emiel Regis";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Emielregis.png")).toExternalForm())));
                break;}
            case "Gaunter O'Dimm":{
                this.cardName = "Gaunter O'Dimm";
                this.isItHero = false;
                this.ability = "Muster";
                this.positionOnBoard="Siege";
                this.power = 2;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/gaunter.png")).toExternalForm())));
                break; }
            case "Gaunter O'Dimm Darkness":{
                this.cardName = "Gaunter O'Dimm Darkness";
                this.isItHero = false;
                this.ability = "Muster";
                this.positionOnBoard="Ranged";
                this.power = 4;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/gaunter_darkness.png")).toExternalForm())));
                break;}
            case "Mysterious Elf":{
                this.cardName = "Mysterious Elf";
                this.isItHero = true;
                this.ability = "Spy";
                this.positionOnBoard="Closed";
                this.power = 0;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Mysterios Elf.png")).toExternalForm())));
                break;}
            case "Olgierd Von Everc":{
                this.cardName = "Olgierd Von Everc";
                this.isItHero = false;
                this.ability = "Morale Boost";
                this.positionOnBoard="Agile";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/OlgierdVon.png")).toExternalForm())));
                break;}
            case "Triss Merigold":{
                this.cardName = "Triss Merigold";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 7;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/triss.png")).toExternalForm())));
                break; }
            case "Villentretenmerth":{
                this.cardName = "Villentretenmerth";
                this.isItHero = false;
                this.ability = "Scorch";
                this.positionOnBoard="Closed";
                this.power = 7;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Villentretenmerth.png")).toExternalForm())));
                break;}
            case "Yennefer of Vengeberg":{
                this.cardName = "Yennefer of Vengeberg";
                this.isItHero = true;
                this.ability = "Medic";
                this.positionOnBoard="Ranged";
                this.power = 7;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/YenneferOfVengerberg.png")).toExternalForm())));
                break;}
            case "Zoltan Chivay":{
                this.cardName = "Zoltan Chivay";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Zoltanchivay.png")).toExternalForm())));
                break; }
        }
        this.powercopy = this.power;
    }
    public String getFaction(){return this.faction;}
    public String getCardName(){return this.cardName;}
    public String getCardType(){return this.cardType;
    }

    public String getPositionOnBoard() {
        return this.positionOnBoard;
    }

    public String getAbility() {
        return this.ability;
    }

    public boolean isItHero() {
        return this.isItHero;
    }
    public int getPowercopy () {
        return powercopy;
    }

    public int getPower() {
        return this.power;
    }
    public void setPower(int power) {
        this.power += power;
    }
    public void setConstPower (int inputpower) {
        this.power = inputpower;
    }

    public int getNumberOfCardsInGame() {
        return this.numberOfCardsInGame;
    }
}

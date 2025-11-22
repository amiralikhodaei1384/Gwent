package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

import java.util.Objects;

public class ScoiataelUnitCard extends UnitCard {
    public ScoiataelUnitCard(String name){
        this.faction = "Scoiatael";
        this.cardType = "unit";
        this.setHeight(124);
        this.setWidth(87);
        switch (name){
            case "Elven Skirmisher":{
                this.cardName = "Elven Skirmisher";
                this.isItHero = false;
                this.ability = "Muster";
                this.positionOnBoard="Ranged";
                this.power = 2;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Elvenskishmer.png")).toExternalForm())));
                break; }
            case "Yaevinn":{
                this.cardName = "Yaevinn";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Agile";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Yaevinn.png")).toExternalForm())));
                break;}
            case "Ciaran aep":{
                this.cardName = "Ciaran aep";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Agile";
                this.power = 3;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Ciaranaep.png")).toExternalForm())));
                break; }
            case "Dennis Cranmer":{
                this.cardName = "Dennis Cranmer";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Denisscranmer.png")).toExternalForm())));
                break; }
            case "Dol Blathanna Scout":{
                this.cardName = "Dol Blathanna Scout";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Agile";
                this.power = 6;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Dolblathanascout.png")).toExternalForm())));
                break; }
            case "Dol Blathanna Archer":{
                this.cardName = "Dol Blathanna Archer";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Dolblathanaarcher.png")).toExternalForm())));
                break;}
            case "Dwarven Skirmisher":{
                this.cardName = "Dwarven Skirmisher";
                this.isItHero = false;
                this.ability = "Muster";
                this.positionOnBoard="Closed";
                this.power = 3;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Dwarnernskishmer.png")).toExternalForm())));
                break;}
            case "Havekar Healer":{
                this.cardName = "Havekar Healer";
                this.isItHero = false;
                this.ability = "Medic";
                this.positionOnBoard="Ranged";
                this.power = 0;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/HavekarHealer.png")).toExternalForm())));
                break; }
            case "Havekar Smuggler":{
                this.cardName = "Havekar Smuggler";
                this.isItHero = false;
                this.ability = "Muster";
                this.positionOnBoard="Closed";
                this.power = 5;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/havekar.png")).toExternalForm())));
                break; }
            case "Ida Emean aep":{
                this.cardName = "Ida Emean aep";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/IdaEmean.png")).toExternalForm())));
                break;}
            case "Riordain":{
                this.cardName = "Riordain";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 1;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Riordain.png")).toExternalForm())));
                break; }
            case "Toruviel":{
                this.cardName = "Toruviel";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 2;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/toruviel.png")).toExternalForm())));
                break;}
            case "Virhedd Brigade Recruit":{
                this.cardName = "Virhedd Brigade Recruit";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/veriheadrecruit.png")).toExternalForm())));
                break; }
            case "Virhedd Brigade Veteran":{
                this.cardName = "Virhedd Brigade Veteran";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Agile";
                this.power = 5;
                this.numberOfCardsInGame = 2;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/veriheadveteran.png")).toExternalForm())));
                break;}
            case "Milva":{
                this.cardName = "Milva";
                this.isItHero = false;
                this.ability = "Morale Boost";
                this.positionOnBoard="Ranged";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/milva.png")).toExternalForm())));
                break;}
            case "Seasenthessis":{
                this.cardName = "Seasenthessis";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Saenthessis.png")).toExternalForm())));
                break;}
            case "Schirru":{
                this.cardName = "Schirru";
                this.isItHero = false;
                this.ability = "Scorch";
                this.positionOnBoard="Siege";
                this.power = 8;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Schirro.png")).toExternalForm())));
                break;}
            case "Eithne":{
                this.cardName = "Eithne";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Eithne.png")).toExternalForm())));
                break;}
            case "Isengrim Faoiltiarna":{
                this.cardName = "Isengrim Faoiltiarna";
                this.isItHero = true;
                this.ability = "Morale Boost";
                this.positionOnBoard="Closed";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/isengrim.png")).toExternalForm())));
                break;}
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

    public int getPower() {
        return this.power;
    }
    public void setPower(int power) {
        this.power += power;
    }
    public void setConstPower (int inputpower) {
        this.power = inputpower;
    }
    public int getPowercopy () {
        return powercopy;
    }

    public int getNumberOfCardsInGame() {
        return this.numberOfCardsInGame;
    }

}

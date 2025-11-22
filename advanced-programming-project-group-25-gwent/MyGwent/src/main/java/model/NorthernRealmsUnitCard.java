package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

import java.util.Objects;

public class NorthernRealmsUnitCard extends UnitCard{
    public NorthernRealmsUnitCard(String name){
        this.faction = "Northern Realms";
        this.cardType = "unit";
        this.setHeight(124);
        this.setWidth(87);
        switch (name){
            case "Ballista" : {
                this.cardName = "Ballista";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Siege";
                this.power = 6;
                this.numberOfCardsInGame = 2;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Balista.png")).toExternalForm())));
                break; }
            case "Catapult" : {
                this.cardName = "Catapult";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard="Siege";
                this.power = 8;
                this.numberOfCardsInGame = 2;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Catapult.png")).toExternalForm())));
                break;}
            case "Dragon Hunter" : {
                this.cardName = "Dragon Hunter";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard="Ranged";
                this.power = 5;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Crinfrid.png")).toExternalForm())));
                break; }
            case "Dun Banner Medic" : {
                this.cardName = "Dun Banner Medic";
                this.isItHero = false;
                this.ability = "Medic";
                this.positionOnBoard="Siege";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Dunbannermedic.png")).toExternalForm())));
                break; }
            case "Esterad Thyssen" : {
                this.cardName = "Esterad Thyssen";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/esterad.png")).toExternalForm())));
                break; }
            case "John Natalis" : {
                this.cardName = "John Natalis";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Johnnathalis.png")).toExternalForm())));
                break; }
            case "Kaedweni Siege Expert" : {
                this.cardName = "Kaedweni Siege Expert";
                this.isItHero = false;
                this.ability = "Morale Boost";
                this.positionOnBoard="Siege";
                this.power = 1;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/kaedweni.png")).toExternalForm())));
                break; }
            case "Phillippa Eilhart" : {
                this.cardName = "Phillippa Eilhart";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Philipaeilheart.png")).toExternalForm())));
                break; }
            case "Poor Fucking Infantry" : {
                this.cardName = "Poor Fucking Infantry";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard="Closed";
                this.power = 1;
                this.numberOfCardsInGame = 4;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Poorfuckinginfantry.png")).toExternalForm())));
                break; }
            case "Prince Stennis" : {
                this.cardName = "Prince Stennis";
                this.isItHero = false;
                this.ability = "Spy";
                this.positionOnBoard="Closed";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/prince stennis.png")).toExternalForm())));
                break;}
            case "Redanian Foot Soldier" : {
                this.cardName = "Redanian Foot Soldier";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 1;
                this.numberOfCardsInGame = 2;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Redanianfootsolider.png")).toExternalForm())));
                break; }
            case "Sabrina Glevissing" : {
                this.cardName = "Sabrina Glevissing";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Sabrinaglavising.png")).toExternalForm())));
                break; }
            case "Siege Tower" : {
                this.cardName = "Siege Tower";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Siege";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Seigetower.png")).toExternalForm())));
                break; }
            case "Siegfried of Denesle" : {
                this.cardName = "Siegfried of Denesle";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Seigfried.png")).toExternalForm())));
                break;  }
            case "Sigismund Dijkstra" : {
                this.cardName = "Sigismund Dijkstra";
                this.isItHero = false;
                this.ability = "Spy";
                this.positionOnBoard="Closed";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Sigismund.png")).toExternalForm())));
                break; }
            case "Sile de Tansarville" : {
                this.cardName = "Sile de Tansarville";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard= "Ranged";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Siledetansalive.png")).toExternalForm())));
                break;  }
            case "Thaler" : {
                this.cardName = "Thaler";
                this.isItHero = false;
                this.ability =  "Spy";
                this.positionOnBoard="Siege";
                this.power = 1;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Thaler.png")).toExternalForm())));
                break; }
            case "Vernon Roche" : {
                this.cardName = "Vernon Roche";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Vernonbouche.png")).toExternalForm())));
                break;}
            case "Ves" : {
                this.cardName = "Ves";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Ves.png")).toExternalForm())));
                break; }
            case "Yarpen Zirgrin" : {
                this.cardName = "Yarpen Zirgrin";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 2;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Yarpenzigrin.png")).toExternalForm())));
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

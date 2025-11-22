package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

import java.util.Objects;

public class NilfgaardUintCard extends UnitCard{
    public NilfgaardUintCard(String name){
        this.cardType = "unit";
        this.faction = "Nilfgaard";
        this.setHeight(124);
        this.setWidth(87);
        switch (name){
            case "Impera Brigade Guard":{
                this.cardName = "Impera Brigade Guard";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard="Closed";
                this.power = 3;
                this.numberOfCardsInGame = 4;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/impera.png")).toExternalForm())));
                break;  }
            case "Stefan Skellen":{
                this.cardName = "Stefan Skellen";
                this.isItHero = false;
                this.ability = "Spy";
                this.positionOnBoard="Closed";
                this.power = 9;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/SteffanSkellen.png")).toExternalForm())));
                break; }
            case "Young Emissary":{
                this.cardName = "Young Emissary";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard="Closed";
                this.power = 5;
                this.numberOfCardsInGame = 2;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Youngemisarry.png")).toExternalForm())));
                break; }
            case "Cahir Mawr Dyffryn aep Ceallach":{
                this.cardName = "Cahir Mawr Dyffryn aep Ceallach";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard="Closed";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Cahirmahvor.png")).toExternalForm())));
                break;}
            case "Vattir de Rideaux":{
                this.cardName = "Vattir de Rideaux";
                this.isItHero = false;
                this.ability = "Spy";
                this.positionOnBoard="Closed";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Vatierderedeox.png")).toExternalForm())));
                break;}
            case "Menno Coehorn":{
                this.cardName = "Menno Coehorn";
                this.isItHero = true;
                this.ability = "Medic";
                this.positionOnBoard="Closed";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/menno.png")).toExternalForm())));
                break; }
            case "Puttkammer":{
                this.cardName = "Puttkammer";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 3;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/putikammer.png")).toExternalForm())));
                break; }
            case "Black Infantry Archer":{
                this.cardName = "Black Infantry Archer";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 10;
                this.numberOfCardsInGame = 2;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Blackinfantryarcher.png")).toExternalForm())));
                break; }
            case "Tibor Eggebracht":{
                this.cardName = "Tibor Eggebracht";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/TigorEgebratch.png")).toExternalForm())));
                break; }
            case "Renuald aep Matsen":{
                this.cardName = "Renuald aep Matsen";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/renauld.png")).toExternalForm())));
                break; }
            case "Fringilla Vigo":{
                this.cardName = "Fringilla Vigo";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/fringila.png")).toExternalForm())));
                break; }
            case "Rotten Mangonel":{
                this.cardName = "Rotten Mangonel";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Siege";
                this.power = 3;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/RottenMangonel.png")).toExternalForm())));
                break;}
            case "Zerrikanian Fire Scorpian":{
                this.cardName = "Zerrikanian Fire Scorpian";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Siege";
                this.power = 5;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Zerikarianfirescorpion.png")).toExternalForm())));
                break; }
            case "Siege Engineer":{
                this.cardName = "Siege Engineer";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Siege";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/SeigeEngineer.png")).toExternalForm())));
                break;}
            case "Morvran Voorhis":{
                this.cardName = "Morvran Voorhis";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard="Siege";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/morvran.png")).toExternalForm())));
                break;}
            case "Cynthia":{
                this.cardName = "Cynthia";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Cynthia.png")).toExternalForm())));
                break;}
            case "Etolian Auxiliary Archers":{
                this.cardName = "Etolian Auxiliary Archers";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 1;
                this.numberOfCardsInGame = 2;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/etolian.png")).toExternalForm())));
                break;}
            case "Menno Coehoorn":{
                this.cardName = "Menno Coehoorn";
                this.isItHero = true;
                this.ability = "Medic";
                this.positionOnBoard="Ranged";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/menno.png")).toExternalForm())));
                break;}
            case "Morteisen":{
                this.cardName = "Morteisen";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 3;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/morteison.png")).toExternalForm())));
                break;}
            case "Nausicaa Cavalry Rider":{
                this.cardName = "Nausicaa Cavalry Rider";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard="Closed";
                this.power = 2;
                this.numberOfCardsInGame = 3;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/nausicaa.png")).toExternalForm())));
                break;}
            case "Siege Technician":{
                this.cardName = "Siege Technician";
                this.isItHero = false;
                this.ability = "Medic";
                this.positionOnBoard="Siege";
                this.power = 0;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/technician.png")).toExternalForm())));
                break; }
            case "Sweers":{
                this.cardName = "Sweers";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 2;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Sweers.png")).toExternalForm())));
                break; }
            case "Vanhemar":{
                this.cardName = "Vanhemar";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Ranged";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Vanhemar.png")).toExternalForm())));
                break; }
            case "Vreemde":{
                this.cardName = "Vreemde";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard="Closed";
                this.power = 2;
                this.numberOfCardsInGame = 0;
                setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Vreemde.png")).toExternalForm())));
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

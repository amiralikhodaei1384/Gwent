package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

import java.util.Objects;

public class MonstersUnitCard extends UnitCard{
   public MonstersUnitCard(String name){
       this.faction = "Monsters";
       this.cardType = "unit";
       this.setHeight(124);
       this.setWidth(87);
       switch (name){
           case "Draug":{
               this.cardName = "Draug";
               this.isItHero = true;
               this.ability = null;
               this.positionOnBoard="Closed";
               this.power = 10;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Draugg.png")).toExternalForm())));
               break;
           }
           case "Leshen":{
               this.cardName = "Leshen";
               this.isItHero = true;
               this.ability = null;
               this.positionOnBoard="Ranged";
               this.power = 10;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Leshen.png")).toExternalForm())));
               break;
           }
           case "Kayran":{
               this.cardName = "Kayran";
               this.isItHero = true;
               this.ability = "Morale Boost";
               this.positionOnBoard="Agile";
               this.power = 8;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Kayran.png")).toExternalForm())));
               break;
           }
           case "Toad":{
               this.cardName = "Toad";
               this.isItHero = false;
               this.ability = "Scorch";
               this.positionOnBoard="Ranged";
               this.power = 7;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Toad.png")).toExternalForm())));
               break;}
           case "Archas Behemoth":{
               this.cardName = "Archas Behemoth";
               this.isItHero = false;
               this.ability = "Muster";
               this.positionOnBoard="Closed";
               this.power = 6;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Archas.png")).toExternalForm())));
               break;}
           case "Crone:Weavess":{
               this.cardName = "Crone:Weavess";
               this.isItHero = false;
               this.ability = "Muster";
               this.positionOnBoard="Closed";
               this.power = 6;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Crone Weavess.png")).toExternalForm())));
               break; }
           case "Crone:Whispess":{
               this.cardName = "Crone:Whispess";
               this.isItHero = false;
               this.ability = "Muster";
               this.positionOnBoard="Closed";
               this.power = 6;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/CroneWhispess.png")).toExternalForm())));
               break;}
           case "Earth Elemental":{
               this.cardName = "Earth Elemental";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Siege";
               this.power = 6;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/EarthElemental.png")).toExternalForm())));
               break; }
           case "Fiend":{
               this.cardName = "Fiend";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Closed";
               this.power = 6;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Fiend.png")).toExternalForm())));
               break; }
           case "Fire Elemental":{
               this.cardName = "Fire Elemental";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Siege";
               this.power = 6;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/FireElemental.png")).toExternalForm())));
               break;}
           case "Forktail":{
               this.cardName = "Forktail";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Closed";
               this.power = 5;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Forktail.png.png")).toExternalForm())));
               break; }
           case "Grave Hag":{
               this.cardName = "Grave Hag";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Ranged";
               this.power = 5;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Grave Hag.png")).toExternalForm())));
               break;}
           case "griffin":{
               this.cardName = "griffin";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Closed";
               this.power =5;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Griffin.png")).toExternalForm())));
               break;}
           case "Ice Giant":{
               this.cardName = "Ice Giant";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Siege";
               this.power = 5;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/IceGiant.png")).toExternalForm())));
               break; }
           case "Plague Maiden":{
               this.cardName = "Plague Maiden";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Closed";
               this.power = 5;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/PlagueMaiden.png")).toExternalForm())));
               break; }
           case "Vampire:Katakan":{
               this.cardName = "Vampire:Katakan";
               this.isItHero = false;
               this.ability = "Muster";
               this.positionOnBoard="Closed";
               this.power = 5;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Vampirekatakan.png")).toExternalForm())));
               break;}
           case "Werewolf":{
               this.cardName = "Werewolf";
               this.isItHero = false;
               this.ability =null;
               this.positionOnBoard="Closed";
               this.power = 5;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/WereWolf.png")).toExternalForm())));
               break;}
           case "Arachas":{
               this.cardName = "Arachas";
               this.isItHero = false;
               this.ability = "Muster";
               this.positionOnBoard="Closed";
               this.power = 4;
               this.numberOfCardsInGame = 3;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Arachas.png")).toExternalForm())));
               break; }
           case "Vampire:Bruxa":{
               this.cardName = "Vampire:Bruxa";
               this.isItHero = false;
               this.ability ="Muster";
               this.positionOnBoard="Closed";
               this.power = 4;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/VampireBruxa.png")).toExternalForm())));
               break;}
           case "Vampire:Ekimmara":{
               this.cardName = "Vampire:Ekimmara";
               this.isItHero = false;
               this.ability ="Muster";
               this.positionOnBoard="Closed";
               this.power = 4;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/VampireEkimmara.png")).toExternalForm())));
               break;}
           case "Vampire:Fleder":{
               this.cardName = "Vampire:Fleder";
               this.isItHero = false;
               this.ability ="Muster";
               this.positionOnBoard="Closed";
               this.power = 4;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/VampireFleder.png")).toExternalForm())));
               break;}
           case "Vampire:Garkain":{
               this.cardName = "Vampire:Garkain";
               this.isItHero = false;
               this.ability ="Muster";
               this.positionOnBoard="Closed";
               this.power = 4;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/VampireGrakain.png")).toExternalForm())));
               break;}
           case "Cockatrice":{
               this.cardName = "Cockatrice";
               this.isItHero = false;
               this.ability =null;
               this.positionOnBoard="Ranged";
               this.power = 2;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/cockatris.png")).toExternalForm())));
               break;}
           case "Endrega":{
               this.cardName = "Endrega";
               this.isItHero = false;
               this.ability =null;
               this.positionOnBoard="Ranged";
               this.power = 2;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Endrega.png")).toExternalForm())));
               break;}
           case "Foglet":{
               this.cardName ="Foglet";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Closed";
               this.power = 2;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Foglet.png")).toExternalForm())));
               break;}
           case "Harpy":{
               this.cardName ="Harpy";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Agile";
               this.power = 2;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Harpy.png")).toExternalForm())));
               break; }
           case "Nekker":{
               this.cardName ="Nekker";
               this.isItHero = false;
               this.ability = "Muster";
               this.positionOnBoard="Closed";
               this.power = 2;
               this.numberOfCardsInGame = 3;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Nekker.png")).toExternalForm())));
               break;}
           case "Wyvern":{
               this.cardName ="Wyvern";
               this.isItHero = false;
               this.ability = null;
               this.positionOnBoard="Ranged";
               this.power = 2;
               this.numberOfCardsInGame = 1;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Wyvern.png")).toExternalForm())));
               break; }
           case "Ghoul":{
               this.cardName ="Ghoul";
               this.isItHero = false;
               this.ability = "Muster";
               this.positionOnBoard="Closed";
               this.power = 1;
               this.numberOfCardsInGame = 3;
               setFill(new ImagePattern(new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource("/assets/Card/Card_info_image/Ghoul.png")).toExternalForm())));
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

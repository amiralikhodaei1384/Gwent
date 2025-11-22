package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

import java.util.Objects;

public class SkelligeUnitCard extends UnitCard {
    public SkelligeUnitCard(String name) {
        this.faction = "Skellige";
        this.cardType = "unit";
        this.setHeight(124);
        this.setWidth(87);
        switch (name) {
            case "Berserker": {
                this.cardName = "Berserker";
                this.isItHero = false;
                this.ability = "Berserker";
                this.positionOnBoard = "Closed";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(
                    new ImagePattern(
                        new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                "/assets/Card/Card_info_image/Skelligeberserker.jpg")).toExternalForm())));
                break;
            }
            case "Vidkaarl": {
                this.cardName = "Vidkaarl";
                this.isItHero = false;
                this.ability = "Morale Boost";
                this.positionOnBoard = "Closed";
                this.power = 14;
                this.numberOfCardsInGame = 0;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligevidkaarl.jpg")).toExternalForm())));
                break;
            }
            case "Svanrige": {
                this.cardName = "Svanrige";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard = "Closed";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligesvanrige.jpg")).toExternalForm())));
                break;
            }
            case "Udalryk": {
                this.cardName = "Udalryk";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard = "Closed";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeudalryk.jpg")).toExternalForm())));
                break;
            }
            case "Donar an Hinder": {
                this.cardName = "Donar an Hinder";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard = "Closed";
                this.power = 4;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligedonaranhinder.jpg")).toExternalForm())));
                break;
            }
            case "Clan An Craite": {
                this.cardName = "Clan An Craite";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard = "Closed";
                this.power = 6;
                this.numberOfCardsInGame = 3;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeclanancraite.jpg")).toExternalForm())));
                break;
            }
            case "Madman Lugos": {
                this.cardName = "Madman Lugos";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard = "Closed";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligemadmanlugos.jpg")).toExternalForm())));
                break;
            }
            case "Cerys": {
                this.cardName = "Cerys";
                this.isItHero = true;
                this.ability = "Muster";
                this.positionOnBoard = "Closed";
                this.power = 10;
                this.powercopy = this.power;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligecerys.jpg")).toExternalForm())));
                break;
            }
            case "Kambi": {
                this.cardName = "Kambi";
                this.isItHero = true;
                this.ability = "Transformers";
                this.positionOnBoard = "Closed";
                this.power = 0;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligekambi.jpg")).toExternalForm())));
                break;
            }
            case "Birna Bran": {
                this.cardName = "Birna Bran";
                this.isItHero = false;
                this.ability = "Medic";
                this.positionOnBoard = "Closed";
                this.power = 2;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligebirnabran.jpg")).toExternalForm())));
                break;
            }
            case "Clan Drummond Shieldmaiden": {
                this.cardName = "Clan Drummond Shieldmaiden";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard = "Closed";
                this.power = 4;
                this.numberOfCardsInGame = 3;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeshieldmaiden.jpg")).toExternalForm())));
                break;
            }
            case "Clan Dimun Pirate": {
                this.cardName = "Clan Dimun Pirate";
                this.isItHero = false;
                this.ability = "Scorch";
                this.positionOnBoard = "Ranged";
                this.power = 6;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeclandimunpirate.jpg")).toExternalForm())));
                break;
            }
            case "Clan Brokvar Archer": {
                this.cardName = "Clan Brokvar Archer";
                this.isItHero = false;
                this.ability = null;
                this.positionOnBoard = "Ranged";
                this.power = 6;
                this.numberOfCardsInGame = 3;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeclanbrokvararcher.jpg")).toExternalForm())));
                break;
            }
            case "Ermion": {
                this.cardName = "Ermion";
                this.isItHero = true;
                this.ability = "Mardroeme";
                this.positionOnBoard = "Ranged";
                this.power = 8;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeermion.jpg")).toExternalForm())));
                break;
            }
            case "Hjalmar": {
                this.cardName = "Hjalmar";
                this.isItHero = true;
                this.ability = null;
                this.positionOnBoard = "Ranged";
                this.power = 10;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligehjalmar.jpg")).toExternalForm())));
                break;
            }
            case "Young Berserker": {
                this.cardName = "Young Berserker";
                this.isItHero = false;
                this.ability = "Young Berserker";
                this.positionOnBoard = "Ranged";
                this.power = 2;
                this.numberOfCardsInGame = 3;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeyoungberserker.jpg")).toExternalForm())));
                break;
            }
            case "Young Vidkaarl": {
                this.cardName = "Young Vidkaarl";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard = "Ranged";
                this.power = 8;
                this.numberOfCardsInGame = 0;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeyoungvidkaarl.jpg")).toExternalForm())));
                break;
            }
            case "Light Longship": {
                this.cardName = "Light Longship";
                this.isItHero = false;
                this.ability = "Muster";
                this.positionOnBoard = "Ranged";
                this.power = 4;
                this.numberOfCardsInGame = 3;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligelightlongship.jpg")).toExternalForm())));
                break;
            }
            case "War Longship": {
                this.cardName = "War Longship";
                this.isItHero = false;
                this.ability = "Tight Bond";
                this.positionOnBoard = "Siege";
                this.power = 6;
                this.numberOfCardsInGame = 3;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligewarlongship.jpg")).toExternalForm())));
                break;
            }
            case "Draig Bon-Dhu": {
                this.cardName = "Draig Bon-Dhu";
                this.isItHero = false;
                this.ability = "Commander's Horn";
                this.positionOnBoard = "Siege";
                this.power = 2;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligedraigbondhu.jpg")).toExternalForm())));
                break;
            }
            case "Olaf": {
                this.cardName = "Olaf";
                this.isItHero = false;
                this.ability = "Morale Boost";
                this.positionOnBoard = "Agile";
                this.power = 12;
                this.numberOfCardsInGame = 1;
                setFill(
                        new ImagePattern(
                                new Image(Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Skelligeolaf.jpg")).toExternalForm())));
                break;
            }
        }
        this.powercopy = power;
    }

    public String getFaction() {
        return this.faction;
    }

    public String getCardName() {
        return this.cardName;
    }

    public String getCardType() {
        return this.cardType;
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

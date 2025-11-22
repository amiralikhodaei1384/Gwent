package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

import java.util.Objects;

public class LeaderCard extends Card {
    public LeaderCard(String name) {
        this.setHeight(124);
        this.setWidth(87);
        switch (name) {
            case "The Siegemaster": {
                this.cardName = "The Siegemaster";
                this.cardType = "leader";
                this.faction = "Northern Realms";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/TheSiegemaster.png")).toExternalForm())));
                break;
            }
            case "The Steel-forged": {
                this.cardName = "The Steel-forged";
                this.cardType = "leader";
                this.faction = "Northern Realms";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/TheSteel-forged.png")).toExternalForm())));
                break;
            }
            case "King of Temeria": {
                this.cardName = "King of Temeria";
                this.cardType = "leader";
                this.faction = "Northern Realms";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/KingofTemeria.png")).toExternalForm())));
                break;
            }
            case "Lord Commander of the North": {
                this.cardName = "Lord Commander of the North";
                this.cardType = "leader";
                this.faction = "Northern Realms";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/LordCommanderoftheNorth.png")).toExternalForm())));
                break;
            }
            case "Son of Medell": {
                this.cardName = "son of Medell";
                this.cardType = "leader";
                this.faction = "Northern Realms";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/SonofMedell.png")).toExternalForm())));
                break;
            }
            case "The White Flame": {
                this.cardName = "The White Flame";
                this.cardType = "leader";
                this.faction = "Nilfgaardian Empire";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/TheWhiteFlame.png")).toExternalForm())));
                break;
            }
            case "His Imperial Majesty": {
                this.cardName = "His Imperial Majesty";
                this.cardType = "leader";
                this.faction = "Nilfgaardian Empire";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/HisImperialMajesty.png")).toExternalForm())));
                break;
            }
            case "Emperor of Nilfgaard": {
                this.cardName = "Emperor of Nilfgaard";
                this.cardType = "leader";
                this.faction = "Nilfgaardian Empire";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/EmperorofNilfgaard.png")).toExternalForm())));
                break;
            }
            case "The Relentless": {
                this.cardName = "The Relentless";
                this.cardType = "leader";
                this.faction = "Nilfgaardian Empire";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/TheRelentless.png")).toExternalForm())));
                break;
            }
            case "Invader of the North": {
                this.cardName = "Invader of the North";
                this.cardType = "leader";
                this.faction = "Nilfgaardian Empire";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/InvaderoftheNorth.png")).toExternalForm())));
                break;
            }
            case "Bringer of death": {
                this.cardName = "Bringer of death";
                this.cardType = "leader";
                this.faction = "Monster";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/Bringerofdeath.png")).toExternalForm())));
                break;
            }
            case "King of the Wild Hunt": {
                this.cardName = "King of the Wild Hunt";
                this.cardType = "leader";
                this.faction = "Monster";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/KingoftheWildHunt.png")).toExternalForm())));
                break;
            }
            case "Destroyer of Worlds": {
                this.cardName = "Destroyer of Worlds";
                this.cardType = "leader";
                this.faction = "Monster";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/DestroyerofWorlds.png")).toExternalForm())));
                break;
            }
            case "Commander of the Red Riders": {
                this.cardName = "Commander of the Red Riders";
                this.cardType = "leader";
                this.faction = "Monster";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/CommanderoftheRedRiders.png")).toExternalForm())));
                break;
            }
            case "The Treacherous": {
                this.cardName = "The Treacherous";
                this.cardType = "leader";
                this.faction = "Monster";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/TheTreacherous.png")).toExternalForm())));
                break;
            }
            case "Queen of Dol Blathanna": {
                this.cardName = "Queen of Dol Blathanna";
                this.cardType = "leader";
                this.faction = "Scoia'taell";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/QueenofDolBlathanna.jpg")).toExternalForm())));
                break;
            }
            case "The Beautiful": {
                this.cardName = "The Beautiful";
                this.cardType = "leader";
                this.faction = "Scoia'taell";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/TheBeautiful.png")).toExternalForm())));
                break;
            }
            case "Daisy of the Valley": {
                this.cardName = "Daisy of the Valley";
                this.cardType = "leader";
                this.faction = "Scoia'taell";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/DaisyoftheValley.png")).toExternalForm())));
                break;
            }
            case "Pureblood Elf": {
                this.cardName = "Pureblood Elf";
                this.cardType = "leader";
                this.faction = "Scoia'taell";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/PurebloodElf.png")).toExternalForm())));
                break;
            }
            case "Hope of the Aen Seidhe": {
                this.cardName = "Hope of the Aen Seidhe";
                this.cardType = "leader";
                this.faction = "Scoia'taell";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/HopeoftheAenSeidhe.png")).toExternalForm())));
                break;
            }
            case "Crach an Craite": {
                this.cardName = "Crach an Craite";
                this.cardType = "leader";
                this.faction = "Skellige";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/CrachanCraite.png")).toExternalForm())));
                break;
            }
            case "King Bran": {
                this.cardName = "King Bran";
                this.cardType = "leader";
                this.faction = "Skellige";
                setFill(
                        new ImagePattern(new Image(
                                Objects.requireNonNull(MonstersUnitCard.class.getResource(
                                        "/assets/Card/Card_info_image/KingBran.png")).toExternalForm())));
                break;
            }

        }
    }

    public String getCardName() {
        return this.cardName;
    }
}

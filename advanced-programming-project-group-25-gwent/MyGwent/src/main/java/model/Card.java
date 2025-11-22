package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class Card extends Rectangle {
    protected String cardName;
    protected String cardType;
    protected String faction;
    protected String positionOnBoard;
    protected String ability;
    protected boolean isItHero;
    protected int power;
    protected int powercopy;
    protected int numberOfCardsInGame;
    public boolean isTransformed = false;
    public Card () {
        super(100 , 100);
    }

    public String getCardName() {
        return cardName;
    }
    public int getPowercopy () {
        return powercopy;
    }
    public void setConstPower (int inputpower) {
        this.power = inputpower;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public String getPositionOnBoard() {
        return positionOnBoard;
    }

    public void setPositionOnBoard(String positionOnBoard) {
        this.positionOnBoard = positionOnBoard;
    }

    public String getAbility() {
        return ability;
    }

    public void setAbility(String ability) {
        this.ability = ability;
    }

    public boolean isItHero() {
        return isItHero;
    }

    public void setItHero(boolean itHero) {
        isItHero = itHero;
    }

    public int getPower() {
        return this.power;
    }

    public void setPower(int power) {
        this.power += power;
    }

    public int getNumberOfCardsInGame() {
        return numberOfCardsInGame;
    }

    public void setNumberOfCardsInGame(int numberOfCardsInGame) {
        this.numberOfCardsInGame = numberOfCardsInGame;
    }
}

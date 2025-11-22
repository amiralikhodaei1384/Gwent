package model;

public class UnitCard extends Card{
protected boolean isItHero;
protected String ability;
protected String positionOnBoard;
protected int power;
protected int powercopy;
protected int numberOfCardsInGame;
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

    public int getNumberOfCardsInGame() {
        return this.numberOfCardsInGame;
    }
    public int getPowercopy () {
        return powercopy;
    }

}

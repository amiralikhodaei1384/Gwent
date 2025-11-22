package model;

import javafx.scene.image.ImageView;

import java.util.ArrayList;

public class Side {
    private double ClosedX = 390;
    private double RangedX = 390;
    private double SiegeX = 390;
    private double InHandCardX = 0;
    public boolean weatherSafe = false;
    public boolean skelligeSelect = false;
    public ImageView myFirstRuby = new ImageView();
    public ImageView mySecondRuby = new ImageView();
    public void setInHandCardX(double inHandCardX) {
        InHandCardX = inHandCardX;
    }

    public double getInHandCardX() {
        return InHandCardX;
    }

    public void setClosedX(double closedX) {
        ClosedX = closedX;
    }

    public void setRangedX(double rangedX) {
        RangedX = rangedX;
    }

    public void setSiegeX(double agileX) {
        SiegeX = agileX;
    }


    public double getClosedX() {
        return ClosedX;
    }

    public double getRangedX() {
        return RangedX;
    }


    public double getSiegeX() {
        return SiegeX;
    }
    private boolean leaderUsed = false;

    public void setLeaderUsed(boolean leaderUsed) {
        this.leaderUsed = leaderUsed;
    }

    public boolean isLeaderUsed() {
        return leaderUsed;
    }

    private Card leader;
    private Deck currentSavedDeck;
    private ArrayList<Card> firstRow = new ArrayList<>();
    private Card firstRowCommanderHorn;
    private ArrayList<Card> secondRow = new ArrayList<>();
    private Card secondRowCommanderHorn;
    private ArrayList<Card> thirdRow = new ArrayList<>();
    private Card thirdRowCommanderHorn;
    private ArrayList<Card> inHandCards = new ArrayList<>();
    private ArrayList<Card> discardPile = new ArrayList<>();
    private int lives = 2;
    private int roundWins = 0;
    private User player;
    public int getLives () {
        return lives;
    }
    public void setLives (int lives) {
        this.lives = lives;
    }
    public void setPlayer (User user) {
        player = user;
    }
    public User getPlayer () {
        return player;
    }
    public Deck getCurrentSavedDeckOut () {
        return currentSavedDeck;
    }
    public void setDeck (Deck deck) {
        currentSavedDeck = deck;
    }
    public void setCurrentSavedDeckOut(Card card) {
        currentSavedDeck.getDeck().remove(card);
    }
    private boolean isPassed = false;
    public boolean getIsPassed() {
        return isPassed;
    }
    public void setPassed (boolean isTrue) {
        isPassed = isTrue;
    }
    public Card getLeader() {
        return leader;
    }
    public void setLeader(Card card) {
        leader = card;
    }
    public ArrayList<Card> getFirstRow() {
        return firstRow;
    }

    public Card getFirstRowCommanderHorn() {
        return firstRowCommanderHorn;
    }

    public void setSecondRowCommanderHorn(Card secondRowCommanderHorn) {
        this.secondRowCommanderHorn = secondRowCommanderHorn;
    }

    public void setThirdRowCommanderHorn(Card thirdRowCommanderHorn) {
        this.thirdRowCommanderHorn = thirdRowCommanderHorn;
    }

    public void setFirstRowCommanderHorn (Card card) {
        firstRowCommanderHorn = card;
    }

    public ArrayList<Card> getSecondRow() {
        return secondRow;
    }

    public Card getSecondRowCommanderHorn() {
        return secondRowCommanderHorn;
    }


    public ArrayList<Card> getThirdRow() {
        return thirdRow;
    }

    public Card getThirdRowCommanderHorn() {
        return thirdRowCommanderHorn;
    }


    public ArrayList<Card> getInHandCards() {
        return inHandCards;
    }
    public void addToHand (Card card) {
        inHandCards.add(card);
    }


    public ArrayList<Card> getDiscardPile() {
        return discardPile;
    }


}

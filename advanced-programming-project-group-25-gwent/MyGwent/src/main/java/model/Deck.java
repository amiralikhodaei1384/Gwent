package model;

import java.io.Serializable;
import java.util.ArrayList;

public class Deck implements Serializable {

    private ArrayList<Card> deck = new ArrayList<>();

    private String faction ;

    private Card leader;

    public ArrayList<Card> getDeck() {
        return deck;
    }

    public void setDeck(ArrayList<Card> deck) {
        this.deck = deck;
    }

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public Card getLeader() {
        return leader;
    }

    public void setLeader(Card leader) {
        this.leader = leader;
    }
    public int numberOfACardInDeck(String cardName){
        int number =0 ;
        for (Card card : this.deck) {
            if (card.getCardName().equals(cardName)) number++;
        }
        return number;
    }
    public int numberOfUnitCardsInThisDeck(){
        int numberOfUnitCardsInThisDeck=0;
        for (Card card : this.getDeck()) {
            if (card.getCardType().equals("unit")){
                numberOfUnitCardsInThisDeck++;
            }
        }
        return numberOfUnitCardsInThisDeck;
    }
    public int numberOfSpecialCardsInThisDeck(){
        int numberOfSpecialCardsInThisDeck=0;
        for (Card card : this.getDeck()) {
            if (card.getCardType().equals("Special")){
                numberOfSpecialCardsInThisDeck++;
            }
        }
        return numberOfSpecialCardsInThisDeck;
    }
    public int numberOfHeroCardsInThisDeck(){
        int numberOfHeroCards=0;
        for (Card card : this.getDeck()) {
            if (card.isItHero()){
                numberOfHeroCards++;
            }
        }
        return numberOfHeroCards;
    }
    public int calculateDeckPower(){
        int deckpower=0;
        if (deck == null) return deckpower;
        else {
            for (Card card : deck) {
                deckpower += card.getPower();
            }
        }
        return deckpower;
    }
}

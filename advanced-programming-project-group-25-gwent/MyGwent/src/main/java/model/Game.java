package model;

import view.GameMenu;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;


public class Game {
    public GameMenu gameMenu;
    private User starter;
    private Card currentWeather;
    private User opponent;
    private User turn;
    private User notturn;
    public Date matchDate;
    public String formattedDate;
    private int winnerScore;
    private int loserScore;

    //it can be two or three rounds
    private ArrayList<User> winnerOfRounds = new ArrayList<>();
    public HashMap<Integer , Integer> starterScoresInEachRound = new HashMap<>();
    public HashMap<Integer , Integer> opponentScoresInEachRound = new HashMap<>();
    private User Winner;
    private User Loser;
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy\\MM\\dd");
    public boolean notChangeTurn = false;
    public void addToWinnerOfRounds (User user) {
        winnerOfRounds.add(user);
    }
    public ArrayList<User> getWinnerOfRounds () {
        return winnerOfRounds;
    }
    public void setWinner(User winner) {
        Winner = winner;
    }

    public void setLoser(User loser) {
        Loser = loser;
    }

    public User getWinner () {
        return Winner;
    }
    public User getLoser () {
        return Loser;
    }
    public Card getCurrentWeather () {
        return currentWeather;
    }
    public void setHasTheBiggestCard (User user) {
        hasTheBiggestCard = user;
    }
    public void setCurrentWeather (Card card) {
        currentWeather = card;
    }
    public ArrayList<Card> bigestRow = new ArrayList<>();
    private User hasTheBiggestCard;

    public User getHasTheBiggestCard() {
        return hasTheBiggestCard;
    }
    public void setTurn(User turn) {
        this.turn = turn;
    }

    public void setNotturn(User notturn) {
        this.notturn = notturn;
    }
    public User getTurn() {
        return turn;
    }

    public User getNotturn() {
        return notturn;
    }

    public Game(User starter, User opponent) {
        this.starter = starter;
        this.opponent = opponent;
        matchDate = new Date();
        formattedDate = sdf.format(matchDate);
    }

    public User getStarter() {
        return starter;
    }
    public User getOpponent() {
        return opponent;
    }

}

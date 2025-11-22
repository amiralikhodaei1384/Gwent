package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

public class GameHistory {
    public static Game game;
    public Date getMatchdate() {
        return matchdate;
    }

    public int getOpponentfinalscore() {
        return opponentfinalscore;
    }

    public int getMyfinalscore() {
        return myfinalscore;
    }

    public User getWinner() {
        return winner;
    }
    public HashMap<Integer , Integer> myHashMap;
    public HashMap<Integer , Integer> opponentHashmap;

    public ArrayList<Integer> getMyeachroundscore() {
        return myeachroundscore;
    }

    public ArrayList<Integer> getOpponenteachroundscore() {
        return opponenteachroundscore;
    }

    public User opponent;
    private Date matchdate;
    private int opponentfinalscore;
    private int myfinalscore;
    private User winner;
    private ArrayList<Integer> myeachroundscore;
    private ArrayList<Integer> opponenteachroundscore;
    public GameHistory (User opponent , Date date , HashMap<Integer , Integer> myHashmap , HashMap<Integer , Integer> opponentHashmap, User winner){
        this.opponent = opponent;
        matchdate = date;
        this.myHashMap = myHashmap;
        this.opponentHashmap = opponentHashmap;
        this.winner = winner;
    }

    public void setMatchdate(Date matchdate) {
        this.matchdate = matchdate;
    }

    public void setOpponentfinalscore(int opponentfinalscore) {
        this.opponentfinalscore = opponentfinalscore;
    }

    public void setMyfinalscore(int myfinalscore) {
        this.myfinalscore = myfinalscore;
    }

    public void setWinner(User winner) {
        this.winner = winner;
    }

    public void setMyeachroundscore(int score) {
        this.myeachroundscore.add(score);
    }

    public void setOpponenteachroundscore(int score) {
        this.opponenteachroundscore.add(score);
    }
}

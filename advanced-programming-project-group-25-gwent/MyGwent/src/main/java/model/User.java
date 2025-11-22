package model;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;


public class User implements Serializable{

    private String username;

    private String nickname;

    private String password;

    private String email;

    private String securityQuestion;
    private Deck deck;
    public ArrayList<GameHistory> allGameHistory = new ArrayList<>();

    public Deck getDeck() {
        return deck;
    }

    public void setDeck(Deck deck) {
        this.deck = deck;
    }

    private String answerOfSecurityQuestion;
    private int numberOfGamesPlayed = 0;

    private int numberOfWin = 0;

    private int numberOfLose = 0;

    private int numberOfDraw = 0;
    private int score = 0;

    private int maxScore = 0;
    private int rank = 1;

    private String faction;

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    private int numberOfLives = 0;

    public static ArrayList<User> allUsers = new ArrayList<>();

    public static ArrayList<User> getAllUsers() {
        return allUsers;
    }

    public static void setAllUsers(ArrayList<User> allUsers) {
        User.allUsers = allUsers;
    }

    public static User loggedInUser;
    private static User opponent;

    private Side side;

    public User(String username, String nickname, String password, String email, String securityQuestion, String answerOfSecurityQuestion) {
        this.deck = new Deck();
        this.username = username;
        this.nickname = nickname;
        this.password = password;
        this.email = email;
        this.securityQuestion = securityQuestion;
        this.answerOfSecurityQuestion = answerOfSecurityQuestion;
        allUsers.add(this);
        setLoggedInUser(this);
        SaveUsers.saveUsers();
    }

    public String getUsername() {
        return username;
    }

    public String getNickname() {
        return nickname;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getSecurityQuestion() {
        return securityQuestion;
    }

    public String getAnswerOfSecurityQuestion() {
        return answerOfSecurityQuestion;
    }

    public void setSecurityQuestion(String securityQuestion) {
        this.securityQuestion = securityQuestion;
    }

    public void setAnswerOfSecurityQuestion(String answerOfSecurityQuestion) {
        this.answerOfSecurityQuestion = answerOfSecurityQuestion;
    }
    public static void setOpponent(User opponent) {
        User.opponent = opponent;
    }
    public static User getOpponent(){
        return opponent;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    public void setLoggedInUser(User loggedInUser) {
        this.loggedInUser = loggedInUser;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword (String password) {
        this.password = password;
    }
    public void setNumberOfGamesPlayed(int numberOfGamesPlayed) {
        this.numberOfGamesPlayed = numberOfGamesPlayed;
    }

    public int getNumberOfWin() {
        return numberOfWin;
    }

    public int getNumberOfLose() {
        return numberOfLose;
    }

    public int getNumberOfDraw() {
        return numberOfDraw;
    }

    public int getNumberOfGamesPlayed() {
        return numberOfGamesPlayed;
    }

    public int getScore() {
        return score;
    }

    public int getRank() {
        return rank;
    }

    public void setNumberOfWin(int numberOfWin) {
        this.numberOfWin = numberOfWin;
    }

    public void setNumberOfLose(int numberOfLose) {
        this.numberOfLose = numberOfLose;
    }

    public void setNumberOfDraw(int numberOfDraw) {
        this.numberOfDraw = numberOfDraw;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public void setMaxScore(int maxScore) {
        this.maxScore = maxScore;
    }

    public void setNumberOfLives(int numberOfLives) {
        this.numberOfLives = numberOfLives;
    }

    public static User getUserByUsername (String name) {
        if (allUsers != null) {
            for (User user : allUsers) {
                if (user.username.equals(name)) {
                    return user;
                }
            }
        }
        return null;
    }

    public Side getSide() {
        return side;
    }

    public void setSide(Side side) {
        this.side = side;
    }

    public void save () throws FileNotFoundException {
        File file = new File("C:\\Desktop\\advanced-programming-project-group-25-last\\MyGwent\\src\\main\\java\\model\\" + this.getUsername() + ".txt");
        PrintWriter printWriter = new PrintWriter(file);
        for (GameHistory gameHistory : allGameHistory) {
            StringBuilder myScores = new StringBuilder();
            StringBuilder enemyScores = new StringBuilder();
            for (Map.Entry<Integer, Integer> entry : new HashSet<>(gameHistory.myHashMap.entrySet())) {
                int value = entry.getValue();
                myScores.append(value).append(" ");
//                gameHistory.myHashMap.remove(entry.getKey());
            }
            for (Map.Entry<Integer, Integer> entry : new HashSet<>(gameHistory.opponentHashmap.entrySet())) {
                int value = entry.getValue();
                enemyScores.append(value).append(" ");
//                gameHistory.opponentHashmap.remove(entry.getKey());
            }
            printWriter.println(GameHistory.game.formattedDate + "-" + gameHistory.opponent.getUsername() + "-" + myScores + "-" + enemyScores + "-" + gameHistory.getWinner().getUsername());
        }
        printWriter.flush();
        printWriter.close();
    }

    public static void load () throws FileNotFoundException, ParseException {
        for (User user : allUsers) {
            File file = new File("C:\\Desktop\\advanced-programming-project-group-25-last\\MyGwent\\src\\main\\java\\model\\" + user.getUsername() + ".txt");
            Scanner scanner = new Scanner(file);
            while (scanner.hasNext()) {
                String[] userdata = scanner.nextLine().split("-");
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy\\MM\\dd");
                Date date = dateFormat.parse(userdata[0]);
                User enemy = getUserByUsername(userdata[1]);
                HashMap<Integer, Integer> myScores = new HashMap<>();
                String[] myScore = userdata[2].split(" ");
                for (int i = 0; i < myScore.length; i++) {
                    myScores.put(i + 1, Integer.parseInt(myScore[i]));
                }
                HashMap<Integer, Integer> enemyScores = new HashMap<>();
                String[] enemyScore = userdata[3].split(" ");
                for (int i = 0; i < enemyScore.length; i++) {
                    enemyScores.put(i + 1, Integer.parseInt(enemyScore[i]));
                }
                User winner = getUserByUsername(userdata[4]);
                user.allGameHistory.add(new GameHistory(enemy, date, myScores, enemyScores, winner));
            }
        }
    }
}

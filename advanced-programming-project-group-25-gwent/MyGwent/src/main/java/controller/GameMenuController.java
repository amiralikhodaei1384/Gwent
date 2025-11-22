package controller;

import model.User;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GameMenuController {

    public static void vetoCard (Matcher matcher) {

    }

    public static void showInHandDecl (Matcher matcher) {

    }

    public static int remainingCardsToPlay () {
        return 0;
    }

    public static void showEnemyPileCards () {

    }

    public static void showRow (Matcher matcher) {

    }

    public static int showRowErrors (Matcher matcher) {
        return 0;
    }

    public static void playedSpells () {

    }

    public static void placeCard (Matcher matcher) {

    }

    public static int placeCardErrors (Matcher matcher) {
        return 0;
    }

    public static void showCommander () {

    }

    public static void playCommander () {

    }

    public static void showPlayersInfo () {

    }

    public static int showPlayerLives (User player) {
        return 0;
    }

    public static int showNumberOfCardsInHand () {
        return 0;
    }

    public static void showTurnInfo () {

    }

    public static int showTotalScoreOfRow (Matcher matcher) {
        return 0;
    }

    public static void passRound () {

    }

    public static void changePlayer () {

    }

    public static boolean checkEndGame () {
        return false;
    }

    private Matcher getCommandMatcher (String input, String regex) {
        return Pattern.compile(input).matcher(regex);
    }
}

package controller;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PreGameMenuController {

    public static void createGameWithPlayer2 (Matcher matcher) {

    }

    public static int createGameErrors (Matcher matcher) {
        return 0;
    }

    public static void showFactions () {

    }

    public static void selectFaction (Matcher matcher) {

    }

    public static boolean validFactionName (Matcher matcher) {
        return true;
    }

    public static void showCards () {

    }

    public static void showDeck () {

    }

    public static void saveAsFile (Matcher matcher) {

    }

    public static void saveWithName (Matcher matcher) {

    }

    public static boolean overwriteToSameName (Matcher matcher) {
        return true;
    }

    public static boolean overwriteToSameFileAddress (Matcher matcher) {
        return true;
    }

    public static void loadFileWithName (Matcher matcher) {

    }

    public static void loadFileWithAddress (Matcher matcher) {

    }

    public static void showLeaders () {

    }

    public static void selectLeader (Matcher matcher) {

    }

    public static void addToDeck (Matcher matcher) {

    }

    public static int addToDeckErrors (Matcher matcher) {
        return 0;
    }

    public static void deleteFromDeck (Matcher matcher) {

    }

    public static int deleteFromDeckErrors (Matcher matcher) {
        return 0;
    }

    public static void changeTurn (Matcher matcher) {

    }

    public static boolean canChangeTurn () {
        return false;
    }

    public static void startGame () {

    }

    public static boolean startGameCondition () {
        return true;
    }

    public static Matcher getCommandMatcher (String input, String regex) {
        return Pattern.compile(input).matcher(regex);
    }
}


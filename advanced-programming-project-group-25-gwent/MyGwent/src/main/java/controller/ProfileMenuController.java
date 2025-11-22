package controller;

import model.User;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProfileMenuController {
    public static void changeUsername (String username) {
        User.loggedInUser.setUsername(username);
    }

    public static boolean validUsername (String username) {
        return LoginRegisterMenuController.isUserNameValid(username);
    }

    public static boolean usernameAlreadyExists (String username) {
        return LoginRegisterMenuController.isThereUserWithThisName(username);
    }

    public static void changePassword (String password) {
        User.loggedInUser.setPassword(password);
    }

    public static boolean validPassword (String password) {
        return LoginRegisterMenuController.isUserPasswordValid(password);
    }

    public static boolean isPasswordStrong (String password) {
        return LoginRegisterMenuController.isUserPasswordStrong(password);
    }

    public static void changeNickname (String nickname) {
        User.loggedInUser.setNickname(nickname);
    }

    public static boolean validNickname (Matcher matcher) {
        return false;
    }

    public static void changeEmail (String email) {
        User.loggedInUser.setEmail(email);
    }

    public static boolean validEmail (String email) {
        return LoginRegisterMenuController.isUserEmailValid(email);
    }

    public static boolean sameUsername (String username) {
        return User.loggedInUser.getUsername().equals(username);
    }

    public static boolean samePassword (String password) {
        return User.loggedInUser.getPassword().equals(password);
    }

    public static boolean sameNickname (String nickname) {
        return User.loggedInUser.getNickname().equals(nickname);
    }

    public static boolean sameEmail (String email) {
        return User.loggedInUser.getEmail().equals(email);
    }

    public static boolean validNumberToShowGameHistory (String number) {
        return Integer.parseInt(number) > 1;
    }
}

package controller;

//import com.google.gson.Gson;
//import com.google.gson.reflect.TypeToken;
import model.RandomPasswordGenerator;
import model.User;
import view.LoginMenu;
import view.MainMenu;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginRegisterMenuController {

    public static User forgetfulUser;
    public static Matcher getCommandMatcher(String input, String regex) {
        return Pattern.compile(regex).matcher(input);
    }

    public static boolean isUserNameValid(String userName) {
        return getCommandMatcher(userName, "^[A-Za-z0-9-]+").matches();
    }

    public static boolean isUserEmailValid(String email) {
        return getCommandMatcher(email, "^[\\w\\.-]+@[a-zA-Z\\d\\.-]+\\.[a-zA-Z]{2,}$").matches();
    }

    public static boolean isUserPasswordValid(String password) {
        return getCommandMatcher(password, "[A-Za-z0-9@#$%^&+=]+").matches();
    }

    public static boolean isThereUserWithThisName (String username) {
        for (User user : User.allUsers) {
            if (user.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }
    public static boolean isUserPasswordStrong(String password) {
        return getCommandMatcher(password, "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$").matches();
    }

    public static boolean isPasswordConfirmed(String password, String repeatPassword) {
        return password.equals(repeatPassword);
    }

    public static String makeRandomPassword() {
        return RandomPasswordGenerator.compatiblePassword();
    }

    public static boolean isPasswordTrue (User user, String password) {
        return user.getPassword().equals(password);
    }

    public static boolean isEmailTrue (User user, String email) {
        return user.getEmail().equals(email);
    }
    public static void loginUser(User user) throws Exception {
        MainMenu mainMenu = new MainMenu();
        mainMenu.start(LoginMenu.stage);
        User.loggedInUser = user;
    }

    public static void registerNewUser(
            String username, String nickname, String password, String email, String securityQuestion, String answerOfSecurityQuestion) throws Exception {
        User user = new User(username, nickname, password, email, securityQuestion, answerOfSecurityQuestion);
        loginUser(user);
    }

    public static User WhosePasswordIsForgotten(String username) {
        for (User user : User.allUsers) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

//    public static void saveUsersToJson(ArrayList<User> users, String filePath) {
//        try (Writer writer = new FileWriter(filePath)) {
//            Gson gson = new Gson();
//            gson.toJson(users, writer);
//        } catch (IOException e) {
//            System.err.println("Error saving users to JSON: " + e.getMessage());
//        }
//    }
//    public static ArrayList<User> loadUsersFromJson(String filePath) {
//        try (Reader reader = new FileReader(filePath)) {
//            Gson gson = new Gson();
//            Type userListType = new TypeToken<ArrayList<User>>() {}.getType();
//            return gson.fromJson(reader, userListType);
//        } catch (IOException e) {
//            System.err.println("Error loading users from JSON: " + e.getMessage());
//            return new ArrayList<>(); // Return an empty list on error
//        }
//    }


}

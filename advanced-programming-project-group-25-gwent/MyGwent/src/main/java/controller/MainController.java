package controller;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainController {
    public static Matcher getCommandMatcher (String input , String regex){
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        if (matcher.matches()){
            return matcher;
        }
        return null;
    }
}

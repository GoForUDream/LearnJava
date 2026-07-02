package javacore;

public class UserValidator {
    public static void main(String[] args){
        String username1 = "john";
        String username2 = "a";
        String username3 = "john doe";

        System.out.println(username1 + " valid: " + isValidUsername(username1));
        System.out.println(username2 + " valid: " + isValidUsername(username2));
        System.out.println(username3 + " valid: " + isValidUsername(username3));
    }

    public static boolean isValidUsername(String username){
        return username != null && username.length() >= 3 && username.length() <= 15 && !username.contains(" ")
                && Character.isLetter(username.charAt(0));
    }
}

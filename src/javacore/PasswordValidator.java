package javacore;

public class PasswordValidator {
    public static void main(String[] args){
        testPassword("Password123");
        testPassword("password");
        testPassword("PASSWORD1234");
        testPassword("Pass 123");
        testPassword(null);
    }

    public static void testPassword(String password){
        boolean result = isValidPassword(password);
        System.out.println(password + " valid:: " + result);
    }

    public static boolean isValidPassword(String password){
        return password != null && password.length() >= 8 && hasUppercase(password) && hasLowercase(password) && hasDigit(password);
    }

    public static boolean hasUppercase(String password){
        return password.chars().anyMatch(Character::isUpperCase);
    }

    public static boolean hasLowercase(String password){
        return password.chars().anyMatch(Character::isLowerCase);
    }

    public static boolean hasDigit(String password){
        return password.chars().anyMatch(Character::isDigit);
    }
}

package javacore;

public class EvenOrOdd {
    public static void main(String[] args){
        int a = 10;
        int b = 7;

        System.out.println(a + " is even: " + isEven(a));
        System.out.println(b + " is even: " + isEven(b));
    }

    public static boolean isEven(int number){
        return number % 2 == 0;
    }
}

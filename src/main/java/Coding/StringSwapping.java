package Coding;

public class StringSwapping {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";

        String str = str1 + str2;

        str2 = str.substring(0, str.length() - str2.length());

        str1 = str.substring(str2.length());

        System.out.println(str2);
        System.out.println(str1);
    }
}

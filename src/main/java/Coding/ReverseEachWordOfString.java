package Coding;

public class ReverseEachWordOfString {
    public static void main(String[] args) {
        reverseEachWordOfString("Java is a good programming language");


    }

    private static void reverseEachWordOfString(String str) {
        String[] wordArr = str.split(" ");
        String result = "";

        for (String current : wordArr){
            String reverse = "";
            for (char c:current.toCharArray()){
                reverse = c + reverse;
            }
            result = result +" "+ reverse;
        }
        System.out.println(result);
    }
}

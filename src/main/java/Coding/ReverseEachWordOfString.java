package Coding;

public class ReverseEachWordOfString {
    public static void main(String[] args) {
        reverseEachWordOfString("Java is a good programming language");


    }

    private static void reverseEachWordOfString(String str) {
        String[] words = str.split(" ");
        String result="";

        for (int i=0;i< words.length;i++){
            String word = words[i];
            String reverse = "";
            for (char c:word.toCharArray()){
                reverse = c+reverse;
            }
            result = result + " " +reverse;
        }
        System.out.println(result);
    }
}

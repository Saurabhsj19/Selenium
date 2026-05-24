package Coding;

import static com.google.common.math.IntMath.isPrime;

public class ReverseString {
    public static void main(String[] args) {
        String obj = "Racecar";
        int num = 35;

        System.out.println(reverseStringUsingInBuiltMethod(obj));
//        System.out.println(reverseString(obj));
    }

    private static boolean isnumberPrime(int num) {
       for (int i= 2;i<=num/2;i++){
           if (num%i==0)
               return false;
        }
       return true;
    }

    private static String reverseStringUsingInBuiltMethod(String obj) {
        StringBuilder reversedString = new StringBuilder(obj);

        reversedString.reverse();
//        for (int i=obj.length()-1;i>=0;i--){
//            reversedString.append(obj.charAt(i));
//        }
        return reversedString.toString();
    }

    private static String reverseString(String obj){
        String reversed = "";

        for (int i=0;i<obj.length();i++){
            reversed = obj.charAt(i)+reversed;
        }
        return reversed;
    }
}

package Coding;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CountNumberOfChars {
    public static void countChars(String input) {
      Map<Character,Integer> map = new HashMap<>();

      for (char c:input.toCharArray()) {
          map.put(c, map.getOrDefault(c, 0) + 1);
      }

      for (char c:map.keySet()){
          System.out.println(c+": "+ map.get(c));

 //           code for first non-repeating character

            if (map.get(c)==1){
                System.out.println(c);
            break;}
        }
    }
    public static int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, maxLength = 0;
        for (int right = 0; right < s.length(); right++) {
            while (!set.add(s.charAt(right))) {
                set.remove(s.charAt(left++));
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }


    public static void main(String[] args) {
        countChars("swiss");
//        System.out.println(lengthOfLongestSubstring("abcabcbb"));
    }
}

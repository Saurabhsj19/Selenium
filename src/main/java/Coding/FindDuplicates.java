package Coding;

import io.cucumber.java.sl.In;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 4, 4, 5};

     Set<Integer> seen = new HashSet<>();
     Set<Integer> duplicates = new HashSet<>();

     for (int i=0;i< arr.length;i++){
         if (!seen.add(arr[i])){
             duplicates.add(arr[i]);
         }
     }
        System.out.println(duplicates);

        findDuplicates(arr);
    }

    private static void findDuplicates(int[] arr) {
        Map<Integer, Integer> charCount = new HashMap<>();

        for (int num : arr) {
            charCount.put(num, charCount.getOrDefault(num, 0) + 1);
        }

        for (int num : charCount.keySet()) {
            if (charCount.get(num) > 1)
                System.out.print(num+" ");
        }
    }

}

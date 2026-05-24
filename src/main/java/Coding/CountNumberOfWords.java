package Coding;

import java.util.HashMap;
import java.util.Map;

public class CountNumberOfWords {

    public static void main(String[] args) {
        String sentence = "this is java and java is awesome";

        String [] arrString = sentence.split(" ");

        Map<String,Integer> freqMap = new HashMap<>();

        for (String current:arrString){
            freqMap.put(current,freqMap.getOrDefault(current,0)+1);
        }

        for (String current: freqMap.keySet()){
            System.out.println(current+": "+freqMap.get(current));
        }
    }
}

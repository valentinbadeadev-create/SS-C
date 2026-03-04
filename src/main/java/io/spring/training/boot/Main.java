package io.spring.training.boot;


import java.util.HashMap;
import java.util.Map;

public class Main {

    /**
     * This method maintain the order of letters:
     * aabbaa -> a2b2a2
     */
    public static String encode(String textToBeEncoded) {
        String result = "";

        int nrAppearances = 1;
        Character current = textToBeEncoded.charAt(0);

        for (int i = 1; i < textToBeEncoded.length(); i++) {
            if (textToBeEncoded.charAt(i) == current) {
                nrAppearances++;
            } else {
                result += current + String.valueOf(nrAppearances);
                current = textToBeEncoded.charAt(i);
                nrAppearances = 1;
            }
        }

        result += current + String.valueOf(nrAppearances);

        return result;
    }

    /**
        This method aggregate all the appearances of any letter, no matter the position into the original string
        aabbaa -> a4b2
     */
    public static String encode2(String stringToBeEncoded) {
        Map<Character, Integer> appearances = new HashMap<>();
        String result = "";

        for (char i : stringToBeEncoded.toCharArray()) {
            if (appearances.containsKey(i)) {
                appearances.put(i, appearances.get(i) + 1);
            } else {
                appearances.put(i, 1);
            }
        }

        for (Character j : appearances.keySet()) {
            result += j + String.valueOf(appearances.get(j));
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(encode("abbbcdddd"));

        System.out.println(encode("wwwwaaadexxxxxx"));

        System.out.println(encode("aaaabbbccc"));

        System.out.println(encode("aabbaa"));
    }
}
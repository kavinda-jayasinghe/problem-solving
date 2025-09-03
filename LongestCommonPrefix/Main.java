package org.example.LongestCommonPrefix;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        String[] strs={"flz","flower","flow","flight"};
        longestCommonPrefix(strs);
    }

    public static void longestCommonPrefix(String[] strs) {

        String[] sortedStr= Arrays.stream(strs).sorted().toArray(String[]::new);
        String firstWord=sortedStr[0];
        String lastWord=sortedStr[sortedStr.length-1];


    }
}

package com.leetcode.problems.topic.array.KadanesAlgorithm;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        String str = "pwwekw";
//        String str = "abcabcbb";
        System.out.println("Max Length substring = "+ maxLengthSubstring(str));
    }

    static Set<Character> set = new HashSet<>();
    private static int maxLengthSubstring(String str) {

        int left = 0;
        int right = 0;
        int max = 0;

        for( right = 0; right <= str.length()-1; right++)
        {
            char ch = str.charAt(right);

            System.out.println("current Char = "+ch+"  where left = "+left + " and right  = "+right);

            while (set.contains(str.charAt(right)))
            {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(ch);


            max = Math.max(max, right-left+1);
        }

        return max;
    }
}
